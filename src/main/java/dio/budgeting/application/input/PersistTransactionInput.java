package dio.budgeting.application.input;
import dio.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.ToolParam;

import java.time.LocalDate;

public record PersistTransactionInput(
        @ToolParam(description = "Descrição do gasto")
        String description,

        @ToolParam(description = "Valor do gasto em centavos")
        long amount,

        @ToolParam(description = "Categoria de uma transação")
        Category category,

        @ToolParam(description = "Data da transação no formato yyyy-MM-dd. Se não informada, usar a data atual")
        LocalDate date
) {}