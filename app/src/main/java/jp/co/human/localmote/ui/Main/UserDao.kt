package jp.co.human.localmote.ui.Main

import androidx.room3.*

@Dao
interface UserDao{
    @Query("SELECT COUNT(*) FROM users")
    suspend fun  count(): Int
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User):Long

    @Query ("SELECT * FROM users WHERE loginId = :id LIMIT 1")
    suspend fun findById(id: String):User?

    @Query("UPDATE users SET name = :name WHERE loginId = :id")
    suspend fun updateName(id: String, name: String):Int
}