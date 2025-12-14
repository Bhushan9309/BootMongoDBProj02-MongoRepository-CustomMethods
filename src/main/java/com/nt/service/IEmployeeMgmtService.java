package com.nt.service;

import java.util.List;

import com.nt.document.Employee;

public interface IEmployeeMgmtService {
	public List<Employee> showEmployeesByAddrs(List<String> cities);
	public List<Employee> showEmployeesBySalaryRange(double start,double end);
	
	public List<Object[]> fetchEmployeesDataByAddrs(String addrs);
	
	public List<Employee> fetchEmployeesAddrs(String addrs);
	public List<Employee> fetchEmployeesBySalaryRange(double start,double end);
	 public List<Employee> fetchEmployeesByAddrs(String addrs1,String addrs2);

}
