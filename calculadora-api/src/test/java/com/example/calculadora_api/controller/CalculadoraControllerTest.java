package com.example.calculadora_api.controller;

import com.example.calculadora_api.service.CalculadoraService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CalculadoraController.class)
class CalculadoraControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockitoBean
    private CalculadoraService calculadoraService;
    
    @Test
    void testSomar() throws Exception {
        when(calculadoraService.somar(5, 3)).thenReturn(8.0);
        
        mockMvc.perform(get("/api/calculadora/somar")
                .param("a", "5")
                .param("b", "3"))
                .andExpect(status().isOk())
                .andExpect(content().string("8.0"));
    }
    
    @Test
    void testSubtrair() throws Exception {
        when(calculadoraService.subtrair(10, 4)).thenReturn(6.0);
        
        mockMvc.perform(get("/api/calculadora/subtrair")
                .param("a", "10")
                .param("b", "4"))
                .andExpect(status().isOk())
                .andExpect(content().string("6.0"));
    }
}