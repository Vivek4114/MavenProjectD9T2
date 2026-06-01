package com.nit.sbean;

import java.time.LocalTime;

public class DoctorScheduleService {

	String doctorName;

	public String checkAvailability(String doctorName) {

		if (doctorName.equals("available")) {
			 System.out.println("Doctor Sloot is Book");
		} else {
			return false;
		}

	}

	public String bookSlot(String Time) {
		
		if(checkAvailability( ))
		return " " + Time + " is Book Successfully";
	}

}
