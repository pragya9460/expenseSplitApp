package services;

import domain.User;
import java.util.List;

public class UserService {
  List<User> users;
  private static volatile UserService instance;

  private UserService() {

  }

  public static UserService getInstance() {
    if (instance == null) {
      synchronized (UserService.class) {
        if (instance == null) {
          instance = new UserService();
        }
      }
    }
    return instance;
  }

  public List<User> getUsers() {
    return users;
  }

  public void addUser(User user) {
    users.add(user);
  }
}
