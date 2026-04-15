package p2_cosc2436;

public class AppointmentBST {
	 public AppointmentNode root;

	    public AppointmentBST() {
	        root = null;
	    }

	    public void addAppointment(PatientAppointment appointment) {
	        root = insert(root, appointment);
	    }
/* Appointment Scheduling:

Schedule a new appointment with patient details such as patient ID, name, 
and appointment time.
Ensure no two appointments can have the exact same time slot.
*/
	   /* private AppointmentNode insertRec(AppointmentNode root, PatientAppointment appointment) 
	    {
	        if (root == null) 
	        {
	        	root = new AppointmentNode(appointment);
	        	return root;
	        }
	        if (appointment.getAppointmentTime().compareTo(root.data.getAppointmentTime()) < 0) 
	        {
	            root.left = insertRec(root.left, appointment);
	        } 
	        else if (appointment.getAppointmentTime().compareTo(root.data.getAppointmentTime()) > 0) 
	        {
	            root.right = insertRec(root.right, appointment);
	        } 
	        else 
	        {
	            System.out.println("Error: Appointment with the same time already exists.");
	        }

	        return root; 
	    	} */
	    public AppointmentNode insert(AppointmentNode node, PatientAppointment appointment) {
	    	if (node == null) 
	    		return new AppointmentNode(appointment);
	    	
	    	int key = appointment.getPatientID();
	    	if (key < node.data.getPatientID()) 
	    		node.left = insert(node.left, appointment);
	    	else if (key > node.data.getPatientID()) 
	    		node.right = insert(node.right, appointment);
	    	else {
	    		System.out.println("Appointment with ID: " + appointment.getPatientID() + " already exist");
	    	}
	    	return node;
	    }
	    
	    
	    
	    /* Appointment Searching:

			Search for an appointment using the patient ID or appointment time.
	 		appointment details if found.

	     * */
	    public PatientAppointment searchAppointmentTime(String appointmentTime) 
	    {
	    	return searchAppointmentTime (root, appointmentTime);
	    } 

		private PatientAppointment searchAppointmentTime(AppointmentNode root, String appointmentTime) 
		{
			// TODO Auto-generated method stub
			if (root == null) {
				return null;
			}else {
				if (root.data.getAppointmentTime().equals(appointmentTime)) {
					return root.data;
				}else {
					return null;
				}
			}
			
			
		}
 
/* Appointment Cancellation:

Cancel an existing appointment.
Update the BST accordingly to remove the cancelled appointment. */
		
	public AppointmentNode deleteAppointment(AppointmentNode root, PatientAppointment appointment) 
		{
		if (root == null) 
			return root;
		
			if (appointment.getAppointmentTime().compareTo(root.data.getAppointmentTime()) < 0){
				root.left = deleteAppointment(root.left, appointment);
				return root;
				
			} else if (appointment.getAppointmentTime().compareTo(root.data.getAppointmentTime())> 0) 
			{
				root.right = deleteAppointment(root.right, appointment);
				return root;
			}
			
			// If one of the children is empty
			if (root.left == null) {
				return root.right;
			} else if (root.right == null){ 
				return root.left;
			}
			
			//if both children exist
			else {
				AppointmentNode succParent  = root;
				
				//find successor
				AppointmentNode succ = root.right;
				while (succ.left != null) {
					succParent = succ;
					succ = succ.left;
				}
				
				if (succParent != root) {
					succParent.left = succ.right;
				}else {
					succParent.right = succ.right;
				}
				root.data = succ.data;
				return root;
				
			}
				
			
		}
		
			
		
		/* Viewing Appointments:

Provide functionality to view all appointments for a given day in chronological order. */
	    public void viewAppointment() 
	    {
	    	System.out.println("Appointments for the day: ");
	    	inOrderTraversal(root);
	    }
	    
// Method for in-order traversal to display appointments in order omitted for brevity
	    public void inOrderTraversal(AppointmentNode root) 
	    {
	    	if (root != null) 
	    	{
	    		inOrderTraversal(root.left);
	    		
	    		System.out.println("Patient ID: " + root.data.patientID + ", Patient Name: " + root.data.patientName + ", Appointment Time: " + root.data.appointmentTime );
	    		
	    		inOrderTraversal(root.right);
	    		
	    	}
	    }
	    
	}

