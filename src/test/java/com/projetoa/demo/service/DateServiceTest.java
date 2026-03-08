package com.projetoa.demo.service;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DateServiceTest {

    @Test
    void shouldReturnDateTimeInBrazilianFormat() {
        DateService dateService = new DateService();

        String formatted = dateService.getTodayBrFormatted();

        assertTrue(
                formatted.matches("\\d{2}/\\d{2}/\\d{4} \\d{2}:\\d{2}h"),
                "Expected format dd/MM/yyyy HH:mmh, but got: " + formatted);
    }
}
