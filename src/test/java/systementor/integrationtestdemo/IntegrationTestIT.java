package systementor.integrationtestdemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class IntegrationTestIT {


    public static String lastName = "<lastName>";
    public static String state = "<state>";


    @Test
    void shouldFetchXmlFromExternalUrl(){
        System.out.println("Testing integration test");
        String url = "https://mocktarget.apigee.net/xml";
        TestRestTemplate restTemplate = new TestRestTemplate();
        String xml = restTemplate.getForObject(url, String.class);

        assertNotNull(xml.contains(lastName));
        assertNotNull(xml.contains(state));
    }



    @Test
    void shouldReturnJsonFromExternalUrl(){
        System.out.println("Testing JSON");
        String url = "https://fakestoreapi.com/products";
        TestRestTemplate restTemplate = new TestRestTemplate();
        String json = restTemplate.getForObject(url, String.class);
        assertNotNull(json.contains("title"));

    }


}
