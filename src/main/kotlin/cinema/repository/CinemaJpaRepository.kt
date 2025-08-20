package cinema.repository

import cinema.model.entity.CinemaSeat
import cinema.model.entity.Seat
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Modifying
import org.springframework.data.jpa.repository.Query
import org.springframework.transaction.annotation.Transactional
import java.util.*

interface CinemaJpaRepository : JpaRepository<CinemaSeat, Seat> {

    @Query("select (count(c) > 0) from CinemaSeat c where c.seat = ?1 and c.token is null")
    fun isAvailable(seat: Seat): Boolean

    @Transactional
    @Modifying
    @Query("update CinemaSeat c set c.price = ?1, c.token = ?2 where c.seat = ?3")
    fun updatePriceAndTokenBySeat(price: Int, token: UUID, seat: Seat): Int

    @Query("select c.seat from CinemaSeat c where c.token is null")
    fun findByTokenNull(): List<Seat>

    @Query("select sum(c.price) from CinemaSeat c where c.token is not null")
    fun totalPrice(): Int

    fun findByToken(token: UUID): CinemaSeat?

    fun countByTokenNull(): Int

    fun countByTokenNotNull(): Int
}