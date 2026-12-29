public class Appointment{
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient,Doctor doctor,String date,String time,String room){
        this.patient=patient;
        this.doctor=doctor;
        this.details=new AppointmentDetails(date,time,room);
    }

    public Patient getPatient(){return patient;}
    public Doctor getDoctor(){return doctor;}
    public AppointmentDetails getDetails(){return details;}

    public void displayInfo(){
        String pInfo=(patient!=null)?patient.getName()+" (ID "+patient.getId()+")":"None";
        String dInfo=(doctor!=null)?doctor.getName()+" ["+doctor.getSpecialization()+"] (ID "+doctor.getId()+")":"None";
        System.out.println("Appointment: Patient="+pInfo+" | Doctor="+dInfo+" | "+details);
    }

    @Override
    public String toString(){
        return "Appointment{"+details+"}";
    }
}