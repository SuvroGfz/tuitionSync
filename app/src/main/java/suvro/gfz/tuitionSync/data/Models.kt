package suvro.gfz.tuitionSync.data


import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.RealmInstant
import io.realm.kotlin.types.annotations.PrimaryKey
import org.mongodb.kbson.ObjectId


class Student : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()
    var name: String = ""
    var phone: String? = null
    var email: String? = null
}


class Tutor : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()
    var name: String = ""
    var status: String = "student"
    var qualification: String? = null
}


class Tuition : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()
    var subject: String = ""
    var student: Student? = null
    var tutor: Tutor? = null
    var active: Boolean = true
}


class ClassSession : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()
    var tuition: Tuition? = null
    var scheduledAt: RealmInstant = RealmInstant.now()
    var status: String = "scheduled"
    var completionByUserId: String? = null
    var completionTime: RealmInstant? = null
}


class ChatMessage : RealmObject {
    @PrimaryKey
    var _id: ObjectId = ObjectId()
    var session: ClassSession? = null
    var senderUserId: String = ""
    var messageText: String = ""
    var timestamp: RealmInstant = RealmInstant.now()
}