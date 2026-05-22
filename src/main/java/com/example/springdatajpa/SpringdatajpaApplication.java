package com.example.springdatajpa;

import com.example.springdatajpa.controller.MyController;
import com.example.springdatajpa.model.MyDTO;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringdatajpaApplication {
	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringdatajpaApplication.class, args);
		MyController controller = container.getBean(MyController.class);
		//Create
		/*MyDTO dto = new MyDTO();
		dto.setName("Amir");
		controller.save(dto);*/
		//Read
		/*MyDTO dto = controller.getDTO(1);
		if (dto!=null){
			System.out.println(dto.getId());
			System.out.println(dto.getName());
		} else {
			System.out.println("Object not found for the given id");
		}*/
		//update
		/*MyDTO dto = controller.update(1,"Reza");
		if (dto!=null){
			System.out.println("Object update by name: "+dto.getName());
		} else {
			System.out.println("Object not found, can't update");
		}*/
		//delete
		controller.delete(1);
		System.out.println("object deleted successfully");
	}
}
