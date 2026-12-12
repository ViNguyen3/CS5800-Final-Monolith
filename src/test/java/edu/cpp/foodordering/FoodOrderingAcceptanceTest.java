package edu.cpp.foodordering;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FoodOrderingAcceptanceTest {
    @Test void customerCompletesTwoOrdersThroughApplication() {
        var original = System.out;
        var output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            FoodOrderingApp.main(new String[]{"--demo"});
        } finally {
            System.setOut(original);
        }
        String text = output.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Order #1"));
        assertTrue(text.contains("Total: $10.50"));
        assertTrue(text.contains("Simulated card payment approved"));
        assertTrue(text.contains("Order #2"));
        assertTrue(text.contains("Total: $12.00"));
        assertTrue(text.contains("Cash payment selected"));
        assertTrue(text.contains("Status: CONFIRMED"));
    }
}
