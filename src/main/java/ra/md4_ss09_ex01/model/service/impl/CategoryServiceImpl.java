package ra.md4_ss09_ex01.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_ss09_ex01.model.entity.Category;
import ra.md4_ss09_ex01.model.repository.impl.CategoryRepositoryImpl;
import ra.md4_ss09_ex01.model.service.iCategoryService;

import java.util.List;

@Service
public class CategoryServiceImpl implements iCategoryService {

    @Autowired
    CategoryRepositoryImpl cateRepo;

    @Override
    public void save(Category category) {
        cateRepo.save(category);
    }

    @Override
    public void initData() {
        cateRepo.save(new Category(null, "Hoa và Cây cảnh", "Các loại hạt giống hoa và cây cảnh"));
        cateRepo.save(new Category(null, "Rau củ", "Hạt giống rau xanh và củ quả"));
        cateRepo.save(new Category(null, "Cây ăn quả ngắn ngày", "Hạt giống cây ăn quả"));
        cateRepo.save(new Category(null, "Lương thực", "Các loại hạt giống ngũ cốc, đậu, mè"));
        cateRepo.save(new Category(null, "Cây dược liệu", "Hạt giống các loại cây thuốc, thảo mộc"));
    }

    @Override
    public List<Category> findAll() {
        return cateRepo.findAll();
    }

    @Override
    public Category findByName(String name) {
        return cateRepo.findByName(name);
    }
}
