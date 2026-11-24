package com.oops;

public class TestEmpoyee {

	public static void main(String[] args) {
		//accessing the default  data within package
		Employee emp3 = new Employee(45,"rohit",55550);
		System.out.println(emp3.getEid());
		System.out.println(emp3.getEname());
		System.out.println(emp3.getSal());
		
		Employee emp1 = new Employee();
		
		emp1.setEid(96);
		emp1.setEname("iyer");
		emp1.setSal(500000);
		System.out.println(emp1.getEid());
		System.out.println(emp1.getEname());
		System.out.println(emp1.getSal());
		
		Employee emp2 = new Employee();

		emp2.setEid(18);
		emp2.setEname("kohil");
		emp2.setSal(100000);
		System.out.println(emp2.getEid());
		System.out.println(emp2.getEname());
		System.out.println(emp2.getSal());

		
		
		
		
		
		
		
		
		
		
		//emp1.eid=96;
		//emp1.ename="iyer";
	//	emp1.sal=100000.0;
		//System.out.println(emp1.eid);
		//System.out.println(emp1.ename);
		//System.out.println(emp1.sal);
	}

}
