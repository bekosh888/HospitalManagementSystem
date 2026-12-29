import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Patient p1=new Patient("Aliya Nurpeisova",24,"Flu",5000.0);
        Patient p2=new Patient("Dias Sadvakasov",31,"Fracture",0.0);
        Patient p3=new Patient();
        p3.setName("Amina Kenzhe");
        p3.setAge(19);
        p3.setDiagnosis("Gastritis");
        p3.addCharge(2500.0);
        Patient[] patients={p1,p2,p3};

        Doctor d1=new Doctor("Dr. Marat Omarov",45,"Cardiology",450000.0);
        Doctor d2=new Doctor("Dr. Saule Tulegen",38,"Therapy",380000.0);
        Doctor d3=new Doctor();
        d3.setName("Dr. Timur Bekov");
        d3.setAge(50);
        d3.setSpecialization("Surgery");
        d3.setSalary(520000.0);
        Doctor[] doctors={d1,d2,d3};

        Department dept1=new Department("Cardiology & Therapy",new Doctor[]{d1,d2});
        Department dept2=new Department("Surgery",new Doctor[]{d3});
        Department[] departments={dept1,dept2};

        Appointment a1=new Appointment(p1,d1,"2026-12-30","10:00","201");
        Appointment a2=new Appointment(p2,d3,"2026-12-30","11:30","105");
        Appointment a3=new Appointment(p3,d2,"2026-12-31","09:15","302");
        Appointment[] appointments={a1,a2,a3};

        Person[] people={p1,p2,p3,d1,d2,d3};
        System.out.println("=== Polymorphic displayInfo() ===");
        for(int i=0;i<people.length;i++)people[i].displayInfo();
        System.out.println(p1.billingSummary());

        Scanner sc=new Scanner(System.in);
        int choice=-1;
        while(choice!=0){
            printMenu();
            if(!sc.hasNextInt()){
                System.out.println("Error: enter a number from 0 to 8.");
                sc.nextLine();
                continue;
            }
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    for(int i=0;i<patients.length;i++)patients[i].displayInfo();
                    break;
                case 2:
                    for(int i=0;i<doctors.length;i++)doctors[i].displayInfo();
                    break;
                case 3:
                    for(int i=0;i<departments.length;i++)departments[i].displayInfo();
                    break;
                case 4:
                    for(int i=0;i<appointments.length;i++)appointments[i].displayInfo();
                    break;
                case 5:
                    int id=readId(sc);
                    Person found=findPerson(people,id);
                    if(found==null)System.out.println("Error: person with ID "+id+" not found.");
                    else found.displayInfo();
                    break;
                case 6:
                    int pidCharge=readId(sc);
                    Patient patCharge=findPatient(patients,pidCharge);
                    if(patCharge==null){System.out.println("Error: patient not found.");break;}
                    double amtCharge=readAmount(sc);
                    if(patCharge.addCharge(amtCharge))System.out.println("Charge added. Balance: "+patCharge.getOutstandingBalance());
                    else System.out.println("Error: invalid charge amount. Balance: "+patCharge.getOutstandingBalance());
                    break;
                case 7:
                    int pidPay=readId(sc);
                    Patient patPay=findPatient(patients,pidPay);
                    if(patPay==null){System.out.println("Error: patient not found.");break;}
                    double amtPay=readAmount(sc);
                    if(patPay.payBill(amtPay))System.out.println("Payment successful. Balance: "+patPay.getOutstandingBalance());
                    else System.out.println("Error: invalid or excessive payment. Balance: "+patPay.getOutstandingBalance());
                    break;
                case 8:
                    int did=readId(sc);
                    Doctor doc=findDoctor(doctors,did);
                    if(doc==null){System.out.println("Error: doctor not found.");break;}
                    System.out.print("New specialization: ");
                    String spec=sc.nextLine();
                    doc.setSpecialization(spec);
                    System.out.println("Updated: "+doc);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Error: unknown menu option.");
            }
        }
        sc.close();
    }

    private static void printMenu(){
        System.out.println("\n1-Patients 2-Doctors 3-Departments 4-Appointments 5-Find by ID 6-Charge 7-Pay 8-Update spec 0-Exit");
        System.out.print("Choice: ");
    }

    private static int readId(Scanner sc){
        System.out.print("Enter ID: ");
        while(!sc.hasNextInt()){System.out.print("Invalid ID, retry: ");sc.nextLine();}
        int v=sc.nextInt();sc.nextLine();return v;
    }

    private static double readAmount(Scanner sc){
        System.out.print("Enter amount: ");
        while(!sc.hasNextDouble()){System.out.print("Invalid amount, retry: ");sc.nextLine();}
        double v=sc.nextDouble();sc.nextLine();return v;
    }

    private static Person findPerson(Person[] arr,int id){
        for(int i=0;i<arr.length;i++)if(arr[i].getId()==id)return arr[i];
        return null;
    }

    private static Patient findPatient(Patient[] arr,int id){
        for(int i=0;i<arr.length;i++)if(arr[i].getId()==id)return arr[i];
        return null;
    }

    private static Doctor findDoctor(Doctor[] arr,int id){
        for(int i=0;i<arr.length;i++)if(arr[i].getId()==id)return arr[i];
        return null;
    }
}