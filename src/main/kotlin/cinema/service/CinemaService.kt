package cinema.service

import cinema.common.CinemaProps
import cinema.common.Price
import cinema.common.Token
import cinema.exception.AlreadyPurchasedException
import cinema.exception.WrongPasswordException
import cinema.exception.WrongRowColumnException
import cinema.exception.WrongTokenException
import cinema.model.*
import cinema.model.dto.PurchaseTicket
import cinema.model.dto.ReturnedTicket
import cinema.model.dto.StatsDto
import cinema.repository.CinemaRepository
import org.springframework.stereotype.Service
import java.util.*

@Service
class CinemaService(
    private val cinemaRepository: CinemaRepository,
    private val props: CinemaProps
) {
    fun purchase(seat: SeatCoordinates): PurchaseTicket {
        if (seat.row !in (1..props.rows)
            || seat.column !in (1..props.cols)
        ) {
            throw WrongRowColumnException()
        }
        if (cinemaRepository.isAvailable(seat).not()) {
            throw AlreadyPurchasedException()
        }

        val price = calcPrice(seat)
        val token = UUID.randomUUID().toString()
        cinemaRepository.sell(seat, price, token)
        return PurchaseTicket(token, SeatWithPrice(seat.row, seat.column, price))
    }

    fun getAvailableSeats(): List<SeatWithPrice> =
        cinemaRepository.getAvailableSeats()
            .map { SeatWithPrice(it.row, it.column, calcPrice(it)) }

    fun calcPrice(seat: SeatCoordinates): Price =
        if (seat.row in (1..props.firstRows)) {
            props.firstRowsPrice
        } else {
            props.commonRowsPrice
        }

    fun returnTicket(token: Token): ReturnedTicket {
        val ticket = cinemaRepository.removeToken(token)
            ?: throw WrongTokenException()

        return ReturnedTicket(ticket)
    }

    fun getStats(password: String?): StatsDto {
        if (props.secret != password) {
            throw WrongPasswordException()
        }
        val countAvailableSeats: Int = cinemaRepository.getAvailableSeatsCount()
        val countPurchasedTickets: Int = cinemaRepository.getPurchasedTicketsCount()
        val income: Price =
            if (countPurchasedTickets == 0) 0
            else cinemaRepository.getTotalIncome()
        return StatsDto(income, countAvailableSeats, countPurchasedTickets)
    }
}