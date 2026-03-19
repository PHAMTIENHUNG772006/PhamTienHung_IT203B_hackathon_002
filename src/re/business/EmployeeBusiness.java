package re.business;

import re.entity.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class EmployeeBusiness {
     List<Employee> list = new ArrayList<>();
     public static EmployeeBusiness instance;

    public static EmployeeBusiness getInstance() {
        if (instance == null) {
            instance = new EmployeeBusiness();
        }
        return instance;
    }

    public EmployeeBusiness() {

    }


    public void displayAll(){
        if (list.isEmpty()){
            System.out.println("Danh sách rỗng ");
            return;
        }

        System.out.println("Danh sách nhân viên ");
        list.stream().forEach(employee -> System.out.println(employee.displayData()));
    }

    public void addEmployee(Employee employee){
        if (employee == null){
            System.out.println("Nhân viên này không tồn tại");
            return;
        }
       list.add(employee);
    }


    public void updateEmployeeByID(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhập id nhân viên cập nhật : ");
        String idEmp = scanner.nextLine();
        System.out.println("""
                1. cập nhật name
                2. cập nhật age
                3. cập nhật salary
              
                """);
        System.out.println("Nhập loại cập nhật : ");
        int choice = Integer.parseInt(scanner.nextLine());
        if (idEmp.isEmpty() || choice > 3 && choice < 1){
            System.out.println("Sai điều kiện");
        }else {
            updateEmployee(choice,idEmp);
        }
    }


    public void updateEmployee(int choice, String id){
        Scanner scanner = new Scanner(System.in);
        Employee employeeFind = findEployeeById(id);

        switch (choice){
            case 1 :
                System.out.println(" Nhập name mới vào : ");
                String name = scanner.nextLine();
                employeeFind.setEmpName(name);
                break;
            case 2 :
                System.out.println(" Nhập age mới vào : ");
                int age = Integer.parseInt(scanner.nextLine());
                employeeFind.setAge(age);
                break;
            case 3 :
                System.out.println(" Nhập salary mới vào : ");
                double salary = Double.parseDouble(scanner.nextLine());
                employeeFind.setSalary(salary);
                break;
        }
    }


    public void deleteEmployee(String id){
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getEmpId().equals(id)){
               list.remove(i);
                System.out.println("Xóa thành công");
                return;
            }
        }
        System.out.println("Không tìm thấy nhân viên ");
    }


    public void sortEployee(){
        list.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).forEach(employee -> System.out.println(employee.displayData()));
        System.out.println("Đã sắp xếp");
    }


    public void filterEployee(){
        if (list.isEmpty()){
            System.out.println("Danh sách rỗng ");
            return;
        }

        System.out.println("Danh sách nhân viên xuất sắc");
        list.stream().filter(employee -> employee.getSalary() > 15000000).forEach(employee -> System.out.println(employee.displayData()));
    }

    public void findEployeeByName(String name){
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getEmpName().toLowerCase().contains(name.trim().toLowerCase())){
                System.out.println("Thông tin nhân viên tìm thấy");
                System.out.println(list.get(i).displayData());
                return;
            }
        }
        System.out.println("Không tìm thấy nhân viên ");
    }

    public Employee findEployeeById(String id){
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getEmpId().trim().toLowerCase().equals(id.trim().toLowerCase())){
              return  list.get(i);
            }
        }
        return null;
    }


}


























