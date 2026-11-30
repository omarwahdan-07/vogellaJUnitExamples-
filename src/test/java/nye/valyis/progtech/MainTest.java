package nye.valyis.progtech;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Main tests")
class MainTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream captured;

    @BeforeEach
    void redirectOut() {
        captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured));
    }

    @AfterEach
    void restoreOut() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("main prints Hello, World!")
    void mainPrintsGreeting() {
        Main.main(new String[0]);
        assertEquals("Hello, World!" + System.lineSeparator(), captured.toString());
    }

    @Test
    @DisplayName("Main can be instantiated")
    void mainInstantiation() {
        new Main();
    }
}
