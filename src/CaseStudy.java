
class Patient{
    private String patientId;
    private String patientName;
    private int age;
    private String disease;
    private String contactNo="Not Assigned";

    private boolean isValidContact(String num){
        if(num.matches("\\d{10}")){
            return true;
        }
        else {
            return false;
        }
    }

    public Patient(String patientId, String patientName, int age, String disease, String contactNo) {
        this.patientId = patientId;
        this.patientName = patientName;
        if(!(age<0)){
            this.age = age;
        }
        else {
            System.out.println("invalid age");
        }
        this.disease = disease;
        if(isValidContact(contactNo)){
            this.contactNo = contactNo;
        }
        else{
            System.out.println("invalid contact number");
        }
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(!(age<0)){
            this.age = age;
        }
        else {
            System.out.println("invalid age");
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        if(isValidContact(contactNo)){
            this.contactNo = contactNo;
        }
        else{
            System.out.println("invalid contact number");
        }
    }
    public void displayPatientDetails(){
        System.out.println("Patient{" +
                "patientId = " + patientId +
                ", patientName = " + patientName +
                ", age = " + age +
                ", disease = " + disease +
                ", contactNo = '" + contactNo + '\'' +
                '}');
    }
}

public class CaseStudy {
    public static void main(String[] args) {
        Patient patient=new Patient("P201","Sneha Patil",28,"Fever","9876543210");
        patient.setContactNo("1234567890");
        patient.displayPatientDetails();
    }
}
