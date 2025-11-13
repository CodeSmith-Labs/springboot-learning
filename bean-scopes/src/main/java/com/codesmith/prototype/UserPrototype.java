package com.codesmith.prototype;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Author: subramanyamadimulam
 * Date: 13/11/25
 */

//@Component
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class UserPrototype {

    public UserPrototype() {
        System.out.println("UserPrototype created");
    }

    @PostConstruct
    void initialize() {
        System.out.println("UserPrototype initialized");
    }
}
