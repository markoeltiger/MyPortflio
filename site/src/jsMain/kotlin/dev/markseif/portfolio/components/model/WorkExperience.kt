package dev.markseif.portfolio.components.model

data class WorkExperience(
    val sequenceNumber: String,
    val role: String,
    val organization: String,
    val duration: String,
    val location: String = "",
    val highlights: List<String> = emptyList()
)
