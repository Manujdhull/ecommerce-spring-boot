package com.app.ecom;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    @Autowired
    private UserService userService;

//    public userController(UserService userService){
//        this.userService = userService;
//    } rather than this use the @Autowired on (private UserService userService;)

    // User refer automatically from the another class
    @GetMapping("api/users")
    public ResponseEntity<List<User>> getAllUsers(){
        return new ResponseEntity<>(userService.fetchUsers(), HttpStatus.OK);
    }

    @GetMapping("api/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id){
//        User user = userService.fetchUserById(id);
//        if(user == null){
//            return ResponseEntity.notFound().build();
//        }
//        return new ResponseEntity<>(userService.fetchUserById(id), HttpStatus.OK);

//        return userService.fetchUserById(id)
//                .map(user-> new  ResponseEntity<>(user, HttpStatus.OK))
//                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
        // OR________
            return userService.fetchUserById(id)
                    .map(ResponseEntity:: ok)
                    .orElseGet(()-> ResponseEntity.notFound().build());
    }

    @PostMapping("api/users")
    public ResponseEntity<User> createUser(@RequestBody User user){
        List<User> allusers = new ArrayList<>();
        allusers = userService.fetchUsers();
        user.setId(allusers.size() + 1L);
//        return ResponseEntity.ok(userService.addUser(user));
        return new ResponseEntity<>(userService.addUser(user), HttpStatus.CREATED);
    }

    // new task to update and delete the userID
}
