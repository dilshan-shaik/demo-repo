package college;
import college.*;
public class Student extends Person{
private String Name;
private int age;
private int rollno;
private String Branch;
public void setdetails(String Name,int age,int rollno,String Branch){
super.setdetails(Name,age);
this.rollno=rollno;
this.Branch=Branch;
}
public void display(){
super.display();
System.out.println("RollNO:"+rollno+"Branch"+Branch);
}
}

