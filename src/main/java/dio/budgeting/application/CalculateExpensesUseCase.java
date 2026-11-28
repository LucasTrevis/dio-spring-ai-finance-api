
package dio.budgeting.application;

import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CalculateExpensesUseCase {

    private final TransactionRepository transactionRepository;

    public CalculateExpensesUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public long calculate(
            LocalDate startDate,
            LocalDate endDate,
            Category category) {

        List<Transaction> transactions;

        if (category == null) {
            transactions = transactionRepository.findAllByDateBetween(
                    startDate,
                    endDate
            );
        } else {
            transactions = transactionRepository.findAllByCategoryAndDateBetween(
                    category,
                    startDate,
                    endDate
            );
        }

        return transactions.stream()
                .mapToLong(Transaction::getAmount)
                .sum();
    }
}
