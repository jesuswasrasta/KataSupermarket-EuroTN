import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class CustomerDisplayImplTest {
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    @BeforeEach
    void setUp() {
       System.setOut(new PrintStream(outContent));
    }

    @Test
    void display() {
        CustomerDisplayImpl customerDisplay = new CustomerDisplayImpl();
        customerDisplay.display(100);

        assertEquals("Totale: 100", outContent.toString());
    }
}