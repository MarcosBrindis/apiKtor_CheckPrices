package domain

interface PriceProvider {
    suspend fun getPrice(product: String): QuoteResult
    val name: String
}