package systementor.integrationtestdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UnitTest {



    @Test
    void shouldReturnHello(){
        System.out.println("Test unit");
        String hello = "Hello World";
        assertEquals("Hello World", hello);
    }
}
