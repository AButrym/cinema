package cinema.repository

import cinema.common.Price
import cinema.common.Token
import cinema.model.SeatCoordinates
import cinema.model.SeatWithPrice
import cinema.model.entity.Seat
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Repository
class CinemaRepository(
    private val jpaRepository: CinemaJpaRepository
) {
    @Transactional
    fun removeToken(token: Token): SeatWithPrice? {
        val cinemaSeat = runCatching {
            jpaRepository.findByToken(UUID.fromString(token))
        }.getOrNull() ?: return null
        val result = SeatWithPrice(
            row = cinemaSeat.seat.row,
            column = cinemaSeat.seat.column,
            price = cinemaSeat.price!!
        )
        cinemaSeat.token = null
        cinemaSeat.price = null
        jpaRepository.save(cinemaSeat)
        return result
    }

    fun isAvailable(seat: SeatCoordinates): Boolean =
        jpaRepository.isAvailable(Seat(seat.row, seat.column))

    fun sell(seat: SeatCoordinates, price: Price, token: Token) {
        jpaRepository.updatePriceAndTokenBySeat(
            price = price,
            token = UUID.fromString(token),
            seat = Seat(seat.row, seat.column)
        )
    }

    fun getAvailableSeats(): Set<SeatCoordinates> =
        jpaRepository.findByTokenNull()
            .map { SeatCoordinates(it.row, it.column) }
            .toSet()

    fun getTotalIncome() =
        jpaRepository.totalPrice()

    fun getAvailableSeatsCount() =
        jpaRepository.countByTokenNull()

    fun getPurchasedTicketsCount() =
        jpaRepository.countByTokenNotNull()
}