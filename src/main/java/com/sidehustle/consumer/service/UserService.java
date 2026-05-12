package com.sidehustle.consumer.service;

import com.sidehustle.consumer.dto.User;


import java.util.List;

public interface UserService {
    public List<User> getUsers();
    public User addUser(User user);
}
