package com.ducweb.repository;

import java.util.List;

import com.ducweb.repository.entity.BuildingEntity;

public interface BuildingRepository {
	List<BuildingEntity> fillAll(String name,Long district);
	void DeleteByID(Long id);
}
