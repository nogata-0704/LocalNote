package jp.co.human.localmote.ui.Main

import androidx.room3.*

@Dao
interface UserDao{
    @Query("SELECT COUNT(*) FROM users")
    suspend fun  count(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User):Long
}