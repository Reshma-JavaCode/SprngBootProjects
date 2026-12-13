package com.pack1;

public class Employee {

	int eid,age;
	String ename;
	
	public Employee()
	{
		System.out.println("No arg Constructor");
	}
	public Employee(int eid,String ename,int age)
	{
		this.eid=eid;
		this.age=age;
		this.ename=ename;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", age=" + age + ", ename=" + ename + "]";
	}
	
	
}
