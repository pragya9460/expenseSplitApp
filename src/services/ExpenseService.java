package services;

import domain.EqualExpense;
import domain.Expense;
import java.util.List;

public class ExpenseService {
  List<Expense> expenses;

  private static volatile ExpenseService instance;

  private ExpenseService() {
  }

  public static ExpenseService getInstance() {
    if (instance == null) {
      synchronized (ExpenseService.class) {
        if (instance == null) {
          instance = new ExpenseService();
        }
      }
    }
    return instance;
  }

  public List<Expense> getExpenses() {
    return expenses;
  }

  public void addExpense(Expense expense) {
    expenses.add(expense);
  }

  public void splitExpenses(Expense expense) {
    expense.splitExpense(expense);
  }
}
