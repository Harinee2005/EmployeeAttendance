class EmployeeList : ArrayList<Employee>() {
    private var idCounter = 1

    fun createAndAddEmployee(first: String, last: String, role: Role, reportingTo: String?): String {
        return try {
            val newEmployee = Employee(generateId(), first, last, role, reportingTo)
            this.add(newEmployee) // calls overridden add
            "Employee added."
        } catch (e: IllegalArgumentException) {
            "Error: ${e.message}"
        }
    }

    private fun generateId(): String = "PIEQ" + String.format("%04d", idCounter++) // padding it with 0 to maintain length

    override fun add(element: Employee): Boolean {
        if (any { it.id == element.id }) {
            throw IllegalArgumentException("Duplicate ID: ${element.id}")
        }
        return super.add(element)
    }

    fun updateExistingEmployee(id: String, first: String?, last: String?, role: Role?, reportingTo: String?): String {
        val employee = findById(id) ?: return "Employee not found."
        return employee.update(first, last, role, reportingTo)
    }

    fun removeEmployee(id: String): String {
        val employee = findById(id) ?: return "Employee not found." //finds whether the id found, if yes returns object
        if (isManager(id)) { // checks whether its manager id
            return "Cannot delete employee. They are a manager to one or more employees."
        }
        this.remove(employee)
        return "Deleted."
    }

    // if found returns Employee object
    fun findById(id: String): Employee? = find { it.id == id }

    // if any reportingTo present with that id then its manager id
    fun isManager(employeeId: String): Boolean = any { it.reportingTo == employeeId }

    fun addDefaultEmployees() {
        val emp1 = Employee(generateId(), "Raja", "B", Role.MANAGER, null).also { super.add(it) }
        Employee(generateId(), "Harinee", "S", Role.INTERN, emp1.id).also { super.add(it) }
        Employee(generateId(), "Dhivyasri", "S", Role.INTERN, emp1.id).also { super.add(it) }
    }

    override fun toString(): String = if (this.isEmpty()) {
        "No employees found."
    } else {
        this.joinToString(separator = "\n")
    }
}