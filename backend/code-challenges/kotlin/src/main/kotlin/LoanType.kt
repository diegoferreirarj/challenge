import java.util.function.Predicate

enum class LoanType(val taxes: Int, val type: String, private val rule: Predicate<Customer>) {
    PERSONAL(4, "personal", { true }),
    PAYROLL(2, "payroll", Customer::isHighIncome),
    COLLATERALIZED(3, "collateralized",::isEligibleForCollateral);

    fun isEligible(customer: Customer) = this.rule.test(customer)
}

private fun isEligibleForCollateral(customer: Customer) = customer.run {
    when {
        isLowIncome() -> isQualifiedAge() && isQualifiedLocation()
        isMidIncome() -> isQualifiedLocation()
        isHighIncome() -> isQualifiedAge()
        else -> false
    }
}
