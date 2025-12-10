package infrastructure

import domain.PriceProvider
import domain.QuoteResult
import kotlinx.coroutines.delay
import kotlin.random.Random

class MLProvider : PriceProvider {
    override val name: String = "MercadoLibre"

    override suspend fun getPrice(product: String): QuoteResult {
        delay(1200) // Simula consulta externa (1200ms)
        val price = Random.nextInt(90, 550)
        return QuoteResult(product, name, price)
    }
}