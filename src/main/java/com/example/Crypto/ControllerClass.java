package com.example.Crypto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ControllerClass {
	
	@Autowired
	private ServiceClass service;
	
	@PostMapping("/post")
	public ModelClass post(@RequestBody ModelClass data) {
		
		return service.post(data);
	}
	
	@GetMapping("/get")
	public List<ModelClass> get(){
		
		return service.get();
	}
	
	@PutMapping("/{id}")
	public ModelClass put(@PathVariable Long id,@RequestBody ModelClass data) {
		return service.put(id, data);
	}
	
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.delete(id);
		return "Deleted successfully";
	}
}
