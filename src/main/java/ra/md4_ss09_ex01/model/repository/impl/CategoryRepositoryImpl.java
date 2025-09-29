package ra.md4_ss09_ex01.model.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.md4_ss09_ex01.model.entity.Category;
import ra.md4_ss09_ex01.model.repository.iCategoryRepository;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class CategoryRepositoryImpl implements iCategoryRepository {
    @Autowired
    SessionFactory sessionFactory;

    @Override
    public void save(Category category) {
        Session ss = sessionFactory.openSession();
        Transaction tx = ss.beginTransaction();
        try {
            ss.save(category);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            ss.close();
        }
    }

    @Override
    public List<Category> findAll() {
        Session ss = sessionFactory.openSession();
        TypedQuery<Category> query = ss.createQuery("select c from Category c", Category.class);
        List<Category> list = query.getResultList();
        ss.close();
        return list;
    }

    @Override
    public Category findByName(String name) {
        Session ss = sessionFactory.openSession();
        TypedQuery<Category> query = ss.createQuery("select c from Category c where c.cateName = :name", Category.class);
        query.setParameter("name", name);
        Category category = query.getSingleResult();
        ss.close();
        return category;
    }


}
