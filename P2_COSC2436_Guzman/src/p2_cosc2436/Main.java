package p2_cosc2436;

public class Main {

	public static void main(String[] args) {
		AppointmentBST bst = new AppointmentBST();
		
		//add/scheduling appointments
		PatientAppointment a1 = new PatientAppointment(3, "Abigail", "10:00AM");
		PatientAppointment a2 = new PatientAppointment(1, "Luke", "9:00AM");
		PatientAppointment a3 = new PatientAppointment(2, "Carl", "7:30AM");
		
		bst.addAppointment(a1);
		bst.addAppointment(a2);
		bst.addAppointment(a3);
		
		//viewing appointments
		bst.viewAppointment();
		
		//deleting/canceling appointments 
		System.out.println("Canceling or deleting an appointment: Patient ID 3 ");
		bst.root = bst.deleteAppointment(bst.root, a1);
		
		//updating appointments after deletion or canceling
		System.out.println("Appointments after canceling or deleting: ");
		bst.inOrderTraversal(bst.root);
		
		//searching patients with time
		String time = "9:00AM";
		PatientAppointment found = bst.searchAppointmentTime(time);
		System.out.println("Searching a patient with appointment time: " + time );
		
		if (found != null) {
			System.out.println("Appointment found: ");
			System.out.println("Patient ID: " + found.getPatientID());
			System.out.println("Patient Name: " + found.getPatientName());
			System.out.println("Time: " + found.getAppointmentTime());
		}
		else {
			System.out.println("No appointments at: " + time);
		}
	}

}
