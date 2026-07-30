package leave_management.leave_management.service;

import leave_management.leave_management.entity.User;
import leave_management.leave_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    public User register(User user) {
        return repository.save(user);
    }

    public String login(String username, String password) {

        User user = repository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            return "Login Successful";
        }

        return "Invalid Username or Password";
    }
}