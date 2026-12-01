package dio.budgeting.application.output;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransactionOutputTest {

    @Test
    void shouldConvertAmountInCentsToCurrencyValue() {
        var transaction = new Transaction("Compras no mercado", 12590, Category.GROCERIES);

        var output = TransactionOutput.from(transaction);

        assertEquals(125.90, output.value(), 0.001);
        assertEquals("GROCERIES", output.category());
        assertEquals("Compras no mercado", output.description());
    }
}
