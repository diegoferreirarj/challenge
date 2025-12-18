data class Customer(val income: Int, val age: Int, val location: String) {

    companion object {
        private const val QUALIFIED_LOCATION = "SP"
        private const val LOW_INCOME = 3000
        private const val QUALIFIED_INCOME = 5000
        private const val QUALIFIED_AGE = 30
    }

    fun isQualifiedLocation() = this.location == QUALIFIED_LOCATION
    fun isLowIncome() = this.income <= LOW_INCOME
    fun isMidIncome() = this.income in LOW_INCOME + 1 until QUALIFIED_INCOME
    fun isQualifiedIncome() = this.income >= QUALIFIED_INCOME
    fun isQualifiedAge() = this.age < QUALIFIED_AGE
}