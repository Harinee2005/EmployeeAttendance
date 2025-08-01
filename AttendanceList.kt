import java.time.LocalDate
import java.time.LocalDateTime

class AttendanceList : ArrayList<Attendance>() {

    fun checkInEmployee(employeeId: String, inputDateTime: String?, employeeList: EmployeeList): String {
        if (employeeList.findById(employeeId) == null) return "Invalid employee ID"
        val checkInTime = Attendance.parseDateTime(inputDateTime) ?: return "Invalid datetime format"
        return try {
            this.add(Attendance(employeeId, checkInTime))
            "Checked in."
        } catch (e: IllegalStateException) {
            "Error: ${e.message}"
        }
    }

    override fun add(element: Attendance): Boolean {
        val sameDayCheckInExists = any {
            it.employeeId == element.employeeId &&
                    it.checkInDateTime.toLocalDate() == element.checkInDateTime.toLocalDate()
        }
        if (sameDayCheckInExists) {
            throw IllegalStateException("Employee ${element.employeeId} already checked in today.")
        }
        if (element.checkInDateTime.isAfter(LocalDateTime.now())) {
            throw IllegalStateException("Cannot check-in at a future time.")
        }
        return super.add(element)
    }

    fun checkOutEmployee(employeeId: String, inputDateTime: String?): String {
        val attendance = findActiveCheckIn(employeeId) ?: return "No active check-in found"
        val checkOutTime = Attendance.parseDateTime(inputDateTime) ?: return "Invalid datetime format"
        return attendance.checkOut(checkOutTime)
    }

    private fun findActiveCheckIn(employeeId: String): Attendance? {
        return find { it.employeeId == employeeId && it.checkOutDateTime == null }
    }

    fun getRecordsByDateRange(fromDate: LocalDate, toDate: LocalDate): List<Attendance> {
        return this.filter {
            val checkInDate = it.checkInDateTime.toLocalDate()
            !checkInDate.isBefore(fromDate) && !checkInDate.isAfter(toDate)
        }
    }

    fun addDefaultAttendance(employeeList: EmployeeList) {
        val manager = employeeList.find { it.role == Role.MANAGER }
        val intern = employeeList.find { it.role == Role.INTERN }

        if (manager != null) {
            checkInEmployee(manager.id, "25-07-2025 09:00", employeeList)
            checkOutEmployee(manager.id, "25-07-2025 17:30")
        }
        if (intern != null) {
            checkInEmployee(intern.id, "28-07-2025 10:00", employeeList)
            checkOutEmployee(intern.id, "28-07-2025 18:00")
        }
    }

    override fun toString(): String = if (this.isEmpty()) {
        "No attendance log found"
    } else {
        this.joinToString("\n") { it.toString() }
    }
}