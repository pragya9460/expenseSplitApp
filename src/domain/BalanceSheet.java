package domain;

import java.util.List;
import java.util.Map;

public class BalanceSheet {
  String groupId;
  double totalAmount;
  Map<User, List<Balance>> allBalance;
}
