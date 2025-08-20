package cinema.model.dto

import cinema.model.SeatWithPrice

//@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class CinemaRoom(
//    @field:JsonProperty("total_rows")
    val totalRows: Int,
    val totalColumns: Int,
    val availableSeats: List<SeatWithPrice>
)