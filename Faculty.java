package college;
import college.*;
public class Faculty extends Person{
 private String Name,department;
 private int age,empid;
private  double Basicpay;
public void setdetails(String Name,int age,int empid,double Basicpay,String department){
super.setdetails(Name,age);
this.empid=empid;
this.Basicpay=Basicpay;
this.department=department;
}
public void display(){
super.display();
System.out.println("Emp id:"+empid+"Bsic PAy:"+Basicpay+"Department"+department);
}
}