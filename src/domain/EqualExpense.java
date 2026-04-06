package domain;

import java.util.List;
import java.util.Map;

public class EqualExpense extends Expense {
  List<User> borrowers;

  public EqualExpense(double amount, String description, String id, Map<User, Double> paidUsers,
      SplitType splitType, String groupId, List<User> borrowers) {
    super(amount, description, id, paidUsers, splitType, groupId);
    this.borrowers = borrowers;
  }

  @Override
  public void splitExpense(Expense expense) {
    double totalAmount = expense.getAmount();
    double totalAmountPaidByUsers = 0;
    Map<User, Double> paidUsers = expense.getPaidUsers();
    for (User user : paidUsers.keySet()) {
      totalAmountPaidByUsers += paidUsers.get(user);
    }

    if(totalAmountPaidByUsers != totalAmount) {
      throw new IllegalArgumentException("Total amount paid by users is not equal to total amount");
    }


    double amountPerUser = totalAmount / borrowers.size();
    for (User user : borrowers) {
    }
  }
}
