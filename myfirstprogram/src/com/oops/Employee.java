package com.oops;
//Dto:data transfer object
//pojo:plain old java object

public class Employee {
	int eid;
	String ename;
	double sal;
	public Employee() {
		
	}
	
	// no arg constructor ,paramertized constructor,getter ,setter, to string then it is called fully encapsulation


	public Employee(int eid, String ename, double sal) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.sal = sal;
	}
	public 	void setEid(int eid) {
			this.eid=eid;
		}
public	 int getEid() {
		 return eid;

	}
  public void setEname(String ename) {
	 this.ename=ename;
 }

 public String getEname() {
	return ename;
}
 public void setSal(double sal) {
	this.sal=sal;

}
 public double getSal() {
	return sal;
}
 
}