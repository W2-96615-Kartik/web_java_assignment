package com.sunbeam.services;


import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sunbeam.daos.UserDao;
import com.sunbeam.dtos.UserDTO;
import com.sunbeam.entities.User;

@Service
public class UserServiceImpl {

	@Autowired
	private UserDao userDao;

	@Autowired
	private ModelMapper modelMapper;

	public List<UserDTO> findAllUsers() {
		return userDao.findAll().stream().map(entity -> modelMapper.map(entity, UserDTO.class))
				.collect(Collectors.toList());
	}

	public UserDTO findUserById(int id) {
		User entity = userDao.findById(id);
		return entity != null ? modelMapper.map(entity, UserDTO.class) : null;
	}

	public int addUser(UserDTO dto, String rawPassword) {
		User entity = modelMapper.map(dto, User.class);
		entity.setPasswd(rawPassword);
		return userDao.save(entity);
	}

	public int updateUser(UserDTO dto) {
		User entity = modelMapper.map(dto, User.class);
		return userDao.update(entity);
	}

	public int changePassword(int userId, String oldPassword, String newPassword) {
		User entity = userDao.findById(userId);
		if (entity == null)
			throw new RuntimeException("User not found: " + userId);
		if (!entity.getPasswd().equals(oldPassword))
			return -1;
		return userDao.updatePassword(userId, newPassword);
	}

	public int deleteUser(int id) {
		return userDao.deleteById(id);
	}
}
