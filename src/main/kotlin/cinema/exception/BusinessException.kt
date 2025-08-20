package cinema.exception

sealed class BusinessException : RuntimeException()

class AlreadyPurchasedException : BusinessException()
class WrongRowColumnException : BusinessException()
class WrongTokenException : BusinessException()
class WrongPasswordException : BusinessException()