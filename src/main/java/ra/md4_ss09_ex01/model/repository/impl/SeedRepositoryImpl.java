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
    public List<Seed> findAll(int page, int size, String search) {
        Session session = sessionFactory.openSession();
        StringBuilder sb = new StringBuilder("select S from Seed S where 1=1 ");
        if(search != null && !search.isEmpty()){
            sb.append(" and S.seedName like :search ");
        }
        TypedQuery<Seed> query = session.createQuery(sb.toString(), Seed.class);
        if(search != null && !search.isEmpty()){
            query.setParameter("search", "%"+search+"%");
        }
        query.setFirstResult((page - 1) * size);
        query.setMaxResults(size);
        List<Seed> seeds = query.getResultList();
        session.close();
        return seeds;
    }

    @Override
    public Long totalPages(int size, String search) {
        Session session = sessionFactory.openSession();
        StringBuilder sb = new StringBuilder("select count(S.id) from Seed S where 1=1 ");
        if(search != null && !search.isEmpty()){
            sb.append(" and S.seedName like :search ");
        }
        TypedQuery<Long> query = session.createQuery(sb.toString(), Long.class);
        if(search != null && !search.isEmpty()){
            query.setParameter("search", "%"+search+"%");
        }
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

    @Override
    public Seed findByName(String name) {
        Session session = sessionFactory.openSession();
        TypedQuery<Seed> query = session.createQuery("select S from Seed S where S.seedName = :name", Seed.class);
        query.setParameter("name", name);
        List<Seed> seeds = query.getResultList();
        session.close();
        return seeds.isEmpty() ? null : seeds.get(0);
    }

    @Override
    public Seed findById(Long id) {
        Session session = sessionFactory.openSession();
        Seed seed = session.get(Seed.class, id);
        session.close();
        return seed;
    }

    @Override
    public void updateSeed(Seed seed) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.update(seed);
            tx.commit();
        }  catch (Exception e) {
            tx.rollback();
        }  finally {
            session.close();
        }
    }

    @Override
    public void deleteById(Long id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        try {
            session.delete(findById(id));
            tx.commit();
        }   catch (Exception e) {
            tx.rollback();
        }   finally {
            session.close();
        }
    }
}
