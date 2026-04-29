package com.app.ecom;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private List<User> users = new ArrayList<>();

    public List<User> fetchUsers(){
        return users;
    }

    public Optional<User> fetchUserById(Long id){
//        for(User user : users){
//            if(user.getId().equals(id)){
//                return user;
//            }
//        }
//        return null;
        return users.stream()
                .filter(user-> user.getId().equals(id))
                .findFirst();
    }

    public User addUser(User user){
        users.add(user);
        return user;
    }
}
