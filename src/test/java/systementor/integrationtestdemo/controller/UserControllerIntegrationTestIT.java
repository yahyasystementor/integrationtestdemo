package systementor.integrationtestdemo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class UserControllerIntegrationTestIT {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void shouldReturn200AndHelloWorld(){
        System.out.println("Running test");
        var resp = restTemplate.getForEntity("/hello", String.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(resp.getBody()).isEqualTo("Hello World");
        System.out.println("Test is done");
    }
}
