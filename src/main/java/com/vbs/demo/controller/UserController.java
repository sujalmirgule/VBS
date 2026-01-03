package com.vbs.demo.controller;

import com.vbs.demo.dto.DisplayDto;
import com.vbs.demo.dto.LoginDto;
import com.vbs.demo.dto.UpdateDto;
import com.vbs.demo.models.User;
import com.vbs.demo.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.web.SpringDataWebProperties;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class UserController {
    @Autowired
    UserRepo userRepo;
    @PostMapping("/register")
    public String register(@RequestBody User user)
    {
        userRepo.save(user);
        return "Signup Sucessfull";
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginDto u){
            User user = userRepo.findByusername(u.getUsername());

        if(user == null )
        {
            return "User notfound";
        }
        if(!u.getPassword().equals(user.getPassword()))
        {
            return "Password incorrect";
        }
        if(!u.getRole().equals(user.getRole()))
        {
            return "Role incorrect";
        }
        return String.valueOf(user.getId());
    }
    @GetMapping("/get-details/{id}")
    public DisplayDto display (@PathVariable int id)
    {
        User user = userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        DisplayDto displayDto= new DisplayDto();
        displayDto.setUsername(user.getUsername());
        displayDto.setBalance(user.getBalance());
        return displayDto;
    }

    @PostMapping("/update")
    public String update(@RequestBody UpdateDto obj)
    {

        User user = userRepo.findById(obj.getId())
                .orElseThrow(() -> new RuntimeException("Not Found"));
        if (obj.getKey().equalsIgnoreCase("name"))
        {
            if (user.getName().equalsIgnoreCase(obj.getValue())) return "Cannot be same";
            user.setName(obj.getValue());

        }
        else if (obj.getKey().equalsIgnoreCase("password"))
        {
            if (user.getPassword().equalsIgnoreCase(obj.getValue())) return "Cannot be same";
            user.setPassword(obj.getValue());

        }

        else if (obj.getKey().equalsIgnoreCase("email"))
        {
            if (user.getEmail().equalsIgnoreCase(obj.getValue())) return "Cannot be same";
            User user2 = userRepo.findByEmail(obj.getValue());
            if(user2 !=null)return "Email already exists";
            user.setEmail(obj.getValue());

        }
        else {
            return"Invalid Key";

        }
        userRepo.save(user);
        return "Update done Successfully";
    }

    @PostMapping("/add")
    public String add(@RequestBody User user)
    {
        userRepo.save(user);
        return "Successfully added";
    }

    @GetMapping("/users")
    public List<User> getAllUsers(@RequestParam String sortBy,@RequestParam String order)
    {
        Sort sort;
        if (order.equalsIgnoreCase("desc"))
        {
            sort = Sort.by(sortBy).descending();
        }
        else
        {
            sort = Sort.by(sortBy).ascending();
        }

        return userRepo.findByRole("customer",sort);

    }
    @GetMapping("/users/{keyword}")
    public List<User> getUsers(@PathVariable String keyword)
    {
        return userRepo.findByUsernameContainingIgnoreCaseAndRole(keyword,"customer");
    }

}






















