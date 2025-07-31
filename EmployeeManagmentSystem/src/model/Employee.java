package model;

public class Employee {
	private String id;
	private String name;
	private String dept;
	private String mobNo;
	private int exp;
	
	public Employee(String id,String name,String dept,String mobNo,int exp)
	{
		this.id=id;
		this.name=name;
		this.dept=dept;
		this.mobNo=mobNo;
		this.exp=exp;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public String getMobNo() {
		return mobNo;
	}

	public void setMobNo(String mobNo) {
		this.mobNo = mobNo;
	}

	public int getExp() {
		return exp;
	}

	public void setExp(int exp) {
		this.exp = exp;
	}

}
