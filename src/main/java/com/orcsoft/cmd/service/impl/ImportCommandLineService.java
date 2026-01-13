package com.orcsoft.cmd.service.impl;

import java.text.SimpleDateFormat;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.orcsoft.cmd.db.entity.Person;
import com.orcsoft.cmd.db.repo.PersonRepo;
import com.orcsoft.cmd.service.AbstractCommandLineService;
import com.orcsoft.cmd.util.CommandLineException;

import lombok.extern.log4j.Log4j2;

@Service(value = "ImportCommandLine")
@Log4j2
public class ImportCommandLineService extends AbstractCommandLineService {
	
	@Autowired PersonRepo personRepo;

	@Override
	public void validateCmd(String... args) throws CommandLineException {
		if(!"Import".equalsIgnoreCase(args[0])) {
			throw new CommandLineException("Command line import format fail");
		}
		if(args.length != 5) {
			throw new CommandLineException("Command line import format mush have 5 arguments");
		}
		SimpleDateFormat dFormat = new SimpleDateFormat("yyyy-MM-dd");
		try {
			dFormat.parse(args[1]);
		}catch(Exception e) {
			throw new CommandLineException("Command line import 2nd argument must be yyyy-MM-dd");
		}
		if(!"Female".equalsIgnoreCase(args[3]) && !"Male".equalsIgnoreCase(args[3])) {
			throw new CommandLineException("Command line import 4th argument must be Male or Female");
		}
		
	}

	@Override
	public void processCommand(String... args) throws CommandLineException {
		Person p = new Person();
		p.setTxDate(args[1]);
		p.setName(args[2]);
		p.setGender(args[3]);
		p.setNation(args[4]);
		personRepo.save(p);
		log.info("add "+p.getName()+ "success id="+p.getId());
	}

}
