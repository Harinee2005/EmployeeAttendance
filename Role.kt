enum class Role {
    INTERN,
    MANAGER,
    DEVELOPER,
    MARKETING;

    companion object {
        // returns either the role or null based on the input
        fun from(input: String): Role? {
            return entries.find { it.name.equals(input, ignoreCase = true) }
        }
    }
}
