package cinema.model.entity

import cinema.common.Price
import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.Index
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "cinema", indexes = [
    Index(name = "idx_cinema_token", columnList = "token")
])
class CinemaSeat (
    @EmbeddedId
    var seat: Seat,

    @Column(nullable = true)
    var price: Price? = null,

    @Column(nullable = true)
    var token: UUID? = null,
)