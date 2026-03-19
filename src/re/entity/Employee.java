package re.entity;

import java.util.Scanner;

public class Employee {
    private String empId;
    private String empName;
    private int age;
    private double salary;


    public Employee (){

    }


    public Employee(String empId, String empName, int age, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.age = age;
        this.salary = salary;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }



    public String inputData(Scanner sc){
        String id;
       do{
           System.out.println(" Nhập id vào : ");
           id = sc.nextLine();
           if (id == ""){
               System.out.println("thông tin không được để trống");

           }
           this.empId = id;
       }while (empId.isEmpty());

        do{
            System.out.println(" Nhập name vào : ");
            String empName = sc.nextLine();
            if (empName == ""){
                System.out.println("thông tin không được để trống");

            }
            this.empName = empName;
        }while (empName.isEmpty());


        do{
            System.out.println(" Nhập age vào : ");
            int age = Integer.parseInt(sc.nextLine());
            if (age < 18){
                System.out.println("tuổi nhỏ hơn 18 nhập lại");
            }
            this.age = age;
        }while (age < 18);
        do{
            System.out.println(" Nhập salary vào : ");
            double salary = Double.parseDouble(sc.nextLine());
            if (salary < 0){
                System.out.println("lương hơn 0 nhập lại");
            }
            this.salary = salary;
        }while (salary < 0);
        return id;
    }

    public String displayData() {
        return "Employee : " +
                " ID : " + empId +
                " | Name : " + empName +
                " | Age : " + age +
                " | Salary : " + salary ;
    }
}













