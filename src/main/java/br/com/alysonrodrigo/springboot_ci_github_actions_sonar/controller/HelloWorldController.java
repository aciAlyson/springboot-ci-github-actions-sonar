package br.com.alysonrodrigo.springboot_ci_github_actions_sonar.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alysonrodrigo.springboot_ci_github_actions_sonar.service.HelloWorldService;

@RestController
@RequestMapping("/hello")
public class HelloWorldController {

    private final HelloWorldService helloWorldService;

    public HelloWorldController(HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }
    
    @GetMapping
    public ResponseEntity<String> helloWorld() {
        return ResponseEntity.ok(this.helloWorldService.getHelloMessage());
    }
}
