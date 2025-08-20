package cinema.controller.advice

import cinema.exception.AlreadyPurchasedException
import cinema.exception.BusinessException
import cinema.exception.WrongPasswordException
import cinema.exception.WrongRowColumnException
import cinema.exception.WrongTokenException
import cinema.model.dto.ErrorDto
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ErrorAdvice {
    @ExceptionHandler(BusinessException::class)
    fun errorHandler(e: BusinessException): ResponseEntity<ErrorDto> = when (e) {
        is AlreadyPurchasedException -> ResponseEntity
            .badRequest()
            .body(ErrorDto.AlreadyPurchasedError)

        is WrongRowColumnException   -> ResponseEntity
            .badRequest()
            .body(ErrorDto.WrongRowColError)

        is WrongTokenException -> ResponseEntity
            .badRequest()
            .body(ErrorDto.WrongTokenError)

        is WrongPasswordException ->
            ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(ErrorDto.WrongPasswordError)
    }
}