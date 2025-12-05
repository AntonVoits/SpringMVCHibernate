package web.dao;

import web.models.User;

import java.util.List;

public interface UserDao {

    List<User> listUsers();
    User getUserById(int id);
    void addUser(User user);
    void updateUser(int id, User user);
    void deleteUser(int id);
}
