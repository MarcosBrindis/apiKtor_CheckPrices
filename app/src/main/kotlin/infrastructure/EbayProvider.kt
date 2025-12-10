package infrastructure

import domain.PriceProvider
import domain.QuoteResult
import kotlinx.coroutines.delay
import kotlin.random.Random

class EbayProvider : PriceProvider {
    override val name: String = "Ebay"

    override suspend fun getPrice(product: String): QuoteResult {
        delay(1000) // Simula consulta externa (1000ms)
        val price = Random.nextInt(150, 700)
        return QuoteResult(product, name, price)
    }
}