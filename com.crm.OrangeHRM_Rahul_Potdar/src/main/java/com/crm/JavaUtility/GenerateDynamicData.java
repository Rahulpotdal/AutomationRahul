package com.crm.JavaUtility;

import java.time.LocalDateTime;
import java.util.Random;

public class GenerateDynamicData{
	
	public static String  namewithDateandTime(String name) {
	 String  date	= LocalDateTime.now().toString().replace(":", "-");
	   return name+date;
	}
	
	public static String dynamicName(String name) {
		Random i = new Random();
		int num = i.nextInt();
		return 
		
	}

}
