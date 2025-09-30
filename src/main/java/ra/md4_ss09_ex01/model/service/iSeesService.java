package ra.md4_ss09_ex01.model.service;

import org.springframework.stereotype.Service;
import ra.md4_ss09_ex01.model.entity.Seed;

import java.util.List;

@Service
public interface iSeesService {
    List<Seed> findAll(int page, int size, String search);
    Long totalPages(int size,String search);
    void initSeedData();
    void saveSeed(Seed seed);
    Seed findByName(String name);
    Seed findById(Long id);
    void updateSeed(Seed seed);
    void deleteSeed(Long id);
}
