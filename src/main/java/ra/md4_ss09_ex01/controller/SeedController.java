package ra.md4_ss09_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.md4_ss09_ex01.model.entity.Seed;
import ra.md4_ss09_ex01.model.service.impl.SeedServiceImpl;

import java.util.List;

@Controller
@RequestMapping("/seeds")
public class SeedController {
    @Autowired
    SeedServiceImpl seedService;

    @GetMapping
    public String findAll(Model model, @RequestParam(value = "page", defaultValue = "1") int page,
                          @RequestParam(value = "size", defaultValue = "5") int size,
                          @RequestParam(value = "currentPage", defaultValue = "1") int currentPage) {
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("totalPages", seedService.totalPages(size));
        model.addAttribute("seeds", seedService.findAll(page, size));
        return "list";
    }

    @GetMapping("/init")
    public String init() {
        seedService.initSeedData();
        return "redirect:/seeds";
    }
}
