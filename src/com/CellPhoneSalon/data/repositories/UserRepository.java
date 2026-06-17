package com.CellPhoneSalon.data.repositories;

import com.CellPhoneSalon.data.DataStore;
import com.CellPhoneSalon.data.interfaces.IUserRepository;
import com.CellPhoneSalon.model.User;
import java.util.*;

public class UserRepository implements IUserRepository {
    private DataStore dataStore = DataStore.getInstance();

    @Override
    public User findById(int id) {
        return dataStore.getUsers().get(id);
    }

    @Override
    public User findByEmail(String email) {
        return dataStore.getUsers().values().stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(dataStore.getUsers().values());
    }

    @Override
    public User save(User user) {
        if (user.getId() == 0) {
            user.setId(dataStore.getNextUserId());
        }
        dataStore.getUsers().put(user.getId(), user);
        return user;
    }

    @Override
    public boolean delete(int id) {
        return dataStore.getUsers().remove(id) != null;
    }

    @Override
    public boolean existsByEmail(String email) {
        return dataStore.getUsers().values().stream()
                .anyMatch(u -> u.getEmail().equals(email));
    }
}