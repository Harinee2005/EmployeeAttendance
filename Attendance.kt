import java.time.Duration
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

class Attendance(
    val employeeId: String,
    var checkInDateTime: LocalDateTime,
    var checkOutDateTime: LocalDateTime? = null,
    var workingHours: Double? = null
) {
    fun checkOut(time: LocalDateTime): String {
        if (this.checkOutDateTime != null) {
            return "Error: Already checked out."
        }
        if (time == this.checkInDateTime) {
            return "Error: Check-out time cannot be the same as check-in time."
        }
        if (!time.isAfter(this.checkInDateTime)) {
            return "Check-out failed. Time must be after check-in time."
        }
        if (time.isAfter(LocalDateTime.now())) {
            return "Error: Cannot check-out at a future time."
        }

        this.checkOutDateTime = time
        val duration = Duration.between(this.checkInDateTime, time)
        this.workingHours = duration.toMinutes() / 60.0

        return "Checked out."
    }

    // without creating object we can use it
    companion object {
        fun parseDateTime(input: String?): LocalDateTime? {
            return try {
                if (input.isNullOrBlank()) {
                    LocalDateTime.now()
                } else {
                    LocalDateTime.parse(input, DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"))
                }
            } catch (e: DateTimeParseException) {
                null
            }
        }
    }

    override fun toString(): String {
        val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")
        val checkInStr = checkInDateTime.format(formatter)
        val checkOutStr = checkOutDateTime?.format(formatter) ?: "Pending"
        val workingHoursStr = workingHours?.let {
            val hours = it.toInt()
            val minutes = ((it - hours) * 60).toInt()
            String.format("%02d:%02d", hours, minutes)
        } ?: ""
        return buildString {
            appendLine("Employee ID   : $employeeId")
            appendLine("Check-In Time : $checkInStr")
            appendLine("Check-Out Time: $checkOutStr")
            if (workingHoursStr.isNotEmpty()) {
                appendLine("Working Hours : $workingHoursStr")
            }
        }
    }
}