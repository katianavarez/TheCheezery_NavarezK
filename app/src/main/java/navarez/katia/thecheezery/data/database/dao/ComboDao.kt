package navarez.katia.thecheezery.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import navarez.katia.thecheezery.data.database.entity.ComboEntity
import navarez.katia.thecheezery.data.database.relation.ComboWithProducts

@Dao
interface ComboDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCombo(combo: ComboEntity): Long

    @Delete
    suspend fun deleteCombo(combo: ComboEntity)

    @Query("SELECT * FROM Combos")
    fun getAllCombos(): Flow<List<ComboEntity>>

    @Query("SELECT * FROM Combos WHERE idCombo = :comboId")
    suspend fun getComboById(comboId: Int): ComboEntity?

    @Transaction
    @Query("SELECT * FROM Combos WHERE idCombo = :comboId")
    suspend fun getComboWithProducts(comboId: Int): ComboWithProducts?
}
