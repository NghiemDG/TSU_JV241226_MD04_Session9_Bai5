package ra.md4_ss09_ex01.model.service;

import org.springframework.stereotype.Service;
import ra.md4_ss09_ex01.model.entity.User;


@Service
public interface iUserService {
    void isRegistered(User user);
    User findByUsername(String username);
    User login(String username, String password);
}
