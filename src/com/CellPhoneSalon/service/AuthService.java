package com.CellPhoneSalon.service;

import com.CellPhoneSalon.model.User;
import com.CellPhoneSalon.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User register(String fullName, String phone, String email, String password) throws Exception {
        if (userRepository.existsByEmail(email)) {
            throw new Exception("Пользователь с таким email уже существует");
        }
        User user = new User();
        user.setFullName(fullName);
        user.setPhone(phone);
        user.setEmail(email);
        user.setPassword(password);
        return userRepository.save(user);
    }

    public User login(String email, String password) throws Exception {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new Exception("Пользователь не найден"));
        if (!user.getPassword().equals(password)) {
            throw new Exception("Неверный пароль");
        }
        return user;
    }
}