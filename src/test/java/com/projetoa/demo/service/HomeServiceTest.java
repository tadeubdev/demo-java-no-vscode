package com.projetoa.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class HomeServiceTest {

    @Mock
    private DateService dateService;

    @InjectMocks
    private HomeService homeService;

    @Test
    void shouldBuildGreetingMessageUsingDateServiceValue() {
        when(dateService.getTodayBrFormatted()).thenReturn("08/03/2026 10:30h");

        String message = homeService.getMessage("Maria");

        assertEquals("Hello, Maria! Today is 08/03/2026 10:30h.", message);
    }
}
