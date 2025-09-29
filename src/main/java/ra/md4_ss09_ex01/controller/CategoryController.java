package ra.md4_ss09_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.md4_ss09_ex01.model.service.impl.CategoryServiceImpl;

@Controller
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    CategoryServiceImpl categoryService;

    @GetMapping
    public String category(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        return "list";
    }

    @GetMapping("/init")
    public String init(Model model) {
        categoryService.initData();
        return "list";
    }
}
