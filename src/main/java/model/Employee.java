package model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name=("Employee"))
public class Employee {
	@Id
	private Integer eid;
	private String EName;
	private Double ESalary;
	public Employee() {
		System.out.println("employee object is created");
	}
	public Integer getEid() {
		return eid;
	}
	public void setEid(Integer eid) {
		this.eid = eid;
	}
	public String getEName() {
		return EName;
	}
	public void setEName(String eName) {
		EName = eName;
	}
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", EName=" + EName + ", ESalary=" + ESalary + "]";
	}
	public Double getESalary() {
		return ESalary;
	}
	public void setESalary(Double eSalary) {
		ESalary = eSalary;
	}

}
