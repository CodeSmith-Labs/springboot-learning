package com.codesmith.request;

import com.codesmith.singleton.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.annotation.RequestScope;

/**
 * Author: subramanyamadimulam
 * Date: 13/11/25
 */

@RestController
@RequestMapping("/api/request/")
@RequestScope
public class RequestTypeController {

//    @Autowired
    UserRequest userRequest;

    @Autowired
    public RequestTypeController(UserRequest userRequest) {
        System.out.println("RequestTypeController constructor");
        this.userRequest = userRequest;
    }

    @PostConstruct
    void initialize() {
        System.out.println("RequestTypeController initialize");
        System.out.println("userRequest: " + userRequest.hashCode());
    }

    @GetMapping("fetch")
    public ResponseEntity<?> fetch() {
        System.out.println("fetch");
        System.out.println("userRequest: " + userRequest.hashCode());
        return ResponseEntity.ok().build();
    }
}
