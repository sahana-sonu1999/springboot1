package com.example.demo.controller;

import com.example.demo.JWT.JwtUtil;
import com.example.demo.Repository.CustRepository;
import com.example.demo.Entity.User;
import com.example.demo.Pojo.Userpojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;
/** Start Sahana**/
@RestController
@RequestMapping("/customer")
public class ControllerUser {

    @Autowired
    CustRepository cust;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/create")
    public User Save(@RequestBody User use){
//        Map<String,String> SavedData = new HashMap<>();
//        SavedData.put("Username",Saved.getUsername());
//        SavedData.put("UserMsisdn",Saved.getMsisdn());
//        SavedData.put("UserLocation",Saved.getLocation());
        return cust.save(use);
    }

    @GetMapping
    public Map<String, List<User>> get(){
//       List<User> custo= cust.findAll();
//       return custo.stream().map(User::toString).distinct().toList();
//        return  cust.findAll().stream().distinct().collect(Collectors.toList());
        List<User> custo=cust.findAll();
        Map<String, List<User>> response = new HashMap<>();
        response.put("userList", custo);
        return response;
    }

    @DeleteMapping("/{id}")
    public String closer(@PathVariable long id){
        Optional<User> data=cust.findById(id);
        if(data.isEmpty()){
            return "User not found";
        }else {
            cust.deleteById(id);
            return "User deleted";
        }
    }

    @PutMapping("/{id}")
    public User update(@PathVariable long id, @RequestBody Userpojo use){
        Optional<User> data=cust.findById(id);
        if(data.isPresent()){
            User user=data.get();
           user.setMsisdn(use.getMsisdn() !=null ? use.getMsisdn() : user.getMsisdn());
            user.setUsername(use.getUsername() != null ? use.getUsername() : user.getUsername());
            user.setLocation(use.getLocation() !=null ? use.getLocation() : user.getLocation());
           return cust.save(user);
        }
        return null;
    }

    @DeleteMapping("/deleteall")
    public String trunc(){
        cust.deleteAll();
        return "All Data Deleted";
    }
    @GetMapping("/{id}")
    public Optional<User> getbyid(@PathVariable long id){
        return cust.findById(id);
    }

    @PatchMapping("/{id}")
    public User patching(@PathVariable long id, @RequestBody Map<String, Object> data){
        Optional<User> d1= cust.findById(id);
        User use=d1.get();
        if(d1.isPresent()){
//            User use=d1.get();
//            if(data.containsKey("username")) {
//                use.setUsername((String) data.get("username"));
//            }
//            if(data.containsKey("msisdn")) {
//                use.setMsisdn((String) data.get("msisdn"));
//            }
//            if(data.containsKey("location")){
//               use.setLocation((String) data.get("location"));
//            }
            data.forEach((key , value)->{
                switch (key) {
                    case "username" -> use.setUsername((String) value);
                    case "msisdn" -> use.setMsisdn((String) value);
                    case "location" -> use.setLocation((String) value);
                }
            });

            System.out.println("Updated user: " + use.getUsername() + ", " + use.getMsisdn() + ", " + use.getLocation());

            return cust.save(use);
        }
            return null;
    }
}
/** End Sahana**/