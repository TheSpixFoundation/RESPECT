package world.respect.shared.domain.launchers

interface WhatsAppLauncherUseCase {
    suspend fun invoke(respectPhoneNumber: String)
}

