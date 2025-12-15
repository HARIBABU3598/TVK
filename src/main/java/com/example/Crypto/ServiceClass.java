package com.example.Crypto;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceClass {
	
	@Autowired
	private RepositoryLayer repo;

	public ModelClass post(ModelClass data) {
        return repo.save(data);
    }
	
	public List<ModelClass> get() {
		
		return repo.findAll();
	}

	public ModelClass put(Long id,ModelClass data) {
		if (!repo.existsById(id)) {
            throw new RuntimeException("Data not found with id: " + id);
        }
        data.setId(id);
        return repo.save(data);
		
	}

	public void delete(Long id) {
		repo.deleteById(id);
		
	}

}
