package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

enum class AppScreen {
    LANDING,
    ONBOARDING,
    DASHBOARD,
    MONITOR,
    CHECKLIST,
    CHAT,
    REPORTS
}

enum class OnboardingStep {
    WELCOME,
    STEP_1, // Company, Industry
    STEP_2, // Location, Employees
    STEP_3, // Revenue, Tools
    LOADING, // Scan running
    RESULTS  // Risk overview
}

class CompliAIViewModel(private val repository: Repository) : ViewModel() {

    // Core States
    private val _currentScreen = MutableStateFlow(AppScreen.LANDING)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val _onboardingStep = MutableStateFlow(OnboardingStep.WELCOME)
    val onboardingStep: StateFlow<OnboardingStep> = _onboardingStep.asStateFlow()

    // Onboarding Form Variables
    val companyName = MutableStateFlow("FinTech Solutions Inc.")
    val industry = MutableStateFlow("Fintech")
    val foundingYear = MutableStateFlow("2024")
    val stateCountry = MutableStateFlow("US-CA")
    val employeeCount = MutableStateFlow("12")
    val revenueRange = MutableStateFlow("${'$'}100K - ${'$'}1M")
    val currentTools = MutableStateFlow("Excel, QuickBooks")

    // Scanning State Messages
    private val _scanMessage = MutableStateFlow("Initializing Scanner...")
    val scanMessage: StateFlow<String> = _scanMessage.asStateFlow()

    private val _scanProgress = MutableStateFlow(0f)
    val scanProgress: StateFlow<Float> = _scanProgress.asStateFlow()

    // Database Flows
    val profile: StateFlow<BusinessProfile?> = repository.profileFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val checklistItems: StateFlow<List<ChecklistItem>> = repository.allChecklistItemsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val alerts: StateFlow<List<RegulatoryAlert>> = repository.allAlertsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val chatMessages: StateFlow<List<ChatMessage>> = repository.chatMessagesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val complianceReports: StateFlow<List<ComplianceReport>> = repository.allReportsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Checklist Domain Filtering
    private val _selectedChecklistDomain = MutableStateFlow("All")
    val selectedChecklistDomain: StateFlow<String> = _selectedChecklistDomain.asStateFlow()

