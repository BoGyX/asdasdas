package ru.kors.spring_security_example.controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.kors.spring_security_example.models.Application;
import ru.kors.spring_security_example.models.MyUser;
import ru.kors.spring_security_example.services.AppService;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("api/v1/apps")
@AllArgsConstructor
public class AppController {
    @Autowired
    private AppService service;

    @GetMapping("/welcome")
    public String welcome() {
        return "Первая страница";
    }

    @GetMapping("/all-app")
    @PreAuthorize("hasAnyAuthority('ROLE_USER', 'ROLE_MANAGER')")
    public List<Application> allApplications() {

        return service.allApplication();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN')")
    public Application applicationById(@PathVariable int id) {

            return service.applicationById(id);
    }

    @PostMapping("/new-user")
    public String addUser(@Valid @RequestBody MyUser user) {
        service.addUser(user);
        return "User saved";
    }

}
