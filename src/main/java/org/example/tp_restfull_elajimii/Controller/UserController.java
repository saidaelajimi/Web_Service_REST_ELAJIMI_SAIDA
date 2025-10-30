package org.example.tp_restfull_elajimii.Controller;

import org.example.tp_restfull_elajimii.Model.User;
import org.example.tp_restfull_elajimii.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



import java.util.List;

@RestController
public class UserController
{
    private UserService userService;
    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/user/{p}")
    public User getUser(@PathVariable("p") Integer id){
        User user=userService.getUser(id);
        if(user!=null){
            return user;
        }
        return null;
    }
    @GetMapping("/users")
    public List<User> getUsers(){
        return userService.getUsers();
    }


    @PostMapping("/add")
    public String addUtilisateur(@RequestBody User user){
        return userService.addUser(user);
    }

    @PutMapping("/update/{p}")
    public String UpdateUser(@PathVariable("p") int id,@RequestBody User user){
        return userService.updateUser(id,user);
    }

}