package com.CellPhoneSalon.service;

import com.CellPhoneSalon.data.repositories.UserRepository;
import com.CellPhoneSalon.model.User;

public class AuthService {
    private UserRepository userRepository = new UserRepository();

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
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new Exception("Пользователь не найден");
        }
        if (!user.getPassword().equals(password)) {
            throw new Exception("Неверный пароль");
        }
        return user;
    }
}