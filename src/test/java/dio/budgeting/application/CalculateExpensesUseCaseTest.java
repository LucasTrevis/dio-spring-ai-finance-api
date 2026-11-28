
package dio.budgeting.application;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CalculateExpensesUseCaseTest {

    @Test
    void shouldCalculateExpensesForPeriod() {
        TransactionRepository repository = mock(TransactionRepository.class);

        LocalDate startDate = LocalDate.of(2026, 11, 1);
        LocalDate endDate = LocalDate.of(2026, 11, 30);

        List<Transaction> transactions = List.of(
                new Transaction("Mercado", 15000, Category.GROCERIES, startDate),
                new Transaction("Farmacia", 5000, Category.PHARMA, endDate)
        );

        when(repository.findAllByDateBetween(startDate, endDate))
                .thenReturn(transactions);

        CalculateExpensesUseCase useCase =
                new CalculateExpensesUseCase(repository);

        long total = useCase.calculate(startDate, endDate, null);

        assertEquals(20000L, total);

        verify(repository).findAllByDateBetween(startDate, endDate);
    }

    @Test
    void shouldCalculateExpensesByCategory() {
        TransactionRepository repository = mock(TransactionRepository.class);

        LocalDate startDate = LocalDate.of(2026, 11, 1);
        LocalDate endDate = LocalDate.of(2026, 11, 30);

        List<Transaction> transactions = List.of(
                new Transaction("Mercado", 15000, Category.GROCERIES, startDate)
        );

        when(repository.findAllByCategoryAndDateBetween(
                Category.GROCERIES, startDate, endDate))
                .thenReturn(transactions);

        CalculateExpensesUseCase useCase =
                new CalculateExpensesUseCase(repository);

        long total = useCase.calculate(
                startDate, endDate, Category.GROCERIES);

        assertEquals(15000L, total);

        verify(repository).findAllByCategoryAndDateBetween(
                Category.GROCERIES, startDate, endDate);
    }
}
