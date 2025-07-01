package systementor.integrationtestdemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class IntegrationTest {



    @Test
    void shouldFetchXmlFromExternalUrl(){
        System.out.println("Testing integration test");
        String url = "https://axmjqhyyjpat.objectstorage.eu-amsterdam-1.oci.customer-oci.com/n/axmjqhyyjpat/b/aspcodeprod/o/books.xml";
        RestTemplate restTemplate = new RestTemplate();
        String xml = restTemplate.getForObject(url, String.class);

        assertNotNull(xml.contains("<catalog>"));
        assertNotNull(xml.contains("<author>"));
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
