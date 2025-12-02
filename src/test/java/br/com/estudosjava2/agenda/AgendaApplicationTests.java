package br.com.estudosjava2.agenda;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")  // ← Isso carrega application-test.properties
class AgendaApplicationTests {
    @Test
    void contextLoads() {
        // Teste vazio - só verifica se o contexto carrega
    }
}