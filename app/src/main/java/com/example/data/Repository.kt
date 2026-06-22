package com.example.data

import com.example.network.GeminiRepository
import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.*

class Repository(
    private val database: AppDatabase,
    private val geminiRepository: GeminiRepository
) {
    val profileFlow: Flow<BusinessProfile?> = database.businessProfileDao().getProfileFlow()
    val allChecklistItemsFlow: Flow<List<ChecklistItem>> = database.checklistItemDao().getAllItemsFlow()
    val allAlertsFlow: Flow<List<RegulatoryAlert>> = database.regulatoryAlertDao().getAllAlertsFlow()
    val chatMessagesFlow: Flow<List<ChatMessage>> = database.chatMessageDao().getAllMessagesFlow()
    val allReportsFlow: Flow<List<ComplianceReport>> = database.complianceReportDao().getAllReportsFlow()

    fun getItemsByDomainFlow(domain: String): Flow<List<ChecklistItem>> {
        return database.checklistItemDao().getItemsByDomainFlow(domain)
    }

    suspend fun getProfile(): BusinessProfile? {
        return database.businessProfileDao().getProfile()
    }

    suspend fun saveProfile(profile: BusinessProfile) {
        database.businessProfileDao().insertProfile(profile)
    }

    suspend fun insertChecklistItem(item: ChecklistItem) {
        database.checklistItemDao().insertItem(item)
    }

    suspend fun updateChecklistItem(item: ChecklistItem) {
        database.checklistItemDao().updateItem(item)
    }

    suspend fun deleteChecklistItem(id: Int) {
        database.checklistItemDao().deleteItemById(id)
    }

    suspend fun insertAlert(alert: RegulatoryAlert) {
        database.regulatoryAlertDao().insertAlert(alert)
    }

    suspend fun updateAlert(alert: RegulatoryAlert) {
        database.regulatoryAlertDao().updateAlert(alert)
    }

    suspend fun insertChatMessage(message: ChatMessage) {
        database.chatMessageDao().insertMessage(message)
    }

    suspend fun clearChat() {
        database.chatMessageDao().clearChat()
    }

    suspend fun insertReport(report: ComplianceReport) {
        database.complianceReportDao().insertReport(report)
    }

    suspend fun deleteReport(id: Int) {
        database.complianceReportDao().deleteReportById(id)
    }

    // Runs a compliance scan based on the user's business profile
    suspend fun performInitialComplianceScan(
        companyName: String,
        industry: String,
        stateCountry: String,
        employeeCount: Int,
        revenueRange: String
    ) {
        // 1. Save or Update Profile
        val currentScore = if (employeeCount > 15) 74 else 85 // high employee count introduces more rules
        val profile = BusinessProfile(
            companyName = companyName,
            industry = industry,
            stateCountry = stateCountry,
            employeeCount = employeeCount,
            revenueRange = revenueRange,
            currentScore = currentScore,
            isOnboarded = true
        )
        saveProfile(profile)

        // 2. Clear previous items and alerts to make it fresh
        database.checklistItemDao().clearChecklist()
        database.regulatoryAlertDao().clearAlerts()

        // 3. Generate Checklist items matching the profile
        val checklist = mutableListOf<ChecklistItem>()
        val alerts = mutableListOf<RegulatoryAlert>()

        // Domain 1: Tax (Tax obligations)
        checklist.add(
            ChecklistItem(
                domain = "Tax",
                taskTitle = "Submit Quarterly Estimated Income Tax",
                taskDescription = "File tax projections in $stateCountry and submit corporate estimates. Essential for $industry business.",
                status = "todo",
                dueDate = getRelativeDateString(15),
                assignee = "Sarah (Owner)"
            )
        )
        checklist.add(
            ChecklistItem(
                domain = "Tax",
                taskTitle = "Establish $stateCountry Sales Tax Nexus",
                taskDescription = "Validate state-specific sales tax nexus criteria given $revenueRange revenue threshold.",
                status = "done",
                dueDate = getRelativeDateString(-10),
                assignee = "Accountant (James)"
            )
        )

        // Domain 2: Data Privacy (Data Privacy laws)
        val dataActionDescription = "Required compliance with digital safety frameworks in $stateCountry for $industry e-commerce and multi-regional client footprints."
        checklist.add(
            ChecklistItem(
                domain = "Data Privacy",
                taskTitle = "Deploy GDPR & CCPA Compliance Consent Banners",
                taskDescription = "Verify cookies, scripts details, and explicit client user opt-in flags on storefront. $dataActionDescription",
                status = "in_progress",
                dueDate = getRelativeDateString(5),
                assignee = "Developer"
            )
        )
        checklist.add(
            ChecklistItem(
                domain = "Data Privacy",
                taskTitle = "Create User 'Right-to-Delete' Data Pipeline",
                taskDescription = "Provide clear portal contact procedures to delete database metrics on client demand.",
                status = "todo",
                dueDate = getRelativeDateString(20),
                assignee = "Developer"
            )
        )

        // Domain 3: Labor & HR
        checklist.add(
            ChecklistItem(
                domain = "Labor & HR",
                taskTitle = "Evaluate Overtime Exemption Thresholds",
                taskDescription = "Audit salary categories for $employeeCount coworkers against recently adjusted regulations.",
                status = "todo",
                dueDate = getRelativeDateString(2),
                assignee = "Sarah (Owner)"
            )
        )
        checklist.add(
            ChecklistItem(
                domain = "Labor & HR",
                taskTitle = "Update Employee Poster Stand",
                taskDescription = "Download and display the updated mandatory employee workplace labor standards sheet.",
                status = "done",
                dueDate = getRelativeDateString(-5),
                assignee = "Sarah (Owner)"
            )
        )

        // Domain 4: Cybersecurity
        checklist.add(
            ChecklistItem(
                domain = "Cybersecurity",
                taskTitle = "Enforce MFA Across All Administrative Mailboxes",
                taskDescription = "Configure multi-factor security rules on all e-commerce and workspace dashboard credentials.",
                status = "done",
                dueDate = getRelativeDateString(-2)
            )
        )
        checklist.add(
            ChecklistItem(
                domain = "Cybersecurity",
                taskTitle = "Apply Emergency Linux Patches",
                taskDescription = "Install kernel patches responding to security bulletins.",
                status = "todo",
                dueDate = getRelativeDateString(4),
                assignee = "Developer"
            )
        )

        // Domain 5: ESG/Sustainability
        checklist.add(
            ChecklistItem(
                domain = "ESG/Sustainability",
                taskTitle = "Perform ESG Vendor Screening Questionnaire",
                taskDescription = "Verify supply chain sustainability standard benchmarks.",
                status = "todo",
                dueDate = getRelativeDateString(30),
                assignee = "Sarah (Owner)"
            )
        )

        database.checklistItemDao().insertItems(checklist)

        // 4. Generate starting Alerts matching the profile
        alerts.add(
            RegulatoryAlert(
                title = "Critical: Data Governance Update Required",
                description = "New regulatory framework for AI model training data storage applies to your current Tier 2 status.",
                domain = "Data Privacy",
                riskLevel = "Critical",
                dueDate = getRelativeDateString(2),
                actionSteps = "1. Restrict internal AI access to production databases.\n2. Draft data mapping audit documentation.\n3. Encrypt backup schemas under AES-256."
            )
        )
        alerts.add(
            RegulatoryAlert(
                title = "Warning: Monthly Audit Report Pending",
                description = "System-generated audit for period Sept 2023 - Oct 2023 is ready for review and signature.",
                domain = "Tax",
                riskLevel = "High",
                dueDate = getRelativeDateString(5),
                actionSteps = "1. Access report generator feed.\n2. Confirm balances with QuickBooks accounting indicators.\n3. Download, sign, and upload to the Secure Vault."
            )
        )
        alerts.add(
            RegulatoryAlert(
                title = "Cybersecurity Vulnerability Patching Due",
                description = "Urgent operating system vendor advisory updates for secure B2B tech stacks.",
                domain = "Cybersecurity",
                riskLevel = "Medium",
                dueDate = getRelativeDateString(6),
                actionSteps = "1. Boot server to recovery snapshot.\n2. Apply sudo apt-get update & upgrade packages.\n3. Verify connection logs are clear."
            )
        )

        database.regulatoryAlertDao().insertAlerts(alerts)

        // 5. Generate a starting report too!
        val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.US)
        val todayStr = sdf.format(Date())
        database.complianceReportDao().insertReport(
            ComplianceReport(
                title = "Initial Business Risk Baseline",
                type = "Risk Assessment",
                createdAt = todayStr,
                summary = "Automated AI-assisted overview run for $companyName ($industry). Identified 3 major gaps in data privacy frameworks and state labor compliance due to $employeeCount employee count.",
                scoreSnapshot = currentScore,
                isBranded = true
            )
        )
    }

    private fun getRelativeDateString(daysOffset: Int): String {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, daysOffset)
        val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.US)
        return sdf.format(calendar.time)
    }

    // Call Gemini to ask a compliance question, providing business profile context
    suspend fun askComplianceAdvisor(question: String, profile: BusinessProfile?): String {
        val systemPrompt = """
            You are CompliAI, an expert B2B Compliance Advisor for Small Businesses.
            Your response must be in plain English, avoiding complex legal jargon, but citation-based (cite standard regulations e.g. GDPR Art 32, OSHA 1910, CCPA etc. where appropriate).
            
            Format your output using clean text styles with headers and bullet items so it is highly readable in an Android UI.
            Keep details practical, explaining clearly "What do I need to do?".
            
            Current Business Context:
            - Company: ${profile?.companyName ?: "Small Business"}
            - Industry: ${profile?.industry ?: "B2B SaaS / Services"}
            - Jurisdiction: ${profile?.stateCountry ?: "US-CA"}
            - Employee Count: ${profile?.employeeCount ?: "12 employees"}
            - Revenue Level: ${profile?.revenueRange ?: "Under $1M"}
        """.trimIndent()

        return geminiRepository.generateResponse(question, systemPrompt)
    }

    // Call Gemini to generate custom regulation analysis
    suspend fun queryRegulationDetailedSummary(alertTitle: String, profile: BusinessProfile?): String {
        val prompt = "Provide a plain-English, detailed regulatory analysis for high-risk alert named: '$alertTitle'. Detail major penalty implications, core timelines, and draft 3-4 specific action items."
        return askComplianceAdvisor(prompt, profile)
    }
}
