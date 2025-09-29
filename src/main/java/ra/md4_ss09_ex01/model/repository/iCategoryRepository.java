package ra.md4_ss09_ex01.model.repository;

import org.springframework.stereotype.Repository;
import ra.md4_ss09_ex01.model.entity.Category;

import java.util.List;

@Repository
public interface iCategoryRepository {
    void save(Category category);
    List<Category> findAll();
    Category findByName(String name);
}
