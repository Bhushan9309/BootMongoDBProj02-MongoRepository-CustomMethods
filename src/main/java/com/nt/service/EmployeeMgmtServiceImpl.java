package com.nt.service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.document.Employee;
import com.nt.repository.IEmployeeRepository;

@Service
public class EmployeeMgmtServiceImpl implements IEmployeeMgmtService {
	@Autowired
	private IEmployeeRepository empRepo;

	@Override
	public List<Employee> showEmployeesByAddrs(List<String> cities) {
		// use repository
		return empRepo.findByEaddIn(cities);
	}

	@Override
	public List<Employee> showEmployeesBySalaryRange(double start, double end) {
		return empRepo.findBySalaryBetween(start, end);
	}
	

	@Override
	public List<Object[]> fetchEmployeesDataByAddrs(String addrs) {
		return empRepo.showEmployeeDataByAddrs(addrs);
	}

	@Override
	public List<Employee> fetchEmployeesAddrs(String addrs) {
		return empRepo.showEmployees(addrs);
	}

	@Override
	public List<Employee> fetchEmployeesBySalaryRange(double start, double end) {
		return empRepo.showEmployeesBySalRange(start,end);
	}

	@Override
	public List<Employee> fetchEmployeesByAddrs(String addrs1, String addrs2) {
		return empRepo.fetchEmpsByAddresses(addrs1, addrs2);
	}



	


	

	

}
