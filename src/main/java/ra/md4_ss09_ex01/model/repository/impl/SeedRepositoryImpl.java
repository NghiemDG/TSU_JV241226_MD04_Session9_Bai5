package ra.md4_ss09_ex01.model.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.md4_ss09_ex01.model.entity.Seed;
import ra.md4_ss09_ex01.model.repository.iSeedRepository;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class SeedRepositoryImpl implements iSeedRepository {
    @Autowired
    SessionFactory sessionFactory;
    @Override
    public List<Seed> findAll(int page, int size) {
        Session session = sessionFactory.openSession();
        TypedQuery<Seed> query = session.createQuery("select S from Seed S", Seed.class);
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        List<Seed> seeds = query.getResultList();
        session.close();
        return seeds;
    }

    @Override
    public Long totalPages(int size) {
        Session session = sessionFactory.openSession();
        TypedQuery<Long> query = session.createQuery("select count(S.id) from Seed S", Long.class);
        Long totalPages = (long) Math.ceil((double) query.getSingleResult() / size);
        session.close();
        return totalPages;
    }

    @Override
    public void save(Seed seed) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.save(seed);
            tx.commit();
        } catch (Exception e) {
            tx.rollback();
        } finally {
            session.close();
        }
    }
}
