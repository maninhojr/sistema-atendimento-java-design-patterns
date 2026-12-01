package dio.budgeting.application.input;

import dio.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

/**
 * Entrada validada do caso de uso. A validação neste nível protege tanto
 * chamadas REST quanto chamadas realizadas pela IA via Tool Calling.
 */
public record PersistTransactionInput(
        @ToolParam(description = "Descrição do gasto") String description,
        @ToolParam(description = "Valor do gasto em centavos") long amount,
        @ToolParam(description = "Categoria da transação") Category category) {

    public PersistTransactionInput {
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("A descrição da transação é obrigatória.");
        }
        description = description.trim();
        if (description.length() > 120) {
            throw new IllegalArgumentException("A descrição deve ter no máximo 120 caracteres.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero (informado em centavos).");
        }
        if (category == null) {
            throw new IllegalArgumentException("A categoria da transação é obrigatória.");
        }
    }
}
