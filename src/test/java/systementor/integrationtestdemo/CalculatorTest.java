package systementor.integrationtestdemo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {


    @Test
    public void add_should_return_a_plus_b(){
        Calculator calculator = new Calculator();
        int results = calculator.add(2,2);
        assertEquals(results,4);
    }

}
