package com.codesmith.prototype;

import com.codesmith.singleton.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author: subramanyamadimulam
 * Date: 13/11/25
 */

//@RestController
//@RequestMapping("/api/prototype/")
public class PrototypeController {

//    @Autowired
    UserPrototype userPrototype;

//    @Autowired
    UserPrototype userPrototypeClone;

    public PrototypeController(UserPrototype userPrototype, UserPrototype userPrototypeClone) {
        System.out.println("PrototypeController created");
        this.userPrototype = userPrototype;
        this.userPrototypeClone = userPrototypeClone;
    }

    @PostConstruct
    void initialize() {
        System.out.println("PrototypeController initialized");
        System.out.println("UserPrototype: " + userPrototype.hashCode());
        System.out.println("UserPrototypeClone: " + userPrototypeClone.hashCode());
    }
}
