package ra.md4_ss09_ex01.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_ss09_ex01.model.entity.User;
import ra.md4_ss09_ex01.model.repository.impl.UserRepoImpl;
import ra.md4_ss09_ex01.model.service.iUserService;


@Service
public class UserService implements iUserService {
    @Autowired
    UserRepoImpl userRepo;

    @Override
    public void isRegistered(User user) {
        userRepo.isRegistered(user);
    }

    @Override
    public User findByUsername(String username) {
        return userRepo.findByUsername(username);
    }

    @Override
    public User login(String username, String password) {
        User user = userRepo.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }
}
