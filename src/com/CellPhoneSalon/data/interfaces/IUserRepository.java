package com.CellPhoneSalon.data.interfaces;

import com.CellPhoneSalon.model.User;
import java.util.List;

public interface IUserRepository {
    User findById(int id);
    User findByEmail(String email);
    List<User> findAll();
    User save(User user);
    boolean delete(int id);
    boolean existsByEmail(String email);
}