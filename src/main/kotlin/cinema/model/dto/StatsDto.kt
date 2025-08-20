package cinema.model.dto

import cinema.common.Price

data class StatsDto(
    val currentIncome: Price,
    val numberOfAvailableSeats: Int,
    val numberOfPurchasedTickets: Int
)
