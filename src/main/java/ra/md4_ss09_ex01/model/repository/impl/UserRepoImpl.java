package ra.md4_ss09_ex01.model.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.md4_ss09_ex01.model.entity.User;
import ra.md4_ss09_ex01.model.repository.iUserRepo;

import javax.persistence.TypedQuery;
import java.util.List;


@Repository
public class UserRepoImpl implements iUserRepo {
    @Autowired
    SessionFactory sessionFactory;

    @Override
    public void isRegistered(User user) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.save(user);
            tx.commit();
        } catch (Exception ex) {
            tx.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public User findByUsername(String username) {
        Session session = sessionFactory.openSession();
        TypedQuery<User> query = session.createQuery("from User u where u.username=:username", User.class);
        query.setParameter("username", username);
        List<User> list = query.getResultList();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
