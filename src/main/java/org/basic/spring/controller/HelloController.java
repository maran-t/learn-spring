package org.basic.spring.controller;

import lombok.RequiredArgsConstructor;
import org.basic.spring.entity.Hello;
import org.basic.spring.repository.HelloRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hello")
@RequiredArgsConstructor
public class HelloController {

    private final HelloRepository repository;

    @PostMapping
    public Hello create(@RequestBody Hello greeting) {
        return repository.save(greeting);
    }

    @GetMapping
    public List<Hello> findAll() {
        return repository.findAll();
    }
}
