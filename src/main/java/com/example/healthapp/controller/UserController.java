package com.example.healthapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.healthapp.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * ログイン画面を表示する
     */
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // src/main/resources/templates/login.html を表示
    }

    /**
     * ユーザー登録画面を表示する
     */
    @GetMapping("/register")
    public String showRegisterForm() {
        return "register"; // src/main/resources/templates/register.html を表示
    }

    /**
     * ユーザー登録処理を実行する
     */
    @PostMapping("/register")
    public String registerUser(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("email") String email,
            RedirectAttributes redirectAttributes) {
        
        try {
            // UserServiceを呼び出してユーザーを登録
            userService.registerUser(username, password, email);
            redirectAttributes.addFlashAttribute("successMessage", "ユーザー登録が完了しました！");
            return "redirect:/register"; // 登録成功後はもう一度登録画面へ(本来はログイン画面などに飛ばします)
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "登録に失敗しました。(ユーザー名が既に使われている可能性があります)");
            return "redirect:/register";
        }
    }
}