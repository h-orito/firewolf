package com.ort.firewolf.api.controller

import com.ort.firewolf.application.coordinator.PlayerCoordinator
import com.ort.firewolf.application.service.CharachipService
import com.ort.firewolf.application.service.PlayerService
import com.ort.firewolf.application.service.VillageService
import com.ort.firewolf.fw.exception.ControllerExceptionHandler
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verifyNoInteractions
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.method.annotation.AuthenticationPrincipalArgumentResolver
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.test.web.servlet.setup.MockMvcBuilders

class PlayerControllerTest {
    private val playerService: PlayerService = mock(PlayerService::class.java)
    private val villageService: VillageService = mock(VillageService::class.java)

    private val mockMvc: MockMvc =
        MockMvcBuilders
            .standaloneSetup(
                PlayerController(
                    mock(PlayerCoordinator::class.java),
                    mock(CharachipService::class.java),
                    playerService,
                    villageService,
                ),
            )
            .setControllerAdvice(ControllerExceptionHandler())
            .setCustomArgumentResolvers(AuthenticationPrincipalArgumentResolver())
            .build()

    @AfterEach
    fun tearDown() {
        SecurityContextHolder.clearContext()
    }

    @Test
    @DisplayName("未ログインで /my-player を呼ぶと 401 を返す")
    fun myPlayerWithoutLogin() {
        mockMvc.perform(get("/my-player"))
            .andExpect(status().isUnauthorized)

        verifyNoInteractions(playerService, villageService)
    }
}
