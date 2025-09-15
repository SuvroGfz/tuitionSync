package suvro.gfz.tuitionSync.data

import io.realm.kotlin.Realm
import io.realm.kotlin.ext.query
import io.realm.kotlin.notifications.ResultsChange
import io.realm.kotlin.types.RealmInstant
import io.realm.kotlin.UpdatePolicy
import kotlinx.coroutines.flow.Flow
import org.mongodb.kbson.ObjectId
import java.time.Instant

class Repository(private val realm: Realm) {

    suspend fun upsertStudent(
        name: String,
        phone: String? = null,
        email: String? = null
    ): ObjectId {
        val s = Student().apply {
            this.name = name
            this.phone = phone
            this.email = email
        }
        realm.write { copyToRealm(s, UpdatePolicy.ALL) }
        return s._id
    }

    suspend fun upsertTutor(
        name: String,
        status: String = "student",
        qualification: String? = null
    ): ObjectId {
        val t = Tutor().apply {
            this.name = name
            this.status = status
            this.qualification = qualification
        }
        realm.write { copyToRealm(t, UpdatePolicy.ALL) }
        return t._id
    }

    suspend fun createTuition(subject: String, studentId: ObjectId, tutorId: ObjectId): ObjectId {
        val tuition = Tuition().apply { this.subject = subject }
        realm.write {
            val s = query<Student>("_id == $0", studentId).first().find()
            val t = query<Tutor>("_id == $0", tutorId).first().find()
            tuition.student = s
            tuition.tutor = t
            copyToRealm(tuition)
        }
        return tuition._id
    }

    suspend fun scheduleSession(tuitionId: ObjectId, whenEpochSeconds: Long): ObjectId {
        val session = ClassSession().apply {
            scheduledAt = RealmInstant.from(
                whenEpochSeconds,
                nanosecondAdjustment = TODO()
            )
            status = "scheduled"
        }
        realm.write {
            val t = query<Tuition>("_id == $0", tuitionId).first().find()
            session.tuition = t
            copyToRealm(session)
        }
        return session._id
    }

    suspend fun markSessionCompleted(sessionId: ObjectId, byUserId: String) {
        realm.write {
            val s = query<ClassSession>("_id == $0", sessionId).first().find()
            s?.apply {
                status = "completed"
                completionByUserId = byUserId
                completionTime = RealmInstant.now()
            }
        }
    }

    fun observeUpcomingSessions(): Flow<ResultsChange<ClassSession>> =
        realm.query<ClassSession>(
            "status == $0 SORT(scheduledAt ASC)",
            "scheduled"
        ).asFlow()
}
