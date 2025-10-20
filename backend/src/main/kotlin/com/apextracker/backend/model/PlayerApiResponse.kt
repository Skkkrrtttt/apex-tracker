package com.apextracker.backend.model
import java.time.LocalDateTime

data class PlayerApiResponse(
    val global: Global
){
    fun toPlayerEntity(playerName: String) : Player {
        return Player(
            name = playerName,
            level = global.level,
            rankedPoints = global.rank.rankScore,
            kills = 0,
            damage =  10,
            lastUpdateTime = LocalDateTime.now()
        )
    }
}

data class Global(
    val name: String,
    val level: Int,
    val rank: Rank
)

data class Rank(
    val rankScore: Int
)
