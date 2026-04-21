package com.sunbeam.daos;

import java.util.List;

import com.sunbeam.entities.User;

public interface UserDao {
	 List<User> findAll();
	    User findById(int id);
	    User findByEmail(String email);
	    int save(User u);
	    int update(User u);
	    int updatePassword(int userId, String newPassword);
	    int deleteById(int userId);
}
