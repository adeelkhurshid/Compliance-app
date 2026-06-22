package com.example.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BusinessProfileDao {
    @Query("SELECT * FROM business_profile WHERE id = 1")
    fun getProfileFlow(): Flow<BusinessProfile?>

    @Query("SELECT * FROM business_profile WHERE id = 1")
    suspend fun getProfile(): BusinessProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProfile(profile: BusinessProfile)

    @Update
    suspend fun updateProfile(profile: BusinessProfile)
}

@Dao
interface ChecklistItemDao {
    @Query("SELECT * FROM checklist_items ORDER BY id ASC")
    fun getAllItemsFlow(): Flow<List<ChecklistItem>>

    @Query("SELECT * FROM checklist_items WHERE domain = :domain ORDER BY id ASC")
    fun getItemsByDomainFlow(domain: String): Flow<List<ChecklistItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ChecklistItem)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ChecklistItem>)

    @Update
    suspend fun updateItem(item: ChecklistItem)

    @Query("DELETE FROM checklist_items WHERE id = :id")
    suspend fun deleteItemById(id: Int)

    @Query("DELETE FROM checklist_items")
    suspend fun clearChecklist()
}

@Dao
interface RegulatoryAlertDao {
    @Query("SELECT * FROM regulatory_alerts ORDER BY isResolved ASC, id DESC")
    fun getAllAlertsFlow(): Flow<List<RegulatoryAlert>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: RegulatoryAlert)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlerts(alerts: List<RegulatoryAlert>)

    @Update
    suspend fun updateAlert(alert: RegulatoryAlert)

    @Query("DELETE FROM regulatory_alerts")
    suspend fun clearAlerts()
}

@Dao
interface ChatMessageDao {
    @Query("SELECT * FROM chat_messages ORDER BY timestamp ASC")
    fun getAllMessagesFlow(): Flow<List<ChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessage)

    @Query("DELETE FROM chat_messages")
    suspend fun clearChat()
}

@Dao
interface ComplianceReportDao {
    @Query("SELECT * FROM compliance_reports ORDER BY id DESC")
    fun getAllReportsFlow(): Flow<List<ComplianceReport>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: ComplianceReport)

    @Query("DELETE FROM compliance_reports WHERE id = :id")
    suspend fun deleteReportById(id: Int)
}

@Database(
    entities = [
        BusinessProfile::class,
        ChecklistItem::class,
        RegulatoryAlert::class,
        ChatMessage::class,
        ComplianceReport::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun businessProfileDao(): BusinessProfileDao
    abstract fun checklistItemDao(): ChecklistItemDao
    abstract fun regulatoryAlertDao(): RegulatoryAlertDao
    abstract fun chatMessageDao(): ChatMessageDao
    abstract fun complianceReportDao(): ComplianceReportDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "compliai_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
