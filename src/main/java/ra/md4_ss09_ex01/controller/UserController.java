package ra.md4_ss09_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.md4_ss09_ex01.model.entity.User;
import ra.md4_ss09_ex01.model.service.impl.UserService;

import javax.servlet.http.HttpSession;


@Controller

public class UserController {
    @Autowired
    UserService  userService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String processRegisterForm(@ModelAttribute("user") User user,
                                      @RequestParam("confirmPassword") String confirmPassword,
                                      Model model) {
        if (!confirmPassword.equals(user.getPassword())) {
            model.addAttribute("confirmPassword", confirmPassword);
            model.addAttribute("user", user);
            model.addAttribute("message", "Xác nhận mật khẩu không chính xác.");
            return "redirect:/register";
        }
        userService.isRegistered(user);
        return "redirect:/login";
    }
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }
    @PostMapping("/login")
    public String processLoginForm(@ModelAttribute("user") User user, Model model, HttpSession  session) {
        User loggedUser = userService.login(user.getUsername(), user.getPassword());
        if (loggedUser != null) {
            session.setAttribute("loggedUser", loggedUser);
            return "redirect:/seeds";
        } else {
            if (!user.getPassword().equals(userService.findByUsername(user.getUsername()))) {
                model.addAttribute("user", user);
                model.addAttribute("message","Mật khẩu không chính xác" );
                return "redirect:/login";
            }
            if (userService.findByUsername(user.getUsername()) == null) {
                model.addAttribute("user", user);
                model.addAttribute("message","Tài khoản không tồn tại");
                return "redirect:/login";
            }
        }
        return "redirect:/login";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
