package systementor.integrationtestdemo;

import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class IntegrationTestIT {



    @Test
    void shouldFetchXmlFromExternalUrl(){
        System.out.println("Testing integration test");
        String url = "https://mocktarget.apigee.net/xml";
        RestTemplate restTemplate = new RestTemplate();
        String xml = restTemplate.getForObject(url, String.class);

        assertNotNull(xml.contains("<lastName>"));
        assertNotNull(xml.contains("<state>"));
    }



    @Test
    void shouldReturnJsonFromExternalUrl(){
        System.out.println("Testing JSON");
        String url = "https://fakestoreapi.com/products";
        RestTemplate restTemplate = new RestTemplate();
        String json = restTemplate.getForObject(url, String.class);
        assertNotNull(json.contains("title"));

    }
}
