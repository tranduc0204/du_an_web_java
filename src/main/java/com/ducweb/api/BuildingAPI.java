package com.ducweb.api;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ducweb.model.BuildingDTO;
import com.ducweb.service.BuildingService;

@RestController
public class BuildingAPI {
	@Autowired
	private BuildingService buildingService;
	@PostMapping("/api/building")
	public List<BuildingDTO> getBuilding(@RequestParam(name="name", required =false) String name,
										@RequestParam(name="districtid", required = false) Long district) {
		List<BuildingDTO> result = buildingService.fillAll(name,district);
		return result;
		
	}
	
}

