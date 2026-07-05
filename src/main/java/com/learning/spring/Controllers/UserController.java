package com.learning.spring.Controllers;

import com.fasterxml.jackson.annotation.JsonSerializeAs;
import com.learning.spring.Constants.APIEndpoints;
import java.util.List;
import org.springframework.http.HttpStatus;
import com.learning.spring.Models.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping(APIEndpoints.USERS)
public class UserController {
    private  List<User> users = List.of();

    @GetMapping
    public ResponseEntity<String> getUsers() {
        if (users == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Bad request: Internal error");
        }
        if (users.size() == 0)
        {
            return ResponseEntity.ok("No users found");
        }
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(users);
        return ResponseEntity.ok(json);
    }

}
