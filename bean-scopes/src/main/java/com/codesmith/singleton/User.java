package com.codesmith.singleton;

import jakarta.annotation.PostConstruct;
import org.springframework.aop.scope.ScopedProxyFactoryBean;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * Author: subramanyamadimulam
 * Date: 13/11/25
 */

//@Component
//@Scope(value = ConfigurableBeanFactory.SCOPE_SINGLETON)
public class User {

    public User() {
        System.out.println("User created");
    }

    @PostConstruct
    void init() {
        System.out.println("User initialized");
    }
}
