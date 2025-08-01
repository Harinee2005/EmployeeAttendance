fun main() {
    val manager = EmployeeManager()

    while (true) {
        manager.showMenu()
        when (readln().trim()) {
            "1" -> manager.handleAddEmployee()
            "2" -> manager.handleUpdateEmployee()
            "3" -> manager.handleDeleteEmployee()
            "4" -> manager.handleListEmployees()
            "5" -> manager.handleCheckIn()
            "6" -> manager.handleCheckOut()
            "7" -> manager.handleViewAttendance()
            "8" -> manager.handleViewAttendanceByDateRange()
            "10" -> {
                println("Exiting...")
                return
            }

            else -> println("Invalid option. Please try again.")
        }
    }
}