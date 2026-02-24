package hospital_renew;

public class Hospital {
	int patient_id;
	String name;
	String doj;
	String Slot;
	
	public Hospital() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Hospital(int patient_id, String name, String doj, String slot) {
		super();
		this.patient_id = patient_id;
		this.name = name;
		this.doj = doj;
		Slot = slot;
	}
	public int getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(int patient_id) {
		this.patient_id = patient_id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	public String getSlot() {
		return Slot;
	}
	public void setSlot(String slot) {
		Slot = slot;
	}
	
	
	

}
