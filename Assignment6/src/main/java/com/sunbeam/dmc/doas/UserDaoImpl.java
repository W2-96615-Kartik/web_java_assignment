package com.sunbeam.dmc.doas;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.sunbeam.dmc.entities.User;

@Repository
public class UserDaoImpl implements UserDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	@Autowired
	private UserRowMapper userRowMapper;

	@Override
	public List<User> findAll() {
		String sql = "SELECT * FROM users";
		List<User> list = jdbcTemplate.query(sql, userRowMapper);
		return list;
	}

	@Override
	public User findById(int id) {
		String sql = "SELECT * FROM users WHERE id=?";
		List<User> u = jdbcTemplate.query(sql, userRowMapper, id);
		return u.size() == 0 ? null : u.get(0);
	}

	@Override
	public int save(User u) {
		String sql = "INSERT INTO users(id,name,passwd,email,birth,addr,role) VALUES(?,?,?,?,?,?,?)";
		int cnt = jdbcTemplate.update(sql, u.getId(), u.getName(), u.getPasswd(), u.getEmail(), u.getBirth(),
				u.getAddr(), u.getRole());
		return 0;
	}

	@Override
	public int update(User u) {
		String sql = "UPDATE users SET name=?,passwd=?,email=?,birth=?,addr=?,role=? WHERE id=?";
		int cnt = jdbcTemplate.update(sql, u.getName(), u.getPasswd(), u.getEmail(), u.getBirth(), u.getAddr(),
				u.getRole(), u.getId());
		return cnt;
	}

	@Override
	public int updateAddr(int userId, String newAddr) {
		String sql = "UPDATE users SET addr=? WHERE id=?";
		int cnt = jdbcTemplate.update(sql, newAddr, userId);
		return cnt;
	}

	@Override
	public int deleteById(int userId) {
		String sql = "DELETE FROM users WHERE id=?";
		int cnt = jdbcTemplate.update(sql, userId);
		return cnt;
	}

}
