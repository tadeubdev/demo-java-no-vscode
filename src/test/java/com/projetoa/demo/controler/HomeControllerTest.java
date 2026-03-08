package com.projetoa.demo.controler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.projetoa.demo.service.HomeService;

@ExtendWith(MockitoExtension.class)
class HomeControllerTest {

    @Mock
    private HomeService homeService;

    @InjectMocks
    private HomeController homeController;

    @Test
    void shouldReturnServiceMessageForGivenName() {
        when(homeService.getMessage("Ana")).thenReturn("Hello, Ana! Today is 08/03/2026 10:30h.");

        String response = homeController.home("Ana");

        assertEquals("Hello, Ana! Today is 08/03/2026 10:30h.", response);
    }
}
