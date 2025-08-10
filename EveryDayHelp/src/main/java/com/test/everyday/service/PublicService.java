package com.test.everyday.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.test.everyday.entity.Contacts;
import com.test.everyday.entity.Employee;
import com.test.everyday.repository.ContactRepository;

@Service
public class PublicService {
private ContactRepository contactRepository;

public PublicService(ContactRepository contactRepository) {
	super();
	this.contactRepository = contactRepository;
}

public void addContact(Contacts contacts) {
	Contacts cnt=contactRepository.save(contacts);
	
}




}
