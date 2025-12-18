class LoanMatcher(private val customer: Customer) {
    fun loans(): List<Loan> = LoanType.values().filter { it.isEligible(this.customer) }.map { Loan(it) }
}
