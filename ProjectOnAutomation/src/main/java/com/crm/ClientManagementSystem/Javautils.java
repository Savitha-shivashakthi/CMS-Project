package com.crm.ClientManagementSystem;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Javautils {
	
	public String getDataAndTime(String pattern) {
		Calendar c = Calendar.getInstance();
		Date d = c.getTime();
		
		SimpleDateFormat s=new SimpleDateFormat(pattern);
		String DT = s.format(d);
		return DT;
		
		
		//or
			
		
//	String s = new SimpleDateFormat(pattern).format(new Date());
//	return s;
	
}
}
