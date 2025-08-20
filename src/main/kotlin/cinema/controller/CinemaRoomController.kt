package cinema.controller

import cinema.common.CinemaProps
import cinema.model.SeatCoordinates
import cinema.model.dto.*
import cinema.service.CinemaService
import org.springframework.web.bind.annotation.*

@RestController
class CinemaRoomController(
    private val cinemaService: CinemaService,
    private val props: CinemaProps
) {
    @GetMapping("/seats")
    fun getAvailableSeats(): CinemaRoom =
        cinemaService.getAvailableSeats().let {
            CinemaRoom(props.rows, props.cols, it)
        }


    @PostMapping("/purchase")
    fun purchase(@RequestBody seat: SeatCoordinates): PurchaseTicket =
        cinemaService.purchase(seat)

    @PostMapping("/return")
    fun returningTicket(@RequestBody tokenDto: ReturnTicketReq) : ReturnedTicket =
        cinemaService.returnTicket(tokenDto.token)

    @GetMapping("/stats")
    fun stats(@RequestParam("password") password: String?): StatsDto =
        cinemaService.getStats(password)
}