package re.presentation;


import re.business.EmployeeBusiness;
import re.entity.Employee;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        EmployeeBusiness business = EmployeeBusiness.getInstance();
        do {
            System.out.println("=============== Quản lý nhân viên ========================");
            System.out.println("1. Hiển thị danh sách nhân viên ");
            System.out.println("2. Thêm mới nhân viên ");
            System.out.println("3. Cập nhật nhân viên theo mã ");
            System.out.println("4. Xóa nhân viên theo mã ");
            System.out.println("5. Tìm kiếm nhân viên theo tên ");
            System.out.println("6. Lọc nhân viên xuất sắc ");
            System.out.println("7. Sắp xếp nhân viên giảm dần theo lương ");
            System.out.println("8. Thoát ");
            System.out.println("Mời nhập lựa chọn");
          try {
              choice = Integer.parseInt(scanner.nextLine());
          }catch (NumberFormatException e){
              e.printStackTrace();
          }


            switch (choice) {
                case 1:
                    business.displayAll();
                    break;
                case 2:
                    Employee employee = new Employee();
                    String id = employee.inputData(scanner);

                    Employee employeeFind = business.findEployeeById(id);

                    if (employeeFind == null) {
                        business.addEmployee(employee);
                        System.out.println("Thêm thành công");
                    } else {
                        System.out.println("ID đã có trong hệ thống");
                    }
                    break;
                case 3: {
                 business.updateEmployeeByID();
                }
                break;
                case 4:
                    System.out.println("Nhập id nhân viên cần xóa : ");
                    String idEmp = scanner.nextLine();

                    if (idEmp.isEmpty()){
                        System.out.println("ID rỗng");
                    }else {
                        business.deleteEmployee(idEmp);
                    }
                    break;
                case 5:
                    System.out.println("Nhập name nhân viên cần tìm : ");
                    String name = scanner.nextLine();

                    if (name.isEmpty()){
                        System.out.println("ID rỗng");
                    }else {
                        business.findEployeeByName(name);
                    }
                    break;
                case 6:
                    business.filterEployee();
                    break;
                case 7:
                    business.sortEployee();
                    break;
                case 8:
                    System.out.println("Thoát thành công");
                    break;
                default:
                    System.out.println("Lỗi lựa chọn sai nhập lại");
                    break;
            }


        } while (choice != 8);
    }
}