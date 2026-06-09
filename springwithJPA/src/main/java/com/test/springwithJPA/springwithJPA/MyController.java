package com.test.springwithJPA.springwithJPA;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

@Controller
public class MyController {
	
@Autowired
ProductService service;

public String show(Model model) {
	
	List<Product> list=service.displayProduct();
	System.out.println(list);
	return "Displayed"
}

}
