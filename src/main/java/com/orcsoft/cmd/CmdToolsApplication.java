package com.orcsoft.cmd;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.orcsoft.cmd.service.CommandLineService;

import lombok.extern.log4j.Log4j2;

@SpringBootApplication
@Log4j2
public class CmdToolsApplication implements CommandLineRunner {
	
	@Autowired ApplicationContext appContext;

	public static void main(String[] args) {
		SpringApplication.run(CmdToolsApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		try {
			CommandLineService srvc = null;
			String mainCmd = args[0];
			switch (mainCmd) {
				case "Import" : srvc = (CommandLineService) appContext.getBean("ImportCommandLine"); break;
				case "Test" : srvc = (CommandLineService) appContext.getBean("TestCommandLine"); break;
			}
			if(srvc != null) {
				srvc.doProcess(args);
			}else {
				log.error("not found command "+mainCmd);
			}
			
		}catch(Exception e) {
			log.error(e);
		}
	}

}
