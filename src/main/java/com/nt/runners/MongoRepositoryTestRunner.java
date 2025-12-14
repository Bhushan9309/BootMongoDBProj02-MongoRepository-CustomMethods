package com.nt.runners;




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nt.document.Employee;
import com.nt.service.IEmployeeMgmtService;

@Component
public class MongoRepositoryTestRunner implements CommandLineRunner {

    
	@Autowired
	private IEmployeeMgmtService empService;


	@Override
	public void run(String... args) throws Exception {
		/*
		 * try { List<Employee>
		 * list=empService.showEmployeesByAddrs(List.of("Mumbai","Nagpur"));
		 * list.forEach(emp->{ System.out.println(emp); });
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { List<Employee> list=empService.showEmployeesBySalaryRange(8100.0,
		 * 100000.0); list.forEach(emp->{ System.out.println(emp); });
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { List<Object[]> list=empService.fetchEmployeesDataByAddrs("Mumbai");
		 * list.forEach(data->{ System.out.println(Arrays.toString(data)); });
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { List<Employee> list=empService.fetchEmployeesAddrs("Mumbai");
		 * list.forEach(System.out::println);
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		/*
		 * try { List<Employee>
		 * list=empService.showEmployeesBySalaryRange(4500.0,10000.0);
		 * list.forEach(System.out::println);
		 * 
		 * } catch (Exception e) { e.printStackTrace(); }
		 */
		try {
			List<Employee> list=empService.fetchEmployeesByAddrs("Mumbai", "Chennai");
			list.forEach(System.out::println);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

}
