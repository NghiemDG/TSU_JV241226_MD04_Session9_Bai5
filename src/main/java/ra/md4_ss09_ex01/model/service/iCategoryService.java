package ra.md4_ss09_ex01.model.service;

import org.springframework.stereotype.Service;
import ra.md4_ss09_ex01.model.entity.Category;

import java.util.List;

@Service
public interface iCategoryService {
    void save(Category category);
    void initData();
    List<Category> findAll();
    Category findByName(String name);
}
