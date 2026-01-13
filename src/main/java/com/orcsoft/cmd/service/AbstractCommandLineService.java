package com.orcsoft.cmd.service;

import com.orcsoft.cmd.util.CommandLineException;

public abstract class AbstractCommandLineService implements CommandLineService {

	public void doProcess(String...args) throws CommandLineException{
		validateCmd(args);
		processCommand(args);
	}
	
	abstract public void validateCmd(String...args)throws CommandLineException;
	abstract public void processCommand(String...args)throws CommandLineException;
}
