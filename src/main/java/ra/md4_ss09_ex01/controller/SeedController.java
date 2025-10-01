package ra.md4_ss09_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.md4_ss09_ex01.model.entity.Seed;
import ra.md4_ss09_ex01.model.service.impl.CategoryServiceImpl;
import ra.md4_ss09_ex01.model.service.impl.SeedServiceImpl;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/seeds")
public class SeedController {
    @Autowired
    SeedServiceImpl seedService;
    @Autowired
    CategoryServiceImpl categoryService;

    @GetMapping
    public String findAll(Model model, @RequestParam(value = "page", defaultValue = "1") int page,
                          @RequestParam(value = "size", defaultValue = "5") int size,
                          @RequestParam(value = "currentPage", defaultValue = "1") int currentPage,
                          @RequestParam(value = "search" , defaultValue = "") String search,
                          HttpSession session) {
        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }
        model.addAttribute("search", search);
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("totalPages", seedService.totalPages(size,search));
        model.addAttribute("seeds", seedService.findAll(page, size, search));
        return "list";
    }

    @GetMapping("/init")
    public String init() {
        seedService.initSeedData();
        return "redirect:/seeds";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("seed", new Seed());
        return "add";
    }

    @PostMapping("/add")
    public String add(Model model, @ModelAttribute("seed") Seed seed) {
        if (seedService.findByName(seed.getSeedName()) != null || seed.getSeedName().trim().isEmpty()) {
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("error", "Tên không được bỏ trống hoặc đã tồn tại");
            return "add";
        }
        if (seed.getCategory().getId() == null || seed.getCategory().getId() == 0) {
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("error", "Vui lòng chọn danh mục");
            return "add";
        }
        seedService.saveSeed(seed);
        return "redirect:/seeds";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("seed", seedService.findById(id));
        return "edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model, @ModelAttribute("seed") Seed seed) {
        model.addAttribute("categories", categoryService.findAll());
        if (seed.getSeedName().trim().isEmpty()) {
            model.addAttribute("error", "Tên không được bỏ trống");
            return "edit";
        }
        Seed existingSeed = seedService.findByName(seed.getSeedName());
        if (existingSeed != null && !existingSeed.getId().equals(seed.getId())) {
            model.addAttribute("error", "Tên hạt giống đã tồn tại!");
            return "edit";
        }
        if (seed.getCategory().getId() == null || seed.getCategory().getId() == 0) {
            model.addAttribute("error", "Vui lòng chọn danh mục");
        }
        seedService.updateSeed(seed);
        return "redirect:/seeds";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        seedService.deleteSeed(id);
        return "redirect:/seeds";
    }
}
