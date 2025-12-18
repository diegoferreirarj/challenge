import java.util.function.Predicate

enum class LoanType(val rate: Int, private val rule: Predicate<Customer>) {
    PERSONAL(4, { true }),
    PAYROLL(2, { it.isQualifiedIncome() }),
    COLLATERALIZED(3, {
        it.isLowIncome() && it.isQualifiedAge() && it.isQualifiedLocation() ||
                it.isMidIncome() && it.isQualifiedLocation() ||
                it.isQualifiedIncome() && it.isQualifiedAge()
    });

    fun isEligible(customer: Customer) = this.rule.test(customer)
}