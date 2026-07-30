package leave_management.leave_management.controller;

import leave_management.leave_management.entity.User;
import leave_management.leave_management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> loginData) {

        return service.login(
                loginData.get("username"),
                loginData.get("password")
        );
    }
}