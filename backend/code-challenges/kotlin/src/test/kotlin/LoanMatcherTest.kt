import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LoanMatcherTest {

    private fun loanTypesOf(customer: Customer) = LoanMatcher(customer).loans().loans

    @Test
    internal fun `low income under 30 in SP gets personal and collateralized`() {
        val customer = Customer("Erikaya",3000, 29, "SP")
        val types = loanTypesOf(customer)

        assertThat(types).containsExactlyInAnyOrder(LoanType.PERSONAL, LoanType.COLLATERALIZED)
    }

    @Test
    internal fun `low income age 30 in SP gets only personal`() {
        val customer = Customer("Erikaya",3000, 30, "SP")
        val types = loanTypesOf(customer)

        assertThat(types).containsExactlyInAnyOrder(LoanType.PERSONAL)
    }

    @Test
    internal fun `middle income in SP gets personal and collateralized`() {
        val customer = Customer("Erikaya",3500, 40, "SP")
        val types = loanTypesOf(customer)

        assertThat(types).containsExactlyInAnyOrder(LoanType.PERSONAL, LoanType.COLLATERALIZED)
    }

    @Test
    internal fun `middle income not in SP gets only personal`() {
        val customer = Customer("Erikaya",3500, 40, "RJ")
        val types = loanTypesOf(customer)

        assertThat(types).containsExactlyInAnyOrder(LoanType.PERSONAL)
    }

    @Test
    internal fun `high income under 30 gets all loans`() {
        val customer = Customer("Erikaya",5000, 29, "MG")
        val types = loanTypesOf(customer)

        assertThat(types).containsExactlyInAnyOrder(
            LoanType.PERSONAL,
            LoanType.COLLATERALIZED,
            LoanType.PAYROLL
        )
    }

    @Test
    internal fun `high income over 30 not SP gets personal and payroll`() {
        val customer = Customer("Erikaya",5000, 35, "MG")
        val types = loanTypesOf(customer)

        assertThat(types).containsExactlyInAnyOrder(LoanType.PERSONAL, LoanType.PAYROLL)
    }

    @Test
    internal fun `income just above 3000 under 30 not SP gets only personal`() {
        val customer = Customer("Erikaya",3001, 29, "MG")
        val types = loanTypesOf(customer)

        assertThat(types).containsExactlyInAnyOrder(LoanType.PERSONAL)
    }

    @Test
    internal fun `debug eligibility for sample customer`() {
        val customer = Customer("Erikaya",3500, 40, "SP")
        LoanType.values().forEach {
            println("${it.name} eligible = ${it.isEligible(customer)}")
        }
    }
}