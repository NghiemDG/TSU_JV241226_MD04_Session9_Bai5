package ra.md4_ss09_ex01.model.repository;

import org.springframework.stereotype.Repository;
import ra.md4_ss09_ex01.model.entity.User;


@Repository
public interface iUserRepo {
    void isRegistered(User user);
    User findByUsername(String username);
}
