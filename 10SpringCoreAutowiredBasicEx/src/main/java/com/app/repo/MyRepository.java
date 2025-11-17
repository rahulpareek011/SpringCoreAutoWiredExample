package com.app.repo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

//creating the object and providing the data
@Component
public class MyRepository {
	@Value("Sample")
	private String entity;

	@Override
	public String toString() {
		return "MyRepository [entity=" + entity + "]";
	}
}
//Step 2 → Spring finds @Component classes

//@Component
//public class MyRepository { ... }

//Spring creates:
//MyRepository bean → stored in container
//Bean name: "myRepository"
