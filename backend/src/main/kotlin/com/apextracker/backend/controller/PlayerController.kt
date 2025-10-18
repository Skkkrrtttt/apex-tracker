package com.apextracker.backend.controller

import com.apextracker.backend.model.Player
import com.apextracker.backend.service.PlayerService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@CrossOrigin
@RestController
@RequestMapping("/api/player")
class PlayerController(
    private val playerService: PlayerService
) {
//    @PostMapping("/update/{playerName}")
//    fun checkPlayerUpdate(
//        @PathVariable playerName: String
//    ) {
//        playerService.playerUpdateStats(playerName)
//    }

    @GetMapping("/stats/{playerName}")
    fun getLastPlayerStats(
        @PathVariable playerName: String
    ): ResponseEntity<Player>
    {
        return ResponseEntity.ok(playerService.updateAndGetLastPlayerStatByName(playerName))
    }

    @GetMapping("/statsBeginOfDay/{playerName}")
    fun getFirstDailyPlayerStats(
        @PathVariable playerName: String
    ): ResponseEntity<Player>
    {
        return ResponseEntity.ok(playerService.getFirstDailyEntry(playerName))
    }

    @GetMapping("/statsMatchHistory/{playerName}")
    fun getAllDailyMatches(
        @PathVariable playerName:String
    ): ResponseEntity<List<Map<String, Any>>>
    {
        return ResponseEntity.ok(playerService.getLast15MatchHistoryPlayer(playerName))
    }

    @GetMapping("/statsAllMatchHistory/{playerName}")
    fun getAllMatches(
        @PathVariable playerName:String
    ): ResponseEntity<List<Map<String, Any>>>
    {
        return ResponseEntity.ok(playerService.getAllMatchHistoryPlayer(playerName))
    }

}