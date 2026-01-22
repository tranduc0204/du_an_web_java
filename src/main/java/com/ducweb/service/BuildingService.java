package com.ducweb.service;

import java.util.List;

import com.ducweb.model.BuildingDTO;

public interface BuildingService {
	List<BuildingDTO> fillAll(String name,Long district);
}
