package com.apextracker.backend

import com.apextracker.backend.model.Player
import com.apextracker.backend.repository.PlayerRepository
import com.apextracker.backend.service.PlayerService
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableScheduling
class BackendApplication

fun main(args: Array<String>) {
	runApplication<BackendApplication>(*args)
}
