package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "business_profile")
data class BusinessProfile(
    @PrimaryKey val id: Int = 1,
    val companyName: String,
    val industry: String,
    val stateCountry: String,
    val employeeCount: Int,
    val revenueRange: String,
    val currentScore: Int = 85,
    val isOnboarded: Boolean = false
)

@Entity(tableName = "checklist_items")
data class ChecklistItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val domain: String, // "Tax", "Data Privacy", "Labor & HR", "Cybersecurity", "ESG/Sustainability"
    val taskTitle: String,
    val taskDescription: String,
    val status: String = "todo", // "todo", "in_progress", "done"
    val assignee: String = "Sarah",
    val dueDate: String,
    val evidenceUrl: String = ""
)

@Entity(tableName = "regulatory_alerts")
data class RegulatoryAlert(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val domain: String,
    val riskLevel: String, // "Low", "Medium", "High", "Critical"
    val dueDate: String,
    val actionSteps: String, // "What do I need to do?" action items
    val isResolved: Boolean = false
)

@Entity(tableName = "chat_messages")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val role: String, // "user", "assistant"
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "compliance_reports")
data class ComplianceReport(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val type: String, // "Compliance Status", "Risk Assessment", "Audit Trail", "ESG Summary"
    val createdAt: String,
    val summary: String,
    val scoreSnapshot: Int,
    val isBranded: Boolean = false
)
