
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdditionTest {

    @Test
    public void testAddition() {

        int a = 110;
        int b = 220;

        int result = Addition.add(a, b);

        assertEquals(530, result);
    }
}
