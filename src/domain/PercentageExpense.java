package domain;

import java.util.Map;

public class PercentageExpense extends Expense{
  Map<User, Integer> borrowers;

  public PercentageExpense(double amount, String description, String id, Map<User, Double> paidUsers,
      SplitType splitType, String groupId, Map<User, Integer> borrowers) {
    super(amount, description, id, paidUsers, splitType, groupId);
    this.borrowers = borrowers;
  }

  @Override
  public void splitExpense(Expense expense) {

  }
}
