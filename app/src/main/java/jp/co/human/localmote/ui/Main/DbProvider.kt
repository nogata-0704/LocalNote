package jp.co.human.localmote.ui.Main

import android.content.Context
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver

object DbProvider {
    @Volatile private var instance: AppDatabase? = null
    fun get(context: ProvidableCompositionLocal<Context>): AppDatabase {
        return instance ?: synchronized(this){
            instance ?: Room.databaseBuilder<AppDatabase>(
                context.applicationContext,"local-note.db"
            ).setDriver(BundledSQLiteDriver())
                .build().also { instance  = it }
        }
    }
}