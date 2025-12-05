package web.service;

import web.models.User;

import java.util.List;

public interface UserService {
    List<User> listUsers();
    User getUserById(int id);
    void addUser(User user);
    void updateUser(int id, User user);
    void deleteUser(int id);
}
