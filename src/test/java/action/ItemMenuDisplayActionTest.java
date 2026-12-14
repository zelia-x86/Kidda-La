package action;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class ItemMenuDisplayActionTest {

    @Test
    public void testExecute() throws Exception {

        ItemMenuDisplayAction action =
            new ItemMenuDisplayAction();

        String[][] result = action.execute();

        assertNotNull(result);

        for (String[] row : result) {
            assertNotNull(row);
        }
    }
}