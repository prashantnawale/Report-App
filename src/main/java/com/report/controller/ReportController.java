package com.report.controller;
import org.springframework.ui.Model;

import java.util.List;

import org.apache.catalina.filters.ExpiresFilter.XHttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;

import com.report.entity.CitizenPlan;
import com.report.service.ReportService;
import com.report.service.SearchRequest;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.bind.annotation.ModelAttribute;


@Controller
public class ReportController {

	@Autowired
	private ReportService service;
	
	@GetMapping("/pdf")
	public void pdfExport(HttpServletResponse response) throws Exception {
		response.setContentType("application/pdf");
		
		response.addHeader("Content-Disposition", "attachment;filename=plans.pdf");
		service.exportPdf(response);
	}
	
	
	@GetMapping("/excel")
	public void excelExport(HttpServletResponse response) throws Exception {
		response.setContentType("application/octet-stream");
		
		response.addHeader("Content-Disposition", "attachment;filename=plans.xls");
		service.exportExcel(response);
	}
	
	@PostMapping("/search")
	public String handleSearch(@ModelAttribute("search")SearchRequest request, Model model) {
		System.out.println(request+"  search Method");
		
		 List<CitizenPlan> plans=service.search(request);
		model.addAttribute("plans",plans);
		init(model);
		return"index";
	}
	
	  @GetMapping("/")
	    public String indexPage(Model model) {
		  SearchRequest searchObj = new SearchRequest();
		  System.out.println("GetMapping");
		    model.addAttribute("search", searchObj);
		    init(model);
		 
		    return "index"; // will look for index.html/index.jsp based on config
	    }
	private void init(Model model) {
		   model.addAttribute("names",service.getPlanNames());
		   model.addAttribute("status",service.getPlanStatuses());
		   System.out.println("InIt method");

	}
}  
