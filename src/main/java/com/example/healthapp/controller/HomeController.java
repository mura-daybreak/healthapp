package com.example.healthapp.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /**
     * ホーム画面（マイページ）を表示する
     */
    @GetMapping("/")
    public String home(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        // @AuthenticationPrincipal を使うと、ログイン中のユーザー情報を簡単に取得できます
        if (userDetails != null) {
            model.addAttribute("username", userDetails.getUsername());
        }
        return "home"; // src/main/resources/templates/home.html を表示
    }
}
