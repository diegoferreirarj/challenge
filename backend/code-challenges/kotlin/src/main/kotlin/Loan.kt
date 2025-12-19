data class Loan(
    val customer: String,
    val loans: List<LoanType> = emptyList()
)
