package com.sidehustle.consumer.service.impl;

import com.sidehustle.consumer.dto.User;
import com.sidehustle.consumer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    RestTemplate customRestTemplate;

    public static final String BASE_URL = "http://localhost:8081/api/users";

    @Override
    public List getUsers() {
        return restTemplate.getForObject(BASE_URL, List.class);
    }

    @Override
    public User addUser(User user) {
      return  customRestTemplate.postForObject(BASE_URL, user, User.class);
    }
}
