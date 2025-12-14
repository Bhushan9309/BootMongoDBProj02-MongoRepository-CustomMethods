package com.nt.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.nt.document.Employee;

public interface IEmployeeRepository extends MongoRepository<Employee, String> {
	//=========These are finder methods ==================
	public List<Employee> findByEaddIn(List<String> cities);
	public List<Employee> findBySalaryBetween(double start,double end);
	//=========These are query methods ==================
	//@Query(value = "{eadd:?0 }",fields = "{name:1,eadd:1}")
	@Query(value = "{eadd:?0 }",fields = "{id:0,name:1,eadd:1}")
	public List<Object[]> showEmployeeDataByAddrs(String addrs);
	
	//@Query(value = "{eadd:?0 }",fields = "{}")
	@Query(value = "{eadd:?0 }")
	public List<Employee> showEmployees(String addrs);
	
	@Query(value = "{salary:{$gte:?0},salary:{$lte:?1}}")
	public List<Employee> showEmployeesBySalRange(double start,double end);
	
	@Query("{ '$or': [ { 'eadd': ?0 }, {'eadd': ?1 } ] }")
	public List<Employee> fetchEmpsByAddresses(String addrs1,String addrs2);

}
