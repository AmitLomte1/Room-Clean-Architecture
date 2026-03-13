package com.org.roomcleanarchitecture.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.org.roomcleanarchitecture.data.dao.UserDetailDao
import com.org.roomcleanarchitecture.domain.model.UserDataModel

@Database(
    entities = [UserDataModel::class],
    version = 1,
    exportSchema = false
)
abstract class UserDetailDatabase: RoomDatabase() {

    abstract fun userDetail(): UserDetailDao

    companion object {

        @Volatile
        private var instance: UserDetailDatabase? = null

        fun getDatabase(context: Context): UserDetailDatabase {
            val tempInstance = instance
            if (tempInstance != null) {
                return tempInstance
            }

            synchronized(this) {
                val newInstance = Room.databaseBuilder(
                    context.applicationContext,
                    UserDetailDatabase::class.java, "user_detail_database"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                instance = newInstance
                return newInstance
            }
        }

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("ALTER TABLE user_detail ADD COLUMN emailId TEXT NOT NULL DEFAULT ''")
            }
        }
    }
}