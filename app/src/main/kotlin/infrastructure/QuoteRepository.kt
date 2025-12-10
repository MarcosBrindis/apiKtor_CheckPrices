package infrastructure

import domain.QuoteResult
import domain.QuoteHistory
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.Serializable

@Serializable
data class HistoryResponse(
    val allQuotes: List<QuoteResult> = emptyList()
)

class QuoteRepository {
    private val history = mutableListOf<List<QuoteResult>>() // Historial de cotizaciones
    private val mutex = Mutex()

    suspend fun saveQuotes(quotes: List<QuoteResult>) {
        mutex.withLock {
            history.add(quotes)
        }
    }

    suspend fun getAll(): HistoryResponse {
        return mutex.withLock {
            val allQuotes = history.flatten()
            HistoryResponse(allQuotes)
        }
    }
}