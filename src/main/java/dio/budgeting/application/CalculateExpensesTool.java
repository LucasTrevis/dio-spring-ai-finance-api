
package dio.budgeting.application;

import dio.budgeting.domain.Category;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CalculateExpensesTool {

    private final CalculateExpensesUseCase calculateExpensesUseCase;

    public CalculateExpensesTool(
            CalculateExpensesUseCase calculateExpensesUseCase) {
        this.calculateExpensesUseCase = calculateExpensesUseCase;
    }

    @Tool(
        name = "calculate-expenses",
        description = "Calcula o total de gastos financeiros em um período, opcionalmente filtrando por categoria."
    )
    public String execute(
            @ToolParam(description = "Data inicial no formato yyyy-MM-dd")
            LocalDate startDate,

            @ToolParam(description = "Data final no formato yyyy-MM-dd")
            LocalDate endDate,

            @ToolParam(description = "Categoria da transação: GROCERIES, PHARMA ou AUTO. Se nenhuma categoria for solicitada, usar null")
            Category category) {

        if (startDate == null || endDate == null) {
            return "Não foi possível calcular: informe o período da consulta.";
        }

        if (startDate.isAfter(endDate)) {
            return "A data inicial não pode ser posterior à data final.";
        }

        long total = calculateExpensesUseCase.calculate(
                startDate,
                endDate,
                category
        );

        return String.format(
                "Total gasto no período de %s até %s: R$ %.2f",
                startDate,
                endDate,
                total / 100.0
        );
    }
}
