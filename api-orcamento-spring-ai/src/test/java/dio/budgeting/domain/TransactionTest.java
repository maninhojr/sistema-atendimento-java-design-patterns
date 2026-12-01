package dio.budgeting.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {

    @Test
    void shouldCreateTransactionWithGeneratedId() {
        var transaction = new Transaction("Compra no mercado", 4590, Category.GROCERIES);

        assertNotNull(transaction.getId());
        assertNotNull(transaction.getId().uuid());
        assertEquals("Compra no mercado", transaction.getDescription());
        assertEquals(4590, transaction.getAmount());
        assertEquals(Category.GROCERIES, transaction.getCategory());
    }
}
