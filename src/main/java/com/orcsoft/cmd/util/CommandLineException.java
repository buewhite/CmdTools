package com.orcsoft.cmd.util;

import org.hibernate.mapping.MappedSuperclass;

public class CommandLineException extends Exception {

	public CommandLineException() {
		super();
	}
	
	public CommandLineException(String message) {
		super(message);
	}
}
