package com.app.serv;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.app.repo.MyRepository;

@Component
public class MyService {
	//go and search for MyRepository object, take this object
	//& Inject here (MyService class)
	//If i read MyService object and print it, so it should also print MyRepository Object
	//Two object should be printed
	//we use second case where no object will be found in this case
	//we're not using @Component annotation and
	//if we moved this class in another packages both are applicable 
	
	
	//if u want to link two object using the annotation, spring provide one annotation 
	//that is @AutoWired 
	
	@Autowired
	private MyRepository repo; //Has-a

	@Override
	public String toString() {
		return "MyService [repo=" + repo + "]";
	}
}

//Step 3 → Spring sees @Autowired inside MyService
//@Autowired
//private MyRepository repo;

//So Spring checks its bean list:
//✔ It finds a bean of type MyRepository
//✔ So it injects it into MyService
//
//This is done with reflection, like:
//
//repoField.set(myServiceObject, myRepositoryObject);
