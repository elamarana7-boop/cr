package com.Zoho_CRM.service;

import java.util.List;

import com.Zoho_CRM.entity.Lead;

public interface LeadService {
	public void saveLeadData(Lead lead);
	
	public List<Lead> listAllInfo(Lead lead);

	public void deleteById(long id);

	public Lead updatebyid(long id);

	public void updatedata(Lead lead);

}

































