package com.ducweb.repository.impl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ducweb.repository.BuildingRepository;
import com.ducweb.repository.entity.BuildingEntity;

@Repository
public class BuildingRepositoryImpl implements BuildingRepository{
	static final String url="jdbc:mysql://localhost:3306/estatebasic";
	static final String user="root";
	static final String pass="duc3bc2002";
	@Override
	public List<BuildingEntity> fillAll(String name,Long district) {
		StringBuilder sql= new StringBuilder("SELECT * FROM estatebasic.building as b where 1=1 ");
		if(name !=null && !name.equals("")) {
			sql.append(" AND b.name like '%"+name+"%' ");
		}
		if(district !=null) {
			sql.append(" AND b.districtID = "+district+" ");
		}
		List<BuildingEntity> result=new ArrayList<>();
		try (Connection conn = DriverManager.getConnection(url, user, pass);
				Statement stmt=conn.createStatement();
				ResultSet rs =stmt.executeQuery(sql.toString());) {
		System.out.println("THANH CONG");
		while(rs.next()) {
			BuildingEntity nha =new BuildingEntity();
			nha.setName(rs.getString("name"));
			nha.setNumberOfBasement(rs.getInt("numberofbasement"));
			nha.setStreet(rs.getString("street"));
			nha.setWard(rs.getString("ward"));
			result.add(nha);
		}
		return result;
		}
		catch(SQLException e) {
			System.out.print(e);
		}
		return null;
	}
	@Override
	public void DeleteByID(Long id) {
		// TODO Auto-generated method stub
		
	}
	
}
