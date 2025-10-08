package com.report.runner;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.report.entity.CitizenPlan;
import com.report.repo.CitizenPlanRepo;

@Component
public class DataLoader implements ApplicationRunner  {

	@Autowired
	private CitizenPlanRepo repo;
	
	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		repo.deleteAll();
		// Cash Plan data
		CitizenPlan c1 = new CitizenPlan();
		c1.setCitizenName("Jhon");
		c1.setGender("Male");
		c1.setPlanName("Cash");
		c1.setPlanStatus("Approved");
		c1.setPlanStartDate(LocalDate.now());
		c1.setPlanendDate(LocalDate.now().plusMonths(6));
		c1.setBenifitAmt(5000.00);
		
		//cash Plan Data(Denied)
		
		CitizenPlan c2 = new CitizenPlan();
		c2.setCitizenName("Smith");
		c2.setGender("Male");
		c2.setPlanName("Cash");
		c2.setPlanStatus("Denied");
		c2.setPlanStartDate(LocalDate.now());
		c2.setPlanendDate(LocalDate.now().plusMonths(6));
		c2.setDenialReason("Rental Income");
		
		
		//cash Plan Data(Terminated)
		
				CitizenPlan c3 = new CitizenPlan();
				c3.setCitizenName("Cathy");
				c3.setGender("Fe-male");
				c3.setPlanName("Cash");
				c3.setPlanStatus("Terminated");
				c3.setPlanStartDate(LocalDate.now().minusMonths(4));
				c3.setPlanendDate(LocalDate.now().plusMonths(6));
				c3.setBenifitAmt(5000.00);
				c3.setTerminatedDate(LocalDate.now());
				c3.setTerminationRsn("Employed");
				
				
				// Food Plan data
				CitizenPlan c4 = new CitizenPlan();
				c4.setCitizenName("David");
				c4.setGender("Male");
				c4.setPlanName("Food");
				c4.setPlanStatus("Approved");
				c4.setPlanStartDate(LocalDate.now());
				c4.setPlanendDate(LocalDate.now().plusMonths(6));
				c4.setBenifitAmt(5000.00);
				
				//Food Plan Data(Denied)   
				
				CitizenPlan c5 = new CitizenPlan();
				c5.setCitizenName("Robert");
				c5.setGender("Male");
				c5.setPlanName("Food");
				c5.setPlanStatus("Denied");
				c5.setPlanStartDate(LocalDate.now());
				c5.setPlanendDate(LocalDate.now().plusMonths(6));
				c5.setDenialReason("Rental Income");
				
				
				//Food Plan Data(Terminated)
				
						CitizenPlan c6 = new CitizenPlan();
						c6.setCitizenName("Orlen");
						c6.setGender("Fe-male");
						c6.setPlanName("Food");
						c6.setPlanStatus("Terminated");
						c6.setPlanStartDate(LocalDate.now().minusMonths(4));
						c6.setPlanendDate(LocalDate.now().plusMonths(6));
						c6.setBenifitAmt(5000.00);
						c6.setTerminatedDate(LocalDate.now());
						c6.setTerminationRsn("Employed");
						
						
						//Medical Plan Data
						CitizenPlan c7 = new CitizenPlan();
						c7.setCitizenName("Charles");
						c7.setGender("Male");
						c7.setPlanName("Medical");
						c7.setPlanStatus("Approved");
						c7.setPlanStartDate(LocalDate.now());
						c7.setPlanendDate(LocalDate.now().plusMonths(6));
						c7.setBenifitAmt(5000.00);
						
						//Medical Plan Data(Denied)   
						
						CitizenPlan c8 = new CitizenPlan();
						c8.setCitizenName("Buttler");
						c8.setGender("Male");
						c8.setPlanName("Medical");
						c8.setPlanStatus("Denied");
						c8.setPlanStartDate(LocalDate.now());
						c8.setPlanendDate(LocalDate.now().plusMonths(6));
						c8.setDenialReason("Rental Income");
						
						
						//cash Plan Data(Terminated)
						
								CitizenPlan c9 = new CitizenPlan();
								c9.setCitizenName("Neel");
								c9.setGender("Fe-male");
								c9.setPlanName("Food");
								c9.setPlanStatus("Terminated");
								c9.setPlanStartDate(LocalDate.now().minusMonths(4));
								c9.setPlanendDate(LocalDate.now().plusMonths(6));
								c9.setBenifitAmt(5000.00);
								c9.setTerminatedDate(LocalDate.now());
								c9.setTerminationRsn("Gov job");
						
						//Employement Plan Data
								CitizenPlan c10 = new CitizenPlan();
								c10.setCitizenName("Steve");
								c10.setGender("Male");
								c10.setPlanName("Employement");
								c10.setPlanStatus("Approved");
								c10.setPlanStartDate(LocalDate.now());
								c10.setPlanendDate(LocalDate.now().plusMonths(6));
								c10.setBenifitAmt(5000.00);
								
								//Employement Plan Data(Denied)   
								
								CitizenPlan c11 = new CitizenPlan();
								c11.setCitizenName("Moris");
								c11.setGender("Male");
								c11.setPlanName("Employement");
								c11.setPlanStatus("Denied");
								c11.setPlanStartDate(LocalDate.now());
								c11.setPlanendDate(LocalDate.now().plusMonths(6));
								c11.setDenialReason("Rental Income");
								
								
								//Employement Plan Data(Terminated)
								
										CitizenPlan c12 = new CitizenPlan();
										c12.setCitizenName("Gibs");
										c12.setGender("Fe-male");
										c12.setPlanName("Employement");
										c12.setPlanStatus("Terminated");
										c12.setPlanStartDate(LocalDate.now().minusMonths(4));
										c12.setPlanendDate(LocalDate.now().plusMonths(6));
										c12.setBenifitAmt(5000.00);
										c12.setTerminatedDate(LocalDate.now());
										c12.setTerminationRsn("Gov job");
								
										
										List<CitizenPlan> list = Arrays.asList(c1,c2,c3,c4,c5,c6,c7,c8,c9,c10,c11,c12);
										repo.saveAll(list);
	}

}
