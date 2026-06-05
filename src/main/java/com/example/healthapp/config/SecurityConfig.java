package com.example.healthapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // CSRFはデフォルトで有効にしますが、開発しやすくしたい場合は無効化のままでも構いません
        // 今回はフォームログインを使用するので基本通り有効にします
        http
            .authorizeHttpRequests(authz -> authz
                // ログイン画面とユーザー登録画面は誰でもアクセスできるようにする
                .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()
                // それ以外のページはログイン(認証)が必要
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")             // 独自のログイン画面のURL
                .loginProcessingUrl("/login")    // ログイン処理を行うURL(HTMLのformと合わせる)
                .defaultSuccessUrl("/", true)    // ログイン成功時に飛ばすURL
                .failureUrl("/login?error")      // ログイン失敗時に飛ばすURL
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout") // ログアウト成功時に飛ばすURL
                .permitAll()
            );
        
        return http.build();
    }
}