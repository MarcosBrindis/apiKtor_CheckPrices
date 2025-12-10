package domain

import kotlinx.serialization.Serializable

@Serializable
data class QuoteResult(
    val product: String,
    val provider: String,
    val price: Int
)

@Serializable
data class QuoteHistory(
    val quotes: List<QuoteResult>
)