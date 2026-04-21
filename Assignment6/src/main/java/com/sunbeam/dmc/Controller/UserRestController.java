package com.sunbeam.dmc.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sunbeam.dmc.doas.UserDao;
import com.sunbeam.dmc.entities.User;

@RestController
public class UserRestController {

	@Autowired
	private UserDao userDao;

	@GetMapping("/users")
	public List<User> getAllBooks() {
		List<User> list = userDao.findAll();
		return list;
	}

	@GetMapping("/users/{id}")
	public User getUserById(@PathVariable("id") int userId) {
		User u = userDao.findById(userId);
		return u;
	}

	@PostMapping("/users")
	public int addUser(@RequestBody User u) {

		try {
			int cnt = userDao.save(u);
			return cnt;
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@PutMapping("/users/{id}")
	public int updateUs(@PathVariable("id") int userId, @RequestBody User u) {

		try {
			u.setId(userId);
			int cnt = userDao.update(u);
			return cnt;
		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@PatchMapping("/users/{id}")
	public int updateUserAddr(@PathVariable("id") int userId, @RequestBody User u) {

		try {
			int cnt = userDao.updateAddr(userId, u.getAddr());
			return cnt;

		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}

	@DeleteMapping("/users/{id}")
	public int deleteBookById(@PathVariable("id") int userId) {
		int cnt = userDao.deleteById(userId);
		return cnt;
	}
}
