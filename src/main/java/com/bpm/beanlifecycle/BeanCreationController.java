package com.bpm.beanlifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.*;

@RestController
public class BeanCreationController {

    private ApplicationContext context;

    public BeanCreationController(ApplicationContext context) {
        this.context = context;
    }


    @GetMapping("/register")
    public void registerLibraryManager() {
        LibraryManager manager = context.getBean(LibraryManager.class);
    }
}
