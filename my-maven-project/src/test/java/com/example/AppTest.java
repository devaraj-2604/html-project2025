import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testMain() {
        // Assuming App has a method that returns a welcome message
        String expected = "Welcome to the application!";
        String actual = App.getWelcomeMessage(); // Replace with actual method call
        assertEquals(expected, actual);
    }
}