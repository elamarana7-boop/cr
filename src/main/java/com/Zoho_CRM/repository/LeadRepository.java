package com.Zoho_CRM.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Zoho_CRM.entity.Lead;

@Repository
public interface LeadRepository extends JpaRepository<Lead, Long> {

}
