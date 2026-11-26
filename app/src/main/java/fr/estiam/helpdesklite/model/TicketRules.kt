package fr.estiam.helpdesklite.model

object TicketRules {
    fun canTransition(from: Status, to: Status): Boolean =
        (from == Status.OPEN && to == Status.IN_PROGRESS) ||
            (from == Status.IN_PROGRESS && to == Status.RESOLVED)

    // Priority is declared LOW, MEDIUM, HIGH; sortedByDescending is stable and returns a new list.
    fun sortByPriority(tickets: List<SupportTicket>): List<SupportTicket> =
        tickets.sortedByDescending { it.priority.ordinal }
}
