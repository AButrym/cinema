package cinema.repository

import cinema.common.CinemaProps
import cinema.common.logger
import cinema.model.entity.CinemaSeat
import cinema.model.entity.Seat
import jakarta.annotation.PostConstruct
import jakarta.persistence.EntityManager
import jakarta.transaction.Transactional
import org.springframework.context.event.ContextRefreshedEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component

@Component
class CinemaInitializer(
    private val props: CinemaProps,
    private val entityManager: EntityManager
) {
    private val log = logger()

    @Transactional
    @EventListener(ContextRefreshedEvent::class)
    fun initSeats() {
        val count: Long = entityManager.createQuery(
            "SELECT COUNT(c) FROM CinemaSeat c", Long::class.java
        ).singleResult

        if (count == 0L) {
            log.info("Initializing seats")
            for (row in 1..props.rows) {
                for (col in 1..props.cols) {
                    entityManager.persist(
                        CinemaSeat(
                            seat = Seat(row, col)
                        )
                    )
                }
            }
        }
    }
}