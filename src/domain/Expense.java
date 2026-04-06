package domain;

import java.util.Map;

public abstract class Expense {
  double amount;
  String description;
  String id;
  Map<User, Double> paidUsers;
  SplitType splitType;
  String groupId;

  public Expense(double amount, String description, String id, Map<User, Double> paidUsers,
      SplitType splitType, String groupId) {
    this.amount = amount;
    this.description = description;
    this.id = id;
    this.paidUsers = paidUsers;
    this.splitType = splitType;
    this.groupId = groupId;
  }

  public double getAmount() {
    return amount;
  }

  public void setAmount(double amount) {
    this.amount = amount;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public Map<User, Double> getPaidUsers() {
    return paidUsers;
  }

  public void setPaidUsers(Map<User, Double> paidUsers) {
    this.paidUsers = paidUsers;
  }

  public SplitType getSplitType() {
    return splitType;
  }

  public void setSplitType(SplitType splitType) {
    this.splitType = splitType;
  }

  public String getGroupId() {
    return groupId;
  }

  public void setGroupId(String groupId) {
    this.groupId = groupId;
  }

  public abstract void splitExpense(Expense expense);
}