    val filteredChecklistItems = combine(checklistItems, _selectedChecklistDomain) { items, domain ->
        if (domain == "All") items else items.filter { it.domain == domain }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Chat states
    val chatInputText = MutableStateFlow("")
    private val _isChatLoading = MutableStateFlow(false)
    val isChatLoading: StateFlow<Boolean> = _isChatLoading.asStateFlow()

    // Alerts Expansion / Details
    private val _selectedAlert = MutableStateFlow<RegulatoryAlert?>(null)
    val selectedAlert: StateFlow<RegulatoryAlert?> = _selectedAlert.asStateFlow()

    private val _alertAiSummary = MutableStateFlow("")
    val alertAiSummary: StateFlow<String> = _alertAiSummary.asStateFlow()

    private val _isAlertSummaryLoading = MutableStateFlow(false)
    val isAlertSummaryLoading: StateFlow<Boolean> = _isAlertSummaryLoading.asStateFlow()

    // Report Generation Form States
    val reportType = MutableStateFlow("Compliance Status")
    val reportBrandLogo = MutableStateFlow(true)
    private val _isGeneratingReport = MutableStateFlow(false)
    val isGeneratingReport: StateFlow<Boolean> = _isGeneratingReport.asStateFlow()

    private val _generatedReportPreview = MutableStateFlow<ComplianceReport?>(null)
    val generatedReportPreview: StateFlow<ComplianceReport?> = _generatedReportPreview.asStateFlow()

    init {
        // Observe if onboarded, bypass LANDING screen directly to DASHBOARD
        viewModelScope.launch {
            repository.profileFlow.collect { prof ->
                if (prof != null && prof.isOnboarded) {
                    _currentScreen.value = AppScreen.DASHBOARD
                }
            }
        }
    }

    // Core Tab Navigation
    fun navigateToScreen(screen: AppScreen) {
        _currentScreen.value = screen
    }

    // Onboarding UI Handlers
    fun startOnboarding() {
        _currentScreen.value = AppScreen.ONBOARDING
        _onboardingStep.value = OnboardingStep.STEP_1
    }

    fun nextOnboardingStep() {
        when (_onboardingStep.value) {
            OnboardingStep.WELCOME -> _onboardingStep.value = OnboardingStep.STEP_1
            OnboardingStep.STEP_1 -> _onboardingStep.value = OnboardingStep.STEP_2
            OnboardingStep.STEP_2 -> _onboardingStep.value = OnboardingStep.STEP_3
            OnboardingStep.STEP_3 -> runSimulatedComplianceScan()
            OnboardingStep.LOADING -> _onboardingStep.value = OnboardingStep.RESULTS
            OnboardingStep.RESULTS -> completeOnboarding()
        }
    }

    fun prevOnboardingStep() {
        when (_onboardingStep.value) {
            OnboardingStep.STEP_1 -> _currentScreen.value = AppScreen.LANDING
            OnboardingStep.STEP_2 -> _onboardingStep.value = OnboardingStep.STEP_1
            OnboardingStep.STEP_3 -> _onboardingStep.value = OnboardingStep.STEP_2
            OnboardingStep.RESULTS -> _onboardingStep.value = OnboardingStep.STEP_3
            else -> {}
        }
    }

    // Run simulated scan
    private fun runSimulatedComplianceScan() {
        _onboardingStep.value = OnboardingStep.LOADING
        viewModelScope.launch {
            val steps = listOf(
                "Scanning business details against federal tax records..." to 0.15f,
                "Parsing labor regulation sheets & payroll nexus..." to 0.40f,
                "Mapping data storage frameworks and privacy standards..." to 0.65f,
                "Evaluating cybersecurity defenses & standard encryption..." to 0.85f,
                "Synthesizing customized compliance roadmap..." to 1.0f
            )

            for (step in steps) {
                _scanMessage.value = step.first
                _scanProgress.value = step.second
                delay(1200) // Beautiful cinematic delay
            }

            // Perform DB baseline setting
            repository.performInitialComplianceScan(
                companyName = companyName.value,
                industry = industry.value,
                stateCountry = stateCountry.value,
                employeeCount = employeeCount.value.toIntOrNull() ?: 12,
                revenueRange = revenueRange.value
            )

            _onboardingStep.value = OnboardingStep.RESULTS
        }
    }

    private fun completeOnboarding() {
        viewModelScope.launch {
            // Set profile as fully onboarded inside database
            val prof = repository.getProfile()
            if (prof != null) {
                repository.saveProfile(prof.copy(isOnboarded = true))
            }
            _currentScreen.value = AppScreen.DASHBOARD
        }
    }

    // Checklist Operations
    fun filterChecklistByDomain(domain: String) {
        _selectedChecklistDomain.value = domain
    }

    fun addNewChecklistItem(title: String, desc: String, domain: String, duedate: String) {
        viewModelScope.launch {
            val item = ChecklistItem(
                taskTitle = title,
                taskDescription = desc,
                domain = domain,
                dueDate = if (duedate.isEmpty()) "Next week" else duedate,
                status = "todo"
            )
            repository.insertChecklistItem(item)
            recalculateComplianceStatus()
        }
    }

    fun toggleChecklistStatus(item: ChecklistItem) {
        viewModelScope.launch {
            val nextStatus = when (item.status) {
                "todo" -> "in_progress"
                "in_progress" -> "done"
                else -> "todo"
            }
            repository.updateChecklistItem(item.copy(status = nextStatus))
            recalculateComplianceStatus()
        }
    }

    fun deleteChecklistItem(id: Int) {
        viewModelScope.launch {
            repository.deleteChecklistItem(id)
            recalculateComplianceStatus()
        }
    }

    // Recalculates compliance health based on Checklist Items done ratios
    private suspend fun recalculateComplianceStatus() {
        val currentProfile = repository.getProfile() ?: return
        val allItems = repository.allChecklistItemsFlow.firstOrNull() ?: emptyList()
        if (allItems.isEmpty()) return

        val done = allItems.filter { it.status == "done" }.size
        val inProgress = allItems.filter { it.status == "in_progress" }.size
        val total = allItems.size

        // Formula: score = (done * 100 + inProgress * 50) / total
        val calculatedScore = ((done * 100 + inProgress * 50) / total).coerceIn(0, 100)
        repository.saveProfile(currentProfile.copy(currentScore = calculatedScore))
    }

    // Alerts Action Operations
    fun selectAlert(alert: RegulatoryAlert) {
        _selectedAlert.value = alert
        _alertAiSummary.value = ""
        fetchAlertDetailedAiSummary(alert)
    }

    fun dismissAlertOverlay() {
        _selectedAlert.value = null
    }

    fun resolveAlert(alert: RegulatoryAlert) {
        viewModelScope.launch {
            repository.updateAlert(alert.copy(isResolved = true))
            // Increase overall score slightly!
            val prof = repository.getProfile()
            if (prof != null) {
                repository.saveProfile(prof.copy(currentScore = (prof.currentScore + 5).coerceIn(0, 100)))
            }
            _selectedAlert.value = null
        }
    }

    private fun fetchAlertDetailedAiSummary(alert: RegulatoryAlert) {
        _isAlertSummaryLoading.value = true
        viewModelScope.launch {
            val prof = repository.getProfile()
            val explanation = repository.queryRegulationDetailedSummary(alert.title, prof)
            _alertAiSummary.value = explanation
            _isAlertSummaryLoading.value = false
        }
    }

    // Chat Advisor Operations
    fun sendChatMessage() {
        val messageText = chatInputText.value.trim()
        if (messageText.isEmpty()) return

        chatInputText.value = ""
        viewModelScope.launch {
            // 1. Insert user message in database
            val userMsg = ChatMessage(role = "user", content = messageText)
            repository.insertChatMessage(userMsg)

            // 2. Set thinking indicator
            _isChatLoading.value = true

            // 3. Ask Gemini Advisor
            val prof = repository.getProfile()
            val aiResponse = repository.askComplianceAdvisor(messageText, prof)

            // 4. Insert Assistant response in database
            val assistantMsg = ChatMessage(role = "assistant", content = aiResponse)
            repository.insertChatMessage(assistantMsg)

            _isChatLoading.value = false
        }
    }

    fun selectPresetQuestion(question: String) {
        chatInputText.value = question
        sendChatMessage()
    }

    fun clearChatHistory() {
        viewModelScope.launch {
            repository.clearChat()
        }
    }

    // Report Generator Operations
    fun generateComplianceReport() {
        _isGeneratingReport.value = true
        _generatedReportPreview.value = null
        viewModelScope.launch {
            delay(1500) // Simulated report compilation

            val prof = repository.getProfile()
            val score = prof?.currentScore ?: 85
            val formatter = SimpleDateFormat("MMMM dd, yyyy", Locale.US)
            val dateStr = formatter.format(Date())

            val titleText = when (reportType.value) {
                "Compliance Status" -> "Compliance Health Audit"
                "Risk Assessment" -> "Regulatory Risk Matrix"
                "Audit Trail" -> "Checklist Completion Log"
                else -> "ESG Sourcing & Carbon Summary"
            }

            val summaryText = when (reportType.value) {
                "Compliance Status" -> "This certified report compiles overall compliance items and alert indexes for ${prof?.companyName}. The current score of $score indicates that ${prof?.companyName} is in a secure posture with only minor checklist targets outstanding."
                "Risk Assessment" -> "A tailored evaluation of industry hazards for the ${prof?.industry} sector in ${prof?.stateCountry}. Highlights that e-commerce data storing and CCPA directives have been cataloged as high safeguards."
                "Audit Trail" -> "Detailed record of task updates completed by team members. Fully logged under AES-256 for external auditor references and board reporting."
                else -> "Sustainability overview outlining electronic waste compliance vectors and baseline supply chain sustainability audits."
            }

            val report = ComplianceReport(
                title = titleText,
                type = reportType.value,
                createdAt = dateStr,
                summary = summaryText,
                scoreSnapshot = score,
                isBranded = reportBrandLogo.value
            )

            repository.insertReport(report)
            _generatedReportPreview.value = report
            _isGeneratingReport.value = false
        }
    }

    fun closeReportPreview() {
        _generatedReportPreview.value = null
    }

    fun deleteReport(id: Int) {
        viewModelScope.launch {
            repository.deleteReport(id)
        }
    }
}

class CompliAIViewModelFactory(private val repository: Repository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CompliAIViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CompliAIViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
