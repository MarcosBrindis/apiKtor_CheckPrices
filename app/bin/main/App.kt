import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.routing.*
import routing.quoteRoutes
import infrastructure.AmazonProvider
import infrastructure.EbayProvider
import infrastructure.MLProvider
import infrastructure.QuoteRepository
import application.QuotationService
import kotlinx.serialization.json.Json

fun main() {
    // aquí se instancia todo y se pasa por constructor 
    val providers = listOf(
        AmazonProvider(),
        EbayProvider(),
        MLProvider()
    )
    val quoteRepository = QuoteRepository()
    val quotationService = QuotationService(providers)

    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
            })
        }
        routing {
            quoteRoutes(quotationService, quoteRepository)
        }
    }.start(wait = true)
}