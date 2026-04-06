import domain.BalanceSheet;
import domain.EqualExpense;
import domain.Expense;
import domain.Group;
import domain.SplitType;
import domain.User;
import java.util.List;
import java.util.Map;
import services.ExpenseService;
import services.GroupService;
import services.UserService;

public class ExpenseSplitAppDemo {
  public static void main(String[] args) {
    // 4-5 User, 1 group, 2-3 Expense(From DifferentType), show balanceSheet
    UserService userService = UserService.getInstance();

    User user1 = new User("1", "user1");
    User user2 = new User("2", "user2");
    User user3 = new User("3", "user3");
    User user4 = new User("4", "user4");
    userService.addUser(user1);
    userService.addUser(user2);
    userService.addUser(user3);
    userService.addUser(user4);

    GroupService groupService = GroupService.getInstance();

    Group group = new Group("1", "group1", List.of(user1, user2, user3, user4), List.of());

    groupService.addGroup(group);

    groupService.addUserToGroup("1", user1);
    groupService.addUserToGroup("1", user2);
    groupService.addUserToGroup("1", user3);
    groupService.addUserToGroup("1", user4);

    ExpenseService expenseService = ExpenseService.getInstance();

    Map<User, Double> paidUsersMap = Map.of(user1, 10.0, user2, 10.0, user3, 10.0, user4, 10.0);
    Expense expense = new EqualExpense(40.0, "expense1", "1", paidUsersMap,
        SplitType.EQUAL, "1", List.of(user1, user2, user3, user4));

    expenseService.addExpense(expense);
    expenseService.splitExpenses(expense);

    BalanceSheet balanceSheet = groupService.getBalanceSheet("1");
    System.out.println("BalanceSheet : " + balanceSheet);
  }
}