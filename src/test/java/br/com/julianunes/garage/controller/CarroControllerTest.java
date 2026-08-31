import br.com.julianunes.garage.entity.Carro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CarroControllerTest {

    @LocalServerPort
    private int porta;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void deveListarTodosOsCarros() {

        ResponseEntity<Carro[]> resposta = restTemplate.getForEntity(
                "http://localhost:" + porta + "/carros",
                Carro[].class
        );

        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertNotNull(resposta.getBody());
    }

    @Test
    void deveBuscarCarroPorMarca() {

        ResponseEntity<Carro[]> resposta = restTemplate.getForEntity(
                "http://localhost:" + porta + "/carros/marca/Toyota",
                Carro[].class
        );

        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertNotNull(resposta.getBody());
    }

    @Test
    void deveBuscarCarroPorModelo() {

        ResponseEntity<Carro[]> resposta = restTemplate.getForEntity(
                "http://localhost:" + porta + "/carros/modelo/Corolla",
                Carro[].class
        );

        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertNotNull(resposta.getBody());
    }

    @Test
    void deveBuscarCarroPorAno() {

        ResponseEntity<Carro[]> resposta = restTemplate.getForEntity(
                "http://localhost:" + porta + "/carros/ano/2022",
                Carro[].class
        );

        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertNotNull(resposta.getBody());
    }

    @Test
    void deveBuscarCarroPorStatus() {

        ResponseEntity<Carro[]> resposta = restTemplate.getForEntity(
                "http://localhost:" + porta + "/carros/status/DISPONIVEL",
                Carro[].class
        );

        assertEquals(HttpStatus.OK, resposta.getStatusCode());
        assertNotNull(resposta.getBody());
    }
}
