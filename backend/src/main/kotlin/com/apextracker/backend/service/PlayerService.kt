package com.apextracker.backend.service

import com.apextracker.backend.model.Player
import com.apextracker.backend.model.PlayerApiResponse
import com.apextracker.backend.repository.PlayerRepository
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.web.client.RestTemplateBuilder
import org.springframework.http.HttpEntity
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpMethod
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.LocalTime

@Service
class PlayerService(private val playerRepository: PlayerRepository,
                    @Value("\${apexapi.api-key}")
                    private val apiKey: String,
                    private val restTemplateBuilder: RestTemplateBuilder
) {

    private val apiUrl = "https://api.mozambiquehe.re/bridge?auth=${apiKey}&platform=PC"


    fun addPlayer(player: Player): Player {
        return playerRepository.save(player)
    }

    fun getLastPlayerStatByName(playerName: String) : Player? {
            return playerRepository.findTopByNameOrderByLastUpdateTimeDesc(playerName)
    }

    fun getPlayerStatFromAPi(playerName: String): Player? {
        val updatePlayerApiUrl = apiUrl + "&player=${playerName}"

        try {
            val apexApi = restTemplateBuilder.build()

            val headers = HttpHeaders()
            headers.set("Accept", "*/*")

            val entity = HttpEntity<String>(headers)

            val receivedStats = apexApi.exchange(
                updatePlayerApiUrl,
                HttpMethod.GET,
                entity,
                PlayerApiResponse::class.java)

            return receivedStats.body!!.toPlayerEntity(playerName)

        } catch (error: Exception) {
            print(playerName)
            print(error.message)
            return null
        }
    }

    fun playerUpdateStats(playerName: String) {
        val existingPlayerStat = getLastPlayerStatByName(playerName)
        val newPlayerStat = getPlayerStatFromAPi(playerName)

        if (existingPlayerStat?.rankedPoints != newPlayerStat?.rankedPoints){
            addPlayer(newPlayerStat!!)
        }
    }

    fun updateAndGetLastPlayerStatByName(playerName: String):Player? {
        playerUpdateStats(playerName)
        return getLastPlayerStatByName(playerName)
    }

    fun getFirstDailyEntry(playerName: String): Player?{
        val today = LocalDate.now()
        val startOfDay = today.atStartOfDay()
        val endOfDay = today.atTime(LocalTime.MAX)
        return playerRepository.findFirstByNameAndLastUpdateTimeBetweenOrderByLastUpdateTimeAsc(playerName, startOfDay, endOfDay )
    }

    fun getDailyMatchHistorPlayer(playerName: String): List<Player>? {
        playerUpdateStats(playerName)
        val today = LocalDate.now()
        val startOfDay = today.atStartOfDay()
        val endOfDay = today.atTime(LocalTime.MAX)
        return playerRepository.findAllByNameAndLastUpdateTimeBetweenOrderByLastUpdateTimeAsc(playerName, startOfDay, endOfDay)
    }

    @Scheduled(fixedRate = 30000)
    fun refreshAllPlayers() {
        val playerNames = playerRepository.findAllDistinctNames()

        playerNames.forEach { playerName -> playerUpdateStats(playerName) }
    }
}