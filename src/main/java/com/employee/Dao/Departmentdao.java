package com.employee.Dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.employee.Dao.EmployeeDao.Employeerowmapper;
import com.employee.entity.Department;

@Repository
public class Departmentdao implements RowMapper<Department> {

	@Autowired
	JdbcTemplate jdbc;

	@Override
	public Department mapRow(ResultSet rs, int rowNum) throws SQLException {

		Department d = new Department();

		d.setId(rs.getLong("id"));
		d.setSection(rs.getString("section"));
		d.setDepid(rs.getString("depid"));
		d.setName(rs.getString("name"));

		return d;
	}

	public void adddepartment(Department dept) {
		String query = "INSERT INTO department(section,depid,name) " + "VALUES (?,?,?)";
		jdbc.update(query, dept.getSection(), dept.getDepid(), dept.getName());

	}

	public List<Department> viewalldep() {

		String query = "select * from department";
		return jdbc.query(query, new Departmentdao());

	}

	public void deletedep(long id) {

		String query = "delete from department where id = ?";
		jdbc.update(query, id);

	}

	public void updatedep(Department dp) {

		String query = "update  department set section=?,depid=?, name = ? where id = ?";
		jdbc.update(query, dp.getSection(), dp.getDepid(), dp.getName(),dp.getId());

	}

	public Department getbyid(long id) {

		String query = "select * from department where id = ?";

		return jdbc.queryForObject(query, new Departmentdao(), id);

	}

}
