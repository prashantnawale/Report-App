package com.report.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.apache.catalina.filters.ExpiresFilter.XHttpServletResponse;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openpdf.text.Document;
import org.openpdf.text.Font;
import org.openpdf.text.FontFactory;
import org.openpdf.text.PageSize;
import org.openpdf.text.Paragraph;
import org.openpdf.text.Phrase;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfTable;
import org.openpdf.text.pdf.PdfWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.report.entity.CitizenPlan;
import com.report.repo.CitizenPlanRepo;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class ReportServiceImpl implements ReportService {
	
	@Autowired
	private CitizenPlanRepo planRepo;

	@Override
	public List<String> getPlanNames() {
	    List<String> planName = Optional.ofNullable(planRepo.getPlanNames())
	                                    .orElse(Collections.emptyList());
	    return planName;
	}

	@Override
	public List<String> getPlanStatuses() {
		// TODO Auto-generated method stub
		List<String> planStatus= planRepo.getPlanStatus();
		return planStatus;
		//return planRepo.getPlanStatus();
	}

	@Override
	public List<CitizenPlan> search(SearchRequest request) {
		// TODO Auto-generated method stub
		CitizenPlan entity = new CitizenPlan();
//		if(null!=request.getPlanName() && !"".equals(request.getPlanName()))
//		{
//			entity.setPlanName(request.getPlanName());
//		}
//				
//		if(null!=request.getPlanStatus() && !"".equals(request.getPlanStatus()))
//		{
//			entity.setPlanStatus(request.getPlanName());
//		}
//		
//		if(null!=request.getGender() && !"".equals(request.getGender()))
//		{
//			entity.setGender(request.getPlanName());
//		}
//		
		 if (request.getPlanName() != null && !request.getPlanName().isEmpty()) {
		        entity.setPlanName(request.getPlanName());
		    }

		    if (request.getPlanStatus() != null && !request.getPlanStatus().isEmpty()) {
		        entity.setPlanStatus(request.getPlanStatus());
		    }

		    if (request.getGender() != null && !request.getGender().isEmpty()) {
		        entity.setGender(request.getGender());
		    }
		    

		    if (request.getStartDate() != null && !request.getStartDate().isEmpty()) {
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		        LocalDate startDate = LocalDate.parse(request.getStartDate(), formatter);
		        entity.setPlanStartDate(startDate);
		    }

		    if (request.getEndDate() != null && !request.getEndDate().isEmpty()) {
		        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		        LocalDate endDate = LocalDate.parse(request.getEndDate(), formatter);
		        entity.setPlanendDate(endDate);
		    } 
		      
		    

			return planRepo.findAll(Example.of(entity));
//		return planRepo.findAll();
		 
	}

	@Override
	public boolean exportExcel(HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		
	      

	        Workbook workbook = new HSSFWorkbook(); // or new HSSFWorkbook() for .xls
	        Sheet sheet = workbook.createSheet("plans-data");

	        // Header Row
	        Row headerRow = sheet.createRow(0);
	        headerRow.createCell(0).setCellValue("ID");
	        headerRow.createCell(1).setCellValue("Citizen Name");
	        headerRow.createCell(2).setCellValue("Plan Name");
	        headerRow.createCell(3).setCellValue("Plan Status");
	        headerRow.createCell(4).setCellValue("Plan Start Date");
	        headerRow.createCell(5).setCellValue("Plan End Date");
	        headerRow.createCell(6).setCellValue("Benefit Amt");

	        List<CitizenPlan> records = planRepo.findAll();
	        // Data Rows
	         
	        int dataRowIndex = 1;
	        for (CitizenPlan plan : records) {
	            Row dataRow = sheet.createRow(dataRowIndex++);
	            dataRow.createCell(0).setCellValue(plan.getCitizenId());
	            dataRow.createCell(1).setCellValue(plan.getCitizenName());
	            dataRow.createCell(2).setCellValue(plan.getPlanName());
	            dataRow.createCell(3).setCellValue(plan.getPlanStatus());
       
	            if (plan.getPlanStartDate() != null)
	                dataRow.createCell(4).setCellValue(plan.getPlanStartDate().toString());
	            if (plan.getPlanendDate() != null)
	                dataRow.createCell(5).setCellValue(plan.getPlanendDate().toString());
	          
	            
	            if(plan.getBenifitAmt() != null) {
                dataRow.createCell(6).setCellValue(plan.getBenifitAmt());
	        }else {
	        dataRow.createCell(6).setCellValue("N/A");
	        }

	        }

	        // Write to file
//	      FileOutputStream fos = new FileOutputStream(new File("plans.xlsx")) ;
	        ServletOutputStream outputStream = response.getOutputStream();
	     
	        workbook.write(outputStream);
	        workbook.close();
	        return true;
	        
		}

//	    } catch (IOException e) {
//	        e.printStackTrace();
//	        return false;
//	    }
//	}




	@Override
	public boolean exportPdf(HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		Document document = new Document(PageSize.A4);
		PdfWriter.getInstance(document, response.getOutputStream());
		document.open();
		
		Font fontTitle= FontFactory.getFont(FontFactory.TIMES_ROMAN);
		fontTitle.setSize(20);
		Paragraph paragraph = new Paragraph("Citizen Plans",fontTitle);
		
		paragraph.setAlignment(Paragraph.ALIGN_CENTER);
		document.add(paragraph);
		
		PdfPTable table = new PdfPTable(6);
		table.setSpacingBefore(5);
		table.addCell("Id");
		table.addCell("Citizen Name");
		table.addCell("Plan Name");
		table.addCell("Plan Status");
		table.addCell("Start Date");
		table.addCell("End Date");

		
		List<CitizenPlan> plans=planRepo.findAll();
		
		
		for(CitizenPlan plan : plans)
		{ 
			table.addCell(String.valueOf(plan.getCitizenId())); 
			table.addCell(plan.getCitizenName());
			table.addCell(plan.getPlanName());
			table.addCell(plan.getPlanStatus());
			table.addCell(plan.getPlanStartDate()+"");
			table.addCell(plan.getPlanendDate()+""); 
			
		}
		
//		for (CitizenPlan plan : plans) {
//	        table.addCell(new Phrase(String.valueOf(plan.getCitizenId())));
//	        table.addCell(new Phrase(plan.getCitizenName()));
//	        table.addCell(new Phrase(plan.getPlanName()));
//	        table.addCell(new Phrase(plan.getPlanStatus()));
//
//	        table.addCell(new Phrase(
//	            plan.getPlanStartDate() != null ? plan.getPlanStartDate().format(fmt) : "N/A"));
//	        table.addCell(new Phrase(
//	            plan.getPlanendDate() != null ? plan.getPlanendDate().format(fmt) : "N/A"));
//	        table.addCell(new Phrase(
//	            plan.getBenifitAmt() != null ? plan.getBenifitAmt().toString() : "N/A"));
//	    }
		
		document.add(table);
		
		document.close();
		return false; 
	}

}
