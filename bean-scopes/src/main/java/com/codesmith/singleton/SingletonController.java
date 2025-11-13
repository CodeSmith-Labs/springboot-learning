package com.codesmith.singleton;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

/**
 * Author: subramanyamadimulam
 * Date: 13/11/25
 */

//@RestController
//@RequestMapping("/api/singleton/fetch")
public class SingletonController {

//    @Autowired
    User user;

//    @Autowired
    SingletonController(User user) {
        this.user = user;
        System.out.println("SingletonController created");
    }

    @PostConstruct
    void init() {
        System.out.println("User initialized : " + Objects.nonNull(user));
    }
}
