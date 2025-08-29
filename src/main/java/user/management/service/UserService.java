package user.management.service;

import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import user.management.controller.model.UserData;
import user.management.dao.UserDao;   // your repository
import user.management.entity.User;

@Service
public class UserService {

    @Autowired
    private UserDao userDao;

    @Transactional(readOnly = false)
    public UserData saveUser(UserData userData) {
        User user = userData.toUser();
        User dbUser = userDao.save(user);
        return new UserData(dbUser);
    }

    @Transactional(readOnly = true)
    public UserData retrieveUserById(Long userId) {
        User user = findUserById(userId);
        return new UserData(user);
    }

    @Transactional(readOnly = true)
    public List<UserData> retrieveAllUsers() {
        List<User> userEntities = userDao.findAll();
        List<UserData> userDtos = new LinkedList<>();

        userEntities.sort((u1, u2) -> u1.getUsername().compareTo(u2.getUsername())); // sort by username

        for (User user : userEntities) {
            UserData userData = new UserData(user);
            userDtos.add(userData);
        }

        return userDtos;
    }

    @Transactional(readOnly = false)
    public void deleteUser(Long userId) {
        User user = findUserById(userId);
        userDao.delete(user);
    }

    private User findUserById(Long userId) {
        return userDao.findById(userId)
                .orElseThrow(() -> new NoSuchElementException(
                        "User with ID=" + userId + " was not found"));
    }
}
