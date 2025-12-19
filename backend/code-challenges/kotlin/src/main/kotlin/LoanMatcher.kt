class LoanMatcher(private val customer: Customer) {
    fun loans(): Loan = LoanType.values()
        .filter { it.isEligible(this.customer) }
        .let { Loan(customer.name, it) }
}
