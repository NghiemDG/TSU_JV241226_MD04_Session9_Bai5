package ra.md4_ss09_ex01.model.repository;

import org.springframework.stereotype.Repository;
import ra.md4_ss09_ex01.model.entity.Seed;

import java.util.List;

@Repository
public interface iSeedRepository {
    List<Seed> findAll(int page, int size);
    Long totalPages(int size);
    void save(Seed seed);
    Seed findByName(String name);
    Seed findById(Long id);
    void updateSeed(Seed seed);
}
