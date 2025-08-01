import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException


class EmployeeManager {
    private val employees = EmployeeList()
    private val attendanceRecords = AttendanceList()

    init {
        // adds default data
        employees.addDefaultEmployees()
        attendanceRecords.addDefaultAttendance(employees)
    }

    fun showMenu() {
        println(
            "\nMenu:\n1. Add Employee\n2. Update Employee\n3. Delete Employee\n4. List Employees" +
                    "\n5. Check-In\n6. Check-Out\n7. View All Attendance" +
                    "\n8. View Attendance by Date\n9. Exit\nEnter your choice:"
        )
    }

    // gets input and calls createAndAddEmployee from EmployeeList
    fun handleAddEmployee() {
        val first = getFirstNameFromUser()
        val last = getLastNameFromUser()
        val role = getRoleFromUser()

        while (true) {
            print("Enter Reporting To ID: ")
            val reportingTo = readln().trim().ifBlank { null }

            val result = employees.createAndAddEmployee(first, last, role, reportingTo)
            println(result)

            if (!result.startsWith("Error:")) {
                break
            }
        }
    }

    // gets input and calls updateExistingEmployee from EmployeeList
    fun handleUpdateEmployee() {
        var id: String
        while (true) {
            print("Enter ID to update: ")
            id = readln().trim()
            if (employees.findById(id) != null) {
                break
            }
            println("Employee not found. Please enter a valid ID.")
        }

        while (true) {
            println("\nWhat do you want to change for employee $id?")
            println("1. First Name\n2. Last Name\n3. Role\n4. Reporting To\n5. Finish Updates")
            print("Enter your choice: ")

            when (readln().trim()) {
                "1" -> {
                    val newFirst = getFirstNameFromUser()
                    val result = employees.updateExistingEmployee(id, newFirst, null, null, null)
                    println(result)
                }

                "2" -> {
                    val newLast = getLastNameFromUser()
                    val result = employees.updateExistingEmployee(id, null, newLast, null, null)
                    println(result)
                }

                "3" -> {
                    val newRole = getRoleFromUser()
                    val result = employees.updateExistingEmployee(id, null, null, newRole, null)
                    println(result)
                }

                "4" -> {
                    print("Enter new Reporting To ID (or leave blank for none): ")
                    val newReportingTo = readln().trim().ifBlank { null }
                    val result = employees.updateExistingEmployee(id, null, null, null, newReportingTo)
                    println(result)
                }

                "5" -> {
                    println("Finished updating employee $id.")
                    return
                }

                else -> {
                    println("Invalid choice. Please try again.")
                }
            }
        }
    }

    // gets input and calls removeEmployee from EmployeeList
    fun handleDeleteEmployee() {
        print("Enter ID to delete: ")
        val id = readln().trim()
        // Call the new method on the EmployeeList
        println(employees.removeEmployee(id))
    }

    // by printing the object "toString" overridden format will print
    fun handleListEmployees() {
        println("Employee List: \n$employees")
    }

    // gets input and calls checkInEmployee from AttendanceList
    fun handleCheckIn() {
        print("Employee ID: ")
        val id = readln().trim()
        print("Enter check-in time (dd-MM-yyyy HH:mm) or leave blank for current time: ")
        val inputDateTime = readln().trim().ifBlank { null }
        // Call the new method on AttendanceList, passing the employee list for validation
        println(attendanceRecords.checkInEmployee(id, inputDateTime, employees))
    }

    // gets input and calls checkOutEmployee from AttendanceList
    fun handleCheckOut() {
        print("Employee ID: ")
        val id = readln().trim()
        print("Enter check-out time (dd-MM-yyyy HH:mm) or leave blank for current time: ")
        val inputDateTime = readln().trim().ifBlank { null }
        // Call the new method on the AttendanceList
        println(attendanceRecords.checkOutEmployee(id, inputDateTime))
    }

    // by printing the object "toString" overridden format will print
    fun handleViewAttendance() {
        println("Attendance Log: \n$attendanceRecords")
    }

    fun handleViewAttendanceByDateRange() {
        try {
            print("Enter From Date (dd-MM-yyyy): ")
            val fromDate = LocalDate.parse(readln().trim(), DateTimeFormatter.ofPattern("dd-MM-yyyy"))

            print("Enter To Date (dd-MM-yyyy): ")
            val toDate = LocalDate.parse(readln().trim(), DateTimeFormatter.ofPattern("dd-MM-yyyy"))

            if (toDate.isBefore(fromDate)) {
                println("Error: 'To Date' cannot be before 'From Date'.")
                return
            }

            println("\n--- Attendance Log from $fromDate to $toDate ---")
            val records = attendanceRecords.getRecordsByDateRange(fromDate, toDate)
            if (records.isEmpty()) {
                println("No records found in this date range.")
            } else {
                println(records.joinToString("\n"))
            }
        } catch (e: DateTimeParseException) {
            println("Invalid date format. Please use dd-MM-yyyy.")
        }
    }

    private fun getFirstNameFromUser(): String {
        var first: String
        while (true) {
            print("Enter First Name: ")
            first = readln().trim()
            if (first.isNotBlank()) {
                return first
            }
            println("First name cannot be blank. Please try again.")
        }
    }

    private fun getLastNameFromUser(): String {
        var last: String
        while (true) {
            print("Enter Last Name: ")
            last = readln().trim()
            if (last.isNotBlank()) {
                return last
            }
            println("Last name cannot be blank. Please try again.")
        }
    }

    private fun getRoleFromUser(): Role {
        var role: Role
        while (true) {
            print("Enter Role (INTERN, MANAGER, DEVELOPER, MARKETING): ")
            val inputRole = Role.from(readln().trim())
            if (inputRole != null) {
                role = inputRole
                return role
            }
            println("Invalid role. Please try again.")
        }
    }
}