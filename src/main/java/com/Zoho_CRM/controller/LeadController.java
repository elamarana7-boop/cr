package com.Zoho_CRM.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity; 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Zoho_CRM.entity.Lead;
import com.Zoho_CRM.service.LeadService;


@Controller
@RequestMapping("/zohocrm")
public class LeadController {
	@Autowired
	private LeadService leadserv;
	
	@GetMapping("/show")
	public String show() {
		return "show";
	}
/*
@RequestMapping(/kaamal)
 method

@getMapping
 
 @PostMapping("/show")
	public String sh5ow() {
		
		return "show";
	}
 
 @PutMapping("/show")

	public String show() {
		
		return "show";
	}

@DeleteMapping("/show")
	public String show() {
		
		return "show";
	}
	
 */
	@PostMapping("/savedata")
	public String savedata(Lead lead) {
		leadserv.saveLeadData(lead);
//		ResponseEntity.ok( "Your Data is Stored");
		return "show";
		
	}
	
			
	@GetMapping("/listdata")
	public String listAllData( Lead lead, Model model) {
	    List<Lead> listdata = leadserv.listAllInfo(lead);
	    model.addAttribute("listdata", listdata); // Pass to JSP
	    return "showdata";
	}
	@GetMapping("/delete")
	public String Delete(@RequestParam("id")long id) {
		leadserv.deleteById(id);
		
		return "redirect:/zohocrm/listdata";
	}
	@GetMapping("/update")
	public String update(@RequestParam("id")long id,Model model) {
		
		Lead lead=leadserv.updatebyid(id);
		model.addAttribute("lead",lead);
		
		return "update_data";
	}
	@PostMapping("/updatedata")
	public String updatedata(Lead lead) {
	leadserv.updatedata(lead);
	return "redirect:/zohocrm/listdata";
}
}
