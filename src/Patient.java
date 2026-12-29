public class Patient extends Person implements Billable{
    private String diagnosis;
    private double outstandingBalance;

    public Patient(){
        super();
        this.diagnosis="Not assigned";
        this.outstandingBalance=0.0;
    }

    public Patient(String name,int age,String diagnosis,double outstandingBalance){
        super(name,age);
        this.diagnosis=isValidText(diagnosis)?diagnosis.trim():"Not assigned";
        this.outstandingBalance=isValidMoney(outstandingBalance)?outstandingBalance:0.0;
    }

    private boolean isValidText(String v){return v!=null&&!v.isBlank();}
    private boolean isValidMoney(double v){return Double.isFinite(v)&&v>=0.0;}
    private boolean isPositiveFinite(double v){return Double.isFinite(v)&&v>0.0;}

    String billingSummary(){
        return "Patient #"+id+" ("+getName()+") balance: "+outstandingBalance;
    }

    public String getDiagnosis(){return diagnosis;}
    public double getOutstandingBalance(){return outstandingBalance;}

    public void setDiagnosis(String diagnosis){
        if(isValidText(diagnosis))this.diagnosis=diagnosis.trim();
    }

    @Override
    public boolean addCharge(double amount){
        if(!isPositiveFinite(amount))return false;
        double next=outstandingBalance+amount;
        if(!Double.isFinite(next))return false;
        outstandingBalance=next;
        return true;
    }

    @Override
    public boolean payBill(double amount){
        if(!isPositiveFinite(amount)||amount>outstandingBalance)return false;
        outstandingBalance-=amount;
        return true;
    }

    @Override
    public void displayInfo(){
        System.out.println("Patient ID: "+id+" | Name: "+getName()+" | Age: "+getAge()+" | Diagnosis: "+diagnosis+" | Balance: "+outstandingBalance);
    }

    @Override
    public String toString(){
        return "Patient{id="+id+", name='"+getName()+"', age="+getAge()+", diagnosis='"+diagnosis+"', balance="+outstandingBalance+"}";
    }
}