package dio.budgeting.application.input;

import dio.budgeting.domain.Category;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersistTransactionInputTest {

    @Test
    void shouldAcceptValidTransactionAndTrimDescription() {
        var input = new PersistTransactionInput("  Compras no mercado  ", 12590, Category.GROCERIES);

        assertEquals("Compras no mercado", input.description());
        assertEquals(12590, input.amount());
        assertEquals(Category.GROCERIES, input.category());
    }

    @Test
    void shouldRejectBlankDescription() {
        var exception = assertThrows(IllegalArgumentException.class,
                () -> new PersistTransactionInput("   ", 1000, Category.GROCERIES));

        assertEquals("A descrição da transação é obrigatória.", exception.getMessage());
    }

    @Test
    void shouldRejectDescriptionLongerThan120Characters() {
        String description = "a".repeat(121);

        assertThrows(IllegalArgumentException.class,
                () -> new PersistTransactionInput(description, 1000, Category.GROCERIES));
    }

    @Test
    void shouldRejectZeroOrNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersistTransactionInput("Compra", 0, Category.GROCERIES));
        assertThrows(IllegalArgumentException.class,
                () -> new PersistTransactionInput("Compra", -1, Category.GROCERIES));
    }

    @Test
    void shouldRejectMissingCategory() {
        assertThrows(IllegalArgumentException.class,
                () -> new PersistTransactionInput("Compra", 1000, null));
    }
}
