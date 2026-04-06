package services;

import domain.BalanceSheet;
import domain.Group;
import domain.User;
import java.util.List;

public class GroupService {
  List<Group> groups;


  private static volatile GroupService instance;

  private GroupService() {

  }

  public static GroupService getInstance() {
    if (instance == null) {
      synchronized (GroupService.class) {
        if (instance == null) {
          instance = new GroupService();
        }
      }
    }
    return instance;
  }

  public List<Group> getGroups() {
    return groups;
  }

  public void addGroup(Group group) {
    groups.add(group);
  }

  public void addUserToGroup(String groupId, User user) {
    Group group = groups.get(Integer.parseInt(groupId));
    group.addUserToGroup(user);
  }

  public BalanceSheet getBalanceSheet(String groupId) {
    Group group = groups.get(Integer.parseInt(groupId));

    return group.getBalanceSheet();
  }
}
