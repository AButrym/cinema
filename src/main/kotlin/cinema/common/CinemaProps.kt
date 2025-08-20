package cinema.common

import jakarta.annotation.PostConstruct
import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "cinema")
data class CinemaProps(
    val rows: Int,
    val cols: Int,
    val firstRows: Int, // cinema.first-rows = CINEMA_FIRST_ROWS
    val firstRowsPrice: Int,
    val commonRowsPrice: Int,
    val secret: String
) {
    private val log = logger()

    @PostConstruct
    fun logProps() {
        log.info("Initialized cinema properties: $this")
    }
}