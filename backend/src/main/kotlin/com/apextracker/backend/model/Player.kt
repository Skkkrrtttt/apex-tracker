package com.apextracker.backend.model

import jakarta.persistence.*
import java.sql.Timestamp

@Entity
@Table(name = "players")
data class Player(
    @Id
    val name: String = "",
    var level: Int,
    var rankedPoints: Int,
    var kills: Int,
    var damage: Int,
    var lastUpdateTime: Timestamp
)
