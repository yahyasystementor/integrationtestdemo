package systementor.integrationtestdemo;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class IntegrationtestdemoApplicationTests {

	@Test
	void contextLoads() {
	}


    @Test
    void shouldReturnHelloWorld (){
        String helloWorld = "Hello World";
        assertEquals("Hello World", helloWorld);
    }



}
