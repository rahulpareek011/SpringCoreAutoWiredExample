package com.app.config;

import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "com.app")
public class MyAppConfig {
		
}

//Step 1 → Spring scans your base package
//Because of:
//@ComponentScan(basePackages = "com.app")