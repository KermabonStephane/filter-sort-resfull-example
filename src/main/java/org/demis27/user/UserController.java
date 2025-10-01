package org.demis27.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @GetMapping
    public List<User> getAll(@RequestParam(name = "filter", required = false) String filter, @RequestParam(name = "sort", required = false) String sort) {
        return List.of();
    }
}
