package com.example.demo.Controller;

import com.example.demo.Service.UserService;
import com.example.demo.model.dto.UserDTO;
import com.example.demo.model.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    @Autowired
    public UserController(UserService userService){
        this.userService = userService;

    }
    @PostMapping
    public ResponseEntity<UserDTO> create(@RequestBody UserDTO dto){
        return ResponseEntity.ok(userService.create(dto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getById(@PathVariable long id){
        return ResponseEntity.ok(userService.getById(id));
    }
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAll(){
        return ResponseEntity.ok(userService.getAll());
    }
}
