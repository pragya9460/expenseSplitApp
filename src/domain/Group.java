package domain;

import java.util.List;

public class Group {
  String id;
  String groupName;
  List<User> users;
  List<Expense> expenses;
  BalanceSheet balanceSheet;

  public Group(String id, String groupName, List<User> users, List<Expense> expenses) {
    this.id = id;
    this.groupName = groupName;
    this.users = users;
    this.expenses = expenses;
    this.balanceSheet = new BalanceSheet();
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getGroupName() {
    return groupName;
  }

  public void setGroupName(String groupName) {
    this.groupName = groupName;
  }

  public List<User> getUsers() {
    return users;
  }

  public void setUsers(List<User> users) {
    this.users = users;
  }

  public List<Expense> getExpenses() {
    return expenses;
  }

  public void setExpenses(List<Expense> expenses) {
    this.expenses = expenses;
  }

  public BalanceSheet getBalanceSheet() {
    return balanceSheet;
  }

  public void setBalanceSheet(BalanceSheet balanceSheet) {
    this.balanceSheet = balanceSheet;
  }

  public void addUserToGroup(User user) {
    users.add(user);
  }
}
