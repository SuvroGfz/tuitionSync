package suvro.gfz.tuitionSync.data


import android.content.Context
import io.realm.kotlin.Realm
import io.realm.kotlin.RealmConfiguration


object RealmProvider {
    @Volatile
    private var instance: Realm? = null


    fun realm(context: Context): Realm {
        return instance ?: synchronized(this) {
            val config = RealmConfiguration.Builder(
                schema = setOf(
                    Student::class,
                    Tutor::class,
                    Tuition::class,
                    ClassSession::class,
                    ChatMessage::class
                )
            )
// .encryptionKey(Encryption.loadOrCreateKey(context)) // enable if you want encryption
                .build()


            Realm.open(config).also { instance = it }
        }
    }
}