data class Customer(
    val name: String,
    val income: Int,
    val age: Int,
    val location: String
) {
    companion object {
        private const val QUALIFIED_LOCATION = "SP"
        private const val QUALIFIED_AGE = 30
        private const val LOW_INCOME = 3000
        private const val HIGH_INCOME = 5000
    }

    fun isLowIncome() = this.income <= LOW_INCOME
    fun isMidIncome() = this.income in LOW_INCOME + 1  until HIGH_INCOME
    fun isHighIncome() = this.income >= HIGH_INCOME
    fun isQualifiedAge() = this.age < QUALIFIED_AGE
    fun isQualifiedLocation() = this.location == QUALIFIED_LOCATION
}