package cinema.model.dto

import cinema.model.SeatWithPrice
import cinema.common.Token

data class PurchaseTicket(
    val token: Token,
    val ticket: SeatWithPrice
)
