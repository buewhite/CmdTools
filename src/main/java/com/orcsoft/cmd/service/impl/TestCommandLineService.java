package com.orcsoft.cmd.service.impl;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orcsoft.cmd.db.entity.Person;
import com.orcsoft.cmd.db.repo.PersonRepo;
import com.orcsoft.cmd.service.AbstractCommandLineService;
import com.orcsoft.cmd.util.CommandLineException;

import lombok.extern.log4j.Log4j2;

@Service(value = "TestCommandLine")
@Log4j2
public class TestCommandLineService extends AbstractCommandLineService {
	
	@Autowired PersonRepo personRepo;

	@Override
	public void validateCmd(String... args) throws CommandLineException {
		log.info("Test cmd args = "+Arrays.asList(args));

	}

	@Override
	public void processCommand(String... args) throws CommandLineException {
		log.info("processCommand");
		List<Person> personList = personRepo.findAll();
		for(Person p : personList) {
			log.info(p.toString());
		}
	}

}
