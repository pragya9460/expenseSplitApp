package domain;

import java.util.Map;

public class UnequalExpense extends Expense {
  Map<User, Double> borrowers;

  public UnequalExpense(double amount, String description, String id, Map<User, Double> paidUsers,
      SplitType splitType, String groupId, Map<User, Double> borrowers) {
    super(amount, description, id, paidUsers, splitType, groupId);
    this.borrowers = borrowers;
  }

  @Override
  public void splitExpense(Expense expense) {

  }
}
