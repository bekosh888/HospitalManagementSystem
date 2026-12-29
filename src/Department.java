public class Department{
    private String name;
    private Doctor[] doctors;

    public Department(String name,Doctor[] doctors){
        this.name=(name!=null&&!name.isBlank())?name.trim():"Not assigned";
        this.doctors=(doctors!=null)?doctors:new Doctor[0];
    }

    public String getName(){return name;}
    public Doctor[] getDoctors(){return doctors;}

    public void displayInfo(){
        System.out.println("Department: "+name+" | Doctors: "+doctors.length);
        for(int i=0;i<doctors.length;i++){
            if(doctors[i]!=null)System.out.println("  - "+doctors[i].getName()+" ("+doctors[i].getSpecialization()+", ID "+doctors[i].getId()+")");
        }
    }

    @Override
    public String toString(){
        return "Department{name='"+name+"', doctorsCount="+doctors.length+"}";
    }
}