package com.orcsoft.cmd.service;

import com.orcsoft.cmd.util.CommandLineException;

public interface CommandLineService {

	public void doProcess(String...args) throws CommandLineException;
}
