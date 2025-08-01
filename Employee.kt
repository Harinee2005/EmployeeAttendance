class Employee(
    val id: String,
    var firstName: String,
    var lastName: String,
    var role: Role,
    var reportingTo: String?
) {

    // validate required fields when object is created
    init {
        require(id.isNotBlank()) { "ID cannot be blank" }
        require(firstName.isNotBlank()) { "First name is required" }
        require(lastName.isNotBlank()) { "Last name is required" }
    }

    // updates existing data
    fun update(first: String?, last: String?, role: Role?, reportingTo: String?): String {
        return try {
            if (first != null) this.firstName = first
            if (last != null) this.lastName = last
            if (role != null) this.role = role

            if (first == null && last == null && role == null) {
                this.reportingTo = reportingTo
            }
            "Employee updated."
        } catch (e: IllegalArgumentException) {
            "Error: ${e.message}"
        }
    }

    // return formatted string
    override fun toString(): String {
        val name = "$firstName $lastName"
        val reportsToValue = reportingTo ?: "N/A"
        return "ID: $id, Name: $name, Role: $role, Reports To: $reportsToValue"
    }
}