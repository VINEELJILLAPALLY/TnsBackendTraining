package com.kprit.tns.backendtrainig.oopsdemo;

public class EncapsulationDemo {
	private int empid;
	private String empname;
	private int salary;
	
	public int getempid() {
		return empid;
	}
	
	public void setempid(int empid) {
		this.empid=empid;
	}
		
		public String getempname() {
			return empname;
		}
		
		public void setempname(String empname) {
			this.empname=empname;
		}
			
			public int getsalary() {
				return salary;
			}
			
			public void setsalary(int salary) {
				this.salary=salary;
				
			}
			
			public void display() {
				System.out.println("The Employee id "+empid);
				System.out.println("The Employee name "+empname);
				System.out.println("The Employee salary "+salary);
			}
			
	
	}

