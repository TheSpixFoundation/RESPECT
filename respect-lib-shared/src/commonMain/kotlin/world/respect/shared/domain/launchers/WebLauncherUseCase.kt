package world.respect.shared.domain.launchers

import io.ktor.http.Url

interface WebLauncherUseCase {
    suspend fun invoke(url: Url)
}