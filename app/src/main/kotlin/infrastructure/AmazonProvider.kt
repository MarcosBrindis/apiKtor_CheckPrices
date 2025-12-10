package infrastructure

import domain.PriceProvider
import domain.QuoteResult
import kotlinx.coroutines.delay
import kotlin.random.Random

class AmazonProvider : PriceProvider {
    override val name: String = "Amazon"

    override suspend fun getPrice(product: String): QuoteResult {
        delay(800) // Simula consulta externa (800ms)
        val price = Random.nextInt(100, 600)
        return QuoteResult(product, name, price)
    }
}