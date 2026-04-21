package com.sunbeam.daos;


import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.sunbeam.entities.User;

@Component
public class UserRowMapper implements RowMapper<User> {
	@Override
	public User mapRow(ResultSet rs, int rowNum) throws SQLException {
		return new User(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("passwd"),
				rs.getString("addr"),rs.getDate("birth"),rs.getString("role"));
	}
}