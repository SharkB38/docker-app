package org.example.docker_test.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String version;

    @GetMapping("/hello")
    public String hello() {
        return "Hello from " + appName + " v" + version + "!";
    }
}
