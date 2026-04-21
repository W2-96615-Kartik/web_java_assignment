package com.sunbeam.dmc.doas;

import java.util.List;

import com.sunbeam.dmc.entities.User;

public interface UserDao {

	List<User> findAll();
    int save(User u);
    User findById(int id);
    int update(User u);
    int updateAddr(int userId, String newAddr);
    int deleteById(int userId);
}