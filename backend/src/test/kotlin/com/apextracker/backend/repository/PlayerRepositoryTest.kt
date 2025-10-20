//package com.apextracker.backend.repository
//
//import com.apextracker.backend.model.Player
//import org.junit.jupiter.api.Test
//import org.springframework.beans.factory.annotation.Autowired
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
//import java.sql.Timestamp
//import kotlin.test.assertEquals
//import kotlin.test.assertTrue
//
//@DataJpaTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//class PlayerRepositoryTest @Autowired constructor(
//    val playerRepository: PlayerRepository
//) {
//    @Test
//    fun `should save and find player`() {
//        //given
//        val player = Player(
//            name = "TestUser",
//            level = 100,
//            rankedPoints = 1234,
//            kills = 500,
//            damage = 250000,
//            lastUpdateTime = Timestamp(System.currentTimeMillis())
//        )
//
//        //when
//        playerRepository.save(player)
//        val found = playerRepository.findById("TestUser")
//
//        //then
//        assertTrue(found.isPresent)
//        assertEquals("TestUser", found.get().name)
//        assertEquals(100, found.get().level)
//    }
//
//}