package com.ducweb.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ducweb.model.BuildingDTO;
import com.ducweb.repository.BuildingRepository;
import com.ducweb.repository.entity.BuildingEntity;
import com.ducweb.service.BuildingService;
@Service
public class BuildingServiceImplt implements BuildingService{
	@Autowired
	private BuildingRepository buildingRepository;
	@Override
	public List<BuildingDTO> fillAll(String name,Long district) {
		List<BuildingEntity> buildingEntities = buildingRepository.fillAll(name,district);
		List<BuildingDTO> result =new ArrayList<>();
		for(BuildingEntity x:buildingEntities) {
			BuildingDTO building =new BuildingDTO();
			building.setName(x.getName());
			building.setAddress(x.getStreet()+","+x.getWard());
			building.setNumberOfBasement(x.getNumberOfBasement());
			result.add(building);
		}
		return result;
	}

}
