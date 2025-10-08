package com.report.service;

import java.util.List;

import org.apache.catalina.filters.ExpiresFilter.XHttpServletResponse;

import com.report.entity.CitizenPlan;

import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {
	
	public List<String> getPlanNames();
	public List<String> getPlanStatuses();
	 
	public List<CitizenPlan>search  (SearchRequest request);
	
	 public boolean exportExcel(HttpServletResponse response) throws Exception; 
	
	 public boolean exportPdf(HttpServletResponse response) throws Exception;
}
