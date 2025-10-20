package com.apextracker.backend.repository

import com.apextracker.backend.model.Player
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.sql.Timestamp
import java.time.LocalDateTime

@Repository
interface PlayerRepository : JpaRepository<Player, Int> {
    fun findTopByNameOrderByLastUpdateTimeDesc(playerName: String): Player?

    fun findFirstByNameAndLastUpdateTimeBetweenOrderByLastUpdateTimeAsc(
        playerName: String,
        startOfDay: LocalDateTime,
        endOfDay: LocalDateTime
    ): Player?

    fun findAllByNameAndLastUpdateTimeBetweenOrderByLastUpdateTimeAsc(
        playerName: String,
        startOfDay: LocalDateTime,
        endOfDay: LocalDateTime
    ): List<Player>?

    fun findAllByNameOrderByLastUpdateTimeDesc(
        playerName: String
    ): List<Player>

    fun findTop15ByNameOrderByLastUpdateTimeDesc(
        playerName: String
    ): List<Player>

    @Query("SELECT DISTINCT p.name FROM Player p")
    fun findAllDistinctNames(): List<String>
}