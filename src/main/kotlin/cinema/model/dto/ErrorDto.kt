package cinema.model.dto

sealed class ErrorDto(
    val error: String
) {
    object AlreadyPurchasedError : ErrorDto(
        "The ticket has been already purchased!"
    )
    object WrongRowColError : ErrorDto(
        "The number of a row or a column is out of bounds!"
    )
    object WrongTokenError : ErrorDto(
        "Wrong token!"
    )
    object WrongPasswordError : ErrorDto(
        "The password is wrong!"
    )
}

