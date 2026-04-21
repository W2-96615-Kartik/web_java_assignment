package com.sunbeam.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
//import com.sunbeam.controllers.Resp;
import com.sunbeam.dtos.ChangePasswordDTO;
import com.sunbeam.dtos.UserDTO;
import com.sunbeam.services.UserServiceImpl;

import jakarta.validation.Valid;

@CrossOrigin
@RestController
@RequestMapping("/users")
public class UserRestController {
 
    @Autowired
    private UserServiceImpl userService;
 
 
    @GetMapping
    public Resp<?> getAllUsers() {
        List<UserDTO> list = userService.findAllUsers();
        return Resp.success(list);
    }
 
 
    @GetMapping("/{id}")
    public Resp<?> getUserById(@PathVariable int id) {
        UserDTO dto = userService.findUserById(id);
        if (dto != null)
            return Resp.success(dto);
        return Resp.error("User not found with id: " + id);
    }
 
   
    @PostMapping
    public Resp<?> addUser(@RequestBody @Valid UserDTO dto,
                           BindingResult res,
                           @RequestParam(defaultValue = "changeme") String password) {
        if (res.hasErrors())
            return Resp.error("Invalid input: " + res.toString());
        int cnt = userService.addUser(dto, password);
        return Resp.success("User added. Rows affected: " + cnt);
    }
 
 
    @PutMapping("/{id}")
    public Resp<?> updateUser(@PathVariable int id,
                              @RequestBody @Valid UserDTO dto,
                              BindingResult res) {
        if (res.hasErrors())
            return Resp.error("Invalid input: " + res.toString());
        dto.setId(id);                    // ensure path id is used
        int cnt = userService.updateUser(dto);
        if (cnt == 0)
            return Resp.error("User not found with id: " + id);
        return Resp.success("User updated. Rows affected: " + cnt);
    }
 
 
    @PatchMapping("/{id}/password")
    public Resp<?> changePassword(@PathVariable int id,
                                  @RequestBody @Valid ChangePasswordDTO cpDto,
                                  BindingResult res) {
        if (res.hasErrors())
            return Resp.error("Invalid input: " + res.toString());
 
        int result = userService.changePassword(id, cpDto.getOldPassword(), cpDto.getNewPassword());
        if (result == -1)
            return Resp.error("Old password is incorrect.");
        return Resp.success("Password changed successfully.");
    }
 
 
    @DeleteMapping("/{id}")
    public Resp<?> deleteUser(@PathVariable int id) {
        int cnt = userService.deleteUser(id);
        if (cnt == 0)
            return Resp.error("User not found with id: " + id);
        return Resp.success("User deleted. Rows affected: " + cnt);
    }
}
 