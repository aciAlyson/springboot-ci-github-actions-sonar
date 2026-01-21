package br.com.alysonrodrigo.springboot_ci_github_actions_sonar.service;

import org.springframework.stereotype.Service;

@Service
public class HelloWorldService {

    public String getHelloMessage() {
        return "Hello, World!";
    }
}
