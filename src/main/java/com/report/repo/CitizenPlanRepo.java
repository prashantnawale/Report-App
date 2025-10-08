package com.report.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.report.entity.CitizenPlan;

public interface CitizenPlanRepo extends JpaRepository<CitizenPlan, Integer> {

	  @Query("SELECT DISTINCT(planName) FROM CitizenPlan")
	    List<String> getPlanNames();
	  
	  @Query("select distinct(planStatus) from CitizenPlan")
	  List<String> getPlanStatus();
}
