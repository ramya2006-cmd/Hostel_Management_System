import java.util.*;
import java.util.Scanner;

class Hostel {
    private String Hostel_name;
    private final int Hostel_id;
    private String location;
    
    void displayDetails(){
        System.out.println("Hostel Id: " + Hostel_id);
        System.out.println("Hostel Name: " + Hostel_name);
        System.out.println("Location: " + location);
    }
     
    Hostel (String Hostel_name,final int Hostel_id,String location){
        this.Hostel_name = Hostel_name;
        this.Hostel_id = Hostel_id;
        this.location = location;
    }
    
    public final int getHostel_id(){
        return Hostel_id;
    }
    
    public String getHostel_name(){
        return Hostel_name;
    }
    
    public void setHostel_name(String Hostel_name){
        this.Hostel_name = Hostel_name;
    }
    
     public String getLocation(){
        return location;
    }
    
    public void setLocation(String location){
        this.location = location;
    }
   
    
}
    
class Warden {
    private String name;
    private int id;
    private String gender;
    private String ph_no;
    
    private Hostel hostel;
    
    Warden(String name,int id,String gender,String ph_no){
        this.name = name;
        this.id = id;
        this.gender = gender;
        this.ph_no = ph_no;
    }
    public void setHostel (Hostel hostel){
        this.hostel = hostel;
    }
    void displayDetails(){
        System.out.println("Warden Id: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Ph_no: " + ph_no);
        
    }
  
     public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
      public String getPh_no(){
        return ph_no;
    }
    
    public void setPh_no(String ph_no){
        this.ph_no = ph_no;
    }
     public int getId(){
        return id;
    }
     public String getGender(){
        return gender;
    }
}
 class Room{
     private int room_No;
     private String room_Type;
     private int capacity;
     private Hostel hostel;
     
     public void setHostel (Hostel hostel){
        this.hostel = hostel;
    }
    
    void displayDetails(){
        System.out.println("Room No: " + room_No);
        System.out.println("Room Type: " + room_Type);
        System.out.println("Capacity: " + capacity);
       
        
    }
     
     
    Room(int room_No,String room_Type,int capacity){
        this.room_No = room_No;
        this.room_Type = room_Type;
        this.capacity = capacity;
    }
     public int getRoom_no(){
        return room_No;
    }
     public String getRoom_Type(){
        return room_Type;
    }
    
    public void setRoom_type(String room_Type){
        this.room_Type = room_Type;
    }
     public int getCapacity(){
        return capacity;
    }
 }
 class Student {
     private String Stu_name;
     private int id;
     private String dept;
     private String ph_no;
    
    private Room room;    
    private Warden warden;
     
    Student(String Stu_name, int id,String dept,String ph_no){
        this.Stu_name = Stu_name;
        this.id = id;
        this.dept = dept;
        this.ph_no = ph_no;
    }
    public void setRoom (Room room){
        this.room = room;
    }
     public void setWarden (Warden warden){
        this.warden =  warden;
    }
    void displayDetails(){
        System.out.println("Name: " + Stu_name);
        System.out.println("Id: " + id);
        System.out.println("Dept: " + dept);
        System.out.println("Ph_no: " + ph_no);
    }
    public int getId(){
        return id;
    }
    
    public void setId(int id){
        this.id = id;
    }
    public String getDept(){
        return dept;
    }
    
    public void setDept(String dept){
        this.dept= dept;
    }
    public String getName(){
        return Stu_name;
    }
    
    public void setStu_Name(String Stu_name){
        this.Stu_name= Stu_name;
   }
    public String getPh_no(){
        return ph_no;
    }
    public void setPh_no(String ph_no){
        this.ph_no = ph_no;
    }
 }
  class Fees {
      private int feeId;
      private double amount;
      private String paymentMode;
      
      private Student student;
      
      
    Fees(int feeId,double amount,String paymentMode){
        this.feeId = feeId;
        this.amount = amount;
        this.paymentMode = paymentMode;
    }
    void displayDetails(){
        System.out.println("Fees Id: " + feeId);
        System.out.println("Amount: " + amount);
        System.out.println("Payment Mode: " + paymentMode);
        
    }
    public int getFeesId(){
        return feeId;
    }
     public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }
    public String getPaymentMode(){
        return paymentMode;
    }
    public void setPaymentMode(String paymentMode){
        this.paymentMode = paymentMode;
    }
  }
    
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Hostel h1 = new Hostel("ABC Hostel",1,"Chennai");
        Hostel h2 = new Hostel("Nehru Hostel",2,"Trichy");
        Warden w1 = new Warden("Ramesh",101,"Male","9923802800");
        Warden w2 = new Warden("Sheela",102,"Female","9234526890");
        Room r1 = new Room(101,"AC",2);
        Room r2 = new Room(102,"Non-AC",3);
        Student s1 = new Student("Ramya",1,"EEE","834639262");
        Student s2 = new Student("Sowmiya",2,"CSE","7684725482");
        Student s3 = new Student("Ajay",3,"AIDS","85972757563");
        Fees f1 = new Fees(301,50000.0,"Online");
        Fees f2 = new Fees(302,70000.0,"Cash");

        s1.setRoom(r1); s1.setWarden(w1);
        s2.setRoom(r1); s2.setWarden(w1);
        s3.setRoom(r2); s3.setWarden(w2);
        w1.setHostel(h1);
        w2.setHostel(h2);

        int choice;
        do {
            System.out.println("\n== Hostel Management System ==");
            System.out.println("1. Display Hostel");
            System.out.println("2. Display Warden");
            System.out.println("3. Display Room");
            System.out.println("4. Display Student");
            System.out.println("5. Display Fees");
            System.out.println("6. Update Department");
            System.out.println("7. Update Hostel Name");
            System.out.println("8. Update Fees Amount");
            System.out.println("9. Update Student Name");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice){
                case 1:
                    h1.displayDetails();
                    h2.displayDetails();
                    break;
                case 2:
                    w1.displayDetails();
                    w2.displayDetails();
                    break;
                case 3:
                    System.out.println("=== Room 1 ===");
                    r1.displayDetails();
                    System.out.println("=== Room 2 ===");
                    r2.displayDetails();
                    break;
                case 4:
                    System.out.println("=== Student 1 ===");
                    s1.displayDetails();
                    System.out.println("=== Student 2 ===");
                    s2.displayDetails();
                    System.out.println("=== Student 3 ===");
                    s3.displayDetails();
                    break;
                case 5:
                    System.out.println("=== Fees 1 ===");
                    f1.displayDetails();
                    System.out.println("=== Fees 2 ===");
                    f2.displayDetails();
                    break;
                case 6:
                    System.out.print("Enter New Dept: ");
                    s1.setDept(sc.next());
                    System.out.println("Dept Updated: " + s1.getDept());
                    break;
                case 7:
                    System.out.print("Enter New Hostel Name: ");
                    h1.setHostel_name(sc.next());
                    System.out.println("Hostel Updated: " + h1.getHostel_name());
                    break;
                case 8:
                    System.out.print("Enter New Amount: ");
                    f1.setAmount(sc.nextDouble());
                    System.out.println("Fees Updated: " + f1.getAmount());
                    break;
                case 9:
                    System.out.print("Enter New Student Name: ");
                    s3.setStu_Name(sc.next());
                    System.out.println("Name Updated: " + s3.getName());
                    break;
                case 0:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while(choice != 0);
        sc.close();
    }
}