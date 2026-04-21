package com.sunbeam.daos;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.sunbeam.entities.User;

@Repository
public class UserDaoImpl implements UserDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private UserRowMapper userRowMapper;

	@Override
	public List<User> findAll() {
		String sql = "SELECT * FROM users";
		return jdbcTemplate.query(sql, userRowMapper);
	}

	@Override
	public User findById(int id) {
		String sql = "SELECT * FROM users WHERE id = ?";
		List<User> list = jdbcTemplate.query(sql, userRowMapper, id);
		return list.isEmpty() ? null : list.get(0);
	}

	@Override
	public User findByEmail(String email) {
		String sql = "SELECT * FROM users WHERE email = ?";
		List<User> list = jdbcTemplate.query(sql, userRowMapper, email);
		return list.isEmpty() ? null : list.get(0);
	}

	@Override
	public int save(User u) {
		String sql = "INSERT INTO users ( name, email, password,birth, addr, role) VALUES (?, ?, ?, ?, ?,?)";
		return jdbcTemplate.update(sql, u.getName(), u.getEmail(), u.getPasswd(), u.getBirth(), u.getAddr(),
				u.getRole());
	}

	@Override
	public int update(User u) {
		String sql = "UPDATE users SET name = ?, email = ?, role = ? WHERE id = ?";
		return jdbcTemplate.update(sql, u.getName(), u.getEmail(), u.getRole(), u.getId());
	}

	@Override
	public int updatePassword(int userId, String newPassword) {
		String sql = "UPDATE users SET password = ? WHERE id = ?";
		return jdbcTemplate.update(sql, newPassword, userId);
	}

	@Override
	public int deleteById(int userId) {
		String sql = "DELETE FROM users WHERE id = ?";
		return jdbcTemplate.update(sql, userId);
	}
}
