package com.beasthr10.lldproject3.controller;

import com.beasthr10.lldproject3.service.UserServiceImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private UserServiceImpl userServiceImpl;

    public UserController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    //ALL the crud operation
    @GetMapping("/user/{id}")
    public String getUser(@PathVariable("id") Long id) {

        return null;
    }

    //


}
