package com.app.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.app.config.MyAppConfig;
import com.app.serv.MyService;

public class Test {
	public static void main(String[] args) {
		ApplicationContext ac = new AnnotationConfigApplicationContext(MyAppConfig.class);
		Object o1 = ac.getBean("myService");
		System.out.println(o1);
		//output-> MyService [repo = MyRepository [entity= Sample]]
		//MyService is also connected with the MyRepository
		//If i don't write @AutoWired -> o/p -> null
	}
}

//Step 4 → Test.java asks for myService bean
//Object o1 = ac.getBean("myService");
//
//
//Spring returns the bean it created earlier.
//
//When you print:
//
//System.out.println(o1);
//
//
//it calls:
//
//MyService.toString()
//
//
//which contains:
//
//return "MyService [repo=" + repo + "]";
//
//
//Since repo was injected, you get:
//
//MyService [repo=MyRepository [entity=Sample]]
//
//🔥 If you remove @Autowired?
//
//Then Spring does not inject the repository.
//
//repo remains:
//
//null
//
//
//So output becomes:
//
//MyService [repo=null]
//
//
//✔ This proves that injection happens only because of @Autowired
