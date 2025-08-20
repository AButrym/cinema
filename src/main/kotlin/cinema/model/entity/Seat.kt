package cinema.model.entity

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.io.Serializable

@Embeddable
data class Seat(
    @Column(name = "seat_row", nullable = false)
    val row: Int,
    @Column(name = "seat_col", nullable = false)
    val column: Int
) : Serializable
