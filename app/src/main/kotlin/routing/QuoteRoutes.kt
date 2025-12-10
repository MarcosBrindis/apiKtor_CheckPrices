package routing

import application.QuotationService
import infrastructure.QuoteRepository
import domain.Product
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.HttpStatusCode

fun Route.quoteRoutes(
    quotationService: QuotationService,
    quoteRepository: QuoteRepository
) {

    post("/quote") {
        try {
            val product = call.receive<Product>()
            // Ejecuta la cotización concurrente y guarda historial
            val quotes = quotationService.getConcurrentQuotes(product.name)
            quoteRepository.saveQuotes(quotes)
            call.respond(quotes)
        } catch (e: Exception) {
            call.respond(io.ktor.http.HttpStatusCode.BadRequest, mapOf("error" to e.message))
        }
    }

    get("/quote/history") {
        try {
            val history = quoteRepository.getAll()
            call.respond(history)
        } catch (e: Exception) {
            call.respond(io.ktor.http.HttpStatusCode.InternalServerError, mapOf("error" to e.message))
        }
    }
}