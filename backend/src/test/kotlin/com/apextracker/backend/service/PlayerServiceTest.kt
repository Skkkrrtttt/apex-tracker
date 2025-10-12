package com.apextracker.backend.service

import com.apextracker.backend.model.Player
import com.apextracker.backend.repository.PlayerRepository
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertNotNull
import org.mockito.Mockito.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import java.sql.Timestamp
import java.util.*
import kotlin.test.assertEquals


class PlayerServiceTest
{

    private val playerRepository: PlayerRepository = mock(PlayerRepository:: class.java)
    private val playerService: PlayerService = PlayerService(playerRepository)

    @Test
    fun `addPlayer should save player`() {
        val player = Player(
            name = "TestUser",
            level = 10,
            rankedPoints = 1000,
            kills = 50,
            damage = 2000,
            lastUpdateTime = Timestamp(System.currentTimeMillis())
        )

        `when`(playerRepository.save(player)).thenReturn(player)

        val result = playerService.addPlayer(player)
        assertEquals("TestUser", result.name)
        verify(playerRepository).save(player)

    }

    @Test
    fun `getPlayerByName should get player`() {
        val player = Player(
            name = "TestUser",
            level = 10,
            rankedPoints = 1000,
            kills = 50,
            damage = 2000,
            lastUpdateTime = Timestamp(System.currentTimeMillis()))

        `when`(playerRepository.findById("TestUser")).thenReturn(Optional.of(player))
        val result = playerService.getPlayerByName("TestUser")

        assertNotNull(result)
        assertEquals("TestUser", result?.name)
        verify(playerRepository).findById("TestUser")



    }

}