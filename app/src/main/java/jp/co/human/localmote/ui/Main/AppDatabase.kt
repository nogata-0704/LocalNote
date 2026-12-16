package jp.co.human.localmote.ui.Main

import androidx.room3.*

@Database(entities = [User::class],version = 1,
    exportSchema = false)
abstract class AppDatabase : RoomDatabase(){
    abstract fun userDao(): UserDao
}