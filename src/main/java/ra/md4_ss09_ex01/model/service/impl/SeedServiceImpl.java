package ra.md4_ss09_ex01.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_ss09_ex01.model.entity.Category;
import ra.md4_ss09_ex01.model.entity.Seed;
import ra.md4_ss09_ex01.model.repository.impl.CategoryRepositoryImpl;
import ra.md4_ss09_ex01.model.repository.impl.SeedRepositoryImpl;
import ra.md4_ss09_ex01.model.service.iSeesService;

import java.util.List;

@Service
public class SeedServiceImpl implements iSeesService {
    @Autowired
    SeedRepositoryImpl seedRepository;
    @Autowired
    CategoryRepositoryImpl categoryRepository;

    @Override
    public List<Seed> findAll(int page, int size, String search) {
        return  seedRepository.findAll(page, size,search);
    }

    @Override
    public Long totalPages(int size, String search) {
        return seedRepository.totalPages(size,search);
    }

    @Override
    public void saveSeed(Seed seed) {
        seedRepository.save(seed);
    }

    @Override
    public void initSeedData() {
        Category hoa = categoryRepository.findByName("Hoa và Cây cảnh");
        Category rau = categoryRepository.findByName("Rau củ");
        Category anQua = categoryRepository.findByName("Cây ăn quả ngắn ngày");
        Category luongThuc = categoryRepository.findByName("Lương thực");
        Category duocLieu = categoryRepository.findByName("Cây dược liệu");
        seedRepository.save(new Seed(null, "Hoa Hồng", 100, hoa));
        seedRepository.save(new Seed(null, "Hoa Cúc", 120, hoa));
        seedRepository.save(new Seed(null, "Hoa Lan", 80, hoa));
        seedRepository.save(new Seed(null, "Cà Chua", 200, rau));
        seedRepository.save(new Seed(null, "Cải Ngọt", 150, rau));
        seedRepository.save(new Seed(null, "Dưa Chuột", 180, rau));
        seedRepository.save(new Seed(null, "Xà Lách", 130, rau));
        seedRepository.save(new Seed(null, "Dưa Hấu", 90, anQua));
        seedRepository.save(new Seed(null, "Dưa Lưới", 70, anQua));
        seedRepository.save(new Seed(null, "Đu Đủ", 60, anQua));
        seedRepository.save(new Seed(null, "Ngô", 300, luongThuc));
        seedRepository.save(new Seed(null, "Lúa", 500, luongThuc));
        seedRepository.save(new Seed(null, "Đậu Nành", 250, luongThuc));
        seedRepository.save(new Seed(null, "Húng Quế", 110, duocLieu));
        seedRepository.save(new Seed(null, "Rau Má", 140, duocLieu));
        seedRepository.save(new Seed(null, "Tía Tô", 95, duocLieu));
    }

    @Override
    public Seed findByName(String name) {
        return  seedRepository.findByName(name);
    }

    @Override
    public Seed findById(Long id) {
        return seedRepository.findById(id);
    }

    @Override
    public void updateSeed(Seed seed) {
        seedRepository.updateSeed(seed);
    }

    @Override
    public void deleteSeed(Long id) {
        seedRepository.deleteById(id);
    }
}
