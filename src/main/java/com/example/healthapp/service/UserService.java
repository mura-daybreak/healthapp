package com.example.healthapp.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.example.healthapp.repository.UserRepository;
import com.example.healthapp.entity.User;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * 新しいユーザーを登録する処理
     */
    public User registerUser(String username, String password, String email) {
        User user = new User();
        user.setUsername(username);
        // パスワードをBCryptで暗号化してセット
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        
        // データベースに保存
        return userRepository.save(user);
    }

    /**
     * ユーザー名からユーザーを探す処理
     */
    public Optional<User> findByUsername(String username) {
        // Repositoryで自動作成されるメソッドを呼び出すだけ
        return userRepository.findByUsername(username);
    }
}