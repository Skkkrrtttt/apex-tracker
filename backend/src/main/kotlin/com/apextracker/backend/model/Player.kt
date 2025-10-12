package com.apextracker.backend.model

import jakarta.persistence.*
import java.sql.Timestamp
import java.time.LocalDateTime

@Entity
@Table(name = "players")
data class Player(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,
    var name: String = "",
    var level: Int,
    var rankedPoints: Int,
    var kills: Int,
    var damage: Int,
    var lastUpdateTime: LocalDateTime
)

