package com.codesmith.request;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

/**
 * Author: subramanyamadimulam
 * Date: 13/11/25
 */
@RequestScope
@Component

public class UserRequest {

    public UserRequest() {
        System.out.println("UserRequest constructor");
    }

    @PostConstruct
    void initialize() {
        System.out.println("UserRequest initialize");
    }
}
