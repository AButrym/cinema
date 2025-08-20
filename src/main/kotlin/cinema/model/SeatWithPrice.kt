package cinema.model

import cinema.common.Price

data class SeatWithPrice(
    val row: Int,
    val column: Int,
    val price: Price
)
