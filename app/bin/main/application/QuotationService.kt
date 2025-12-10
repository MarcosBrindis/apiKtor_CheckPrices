package application

import domain.PriceProvider
import domain.QuoteResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.supervisorScope

class QuotationService(
    private val providers: List<PriceProvider>
) {
    suspend fun getConcurrentQuotes(product: String): List<QuoteResult> = supervisorScope {
        // Despacha todas las cotizaciones concurrentemente usando el dispatcher IO
        val jobs = providers.map { provider ->
            async(Dispatchers.IO) {
                provider.getPrice(product)
            }
        }
        jobs.awaitAll() 
    }
}