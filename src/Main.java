import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        ArrayList<Employee> list = new ArrayList<>();

        //'add(Employee, java.lang.Object[], int)' has private access in 'java.util.ArrayList'
       //list.add(1 , "Omar" , 500)


        list.add(new Employee(1 , "Omar" , 250));
        list.add(new Employee(2 , "Ibrahim" , 900));
        list.add(new Employee(3 , "Ali" , 770));
        list.add(new Employee(4 , "Samer" , 400));
        list.add(new Employee(5 , "Sara" , 660));

        int choice =-1;
        do {
            drawMenu();
            choice = input.nextInt();
            switch (choice){
                case 1:
                    System.out.println("------Add A New Employee------");
                    addNewEmployee(list);
                    printAllEmployee(list);
                    break;

                case 2:
                    System.out.println("------Print All Employee------");
                        printAllEmployee(list);
                    break;

                case 3:
                    System.out.println("------Delete An Employee------");
                    System.out.println("Enter index to delete:");
                    int index = input.nextInt();
                      deleteEmployee(list,index);
                      printAllEmployee(list);
                    break;

                case 4:
                    System.out.println("------Search For An Employee by Number------");
                    System.out.println("Enter index To Search :");
                    int n = input.nextInt();
                        boolean found =searchEmployee (list, n);
                        if(!found){
                            System.out.println("Employee Not Found");
                        }
                        break;

                case 5:
                    System.out.println("------ Max Salary An Employee ------");
                    Employee maxEmp = findMaxSalary(list);

                    if(maxEmp != null){
                        Employee.printTableHeader();
                        maxEmp.printEmployeeAsFormattedRow();
                    }

                    break;

                case 6:
                    System.out.println("------Sort All Employee by Name------");
                        sortEmployee(list);
                    break;

                case 0:
                    System.out.println("------Exit The Program!!------");

                    break;
            }
        }while (choice!=0);



    }
    public static void addNewEmployee(ArrayList<Employee> list){
        Employee emp = new Employee();
        System.out.println("Please Enter The Number Employee");
        emp.setNumber(input.nextInt());
        System.out.println("Please Enter The Name Employee");
        emp.setName(input.next());
        System.out.println("Please Enter The Salary Employee");
        emp.setSalary(input.nextDouble());

        list.add(emp);
    }
    public static void printAllEmployee(ArrayList<Employee> list){
        Employee.printTableHeader();
        for (int i = 0; i < list.size(); i++) {
            list.get(i).printEmployeeAsFormattedRow();
        }
    }
    public static void deleteEmployee(ArrayList<Employee> list, int index){
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNumber() == index){
                list.remove(i);
                System.out.println("Employee Number = " + index + " is deleted");
                break;
            }
        }
    }

    public static boolean searchEmployee(ArrayList<Employee> list, int number){
        for (int i = 0; i < list.size(); i++) {
            if(list.get(i).getNumber() == number){
                Employee.printTableHeader();
                list.get(i).printEmployeeAsFormattedRow();
                return true;
            }
        }
        return false;
    }

    public static Employee findMaxSalary(ArrayList<Employee> list){

        if (list.isEmpty()){
            return null;
        }
        Employee max = list.get(0);
        for (int i = 1; i < list.size(); i++) {

            if(list.get(i).getNetSalary() > max.getNetSalary()){
                max = list.get(i);
            }
        }
        return max;
    }

    public static void sortEmployee(ArrayList<Employee> list){
        for (int i = 0; i < list.size(); i++) {
            for (int j = i+1; j < list.size(); j++) {
                if(list.get(j).getName().compareToIgnoreCase(list.get(i).getName()) < 0){
                    Employee temp = list.get(i);
                    list.set(i , list.get(j));
                    list.set(j , temp);
                }
            }
        }
    }
    public static void drawMenu(){
        System.out.println("1 Add A New Employee");
        System.out.println("2 Print All Employee");
        System.out.println("3 Delete An Employee");
        System.out.println("4 Search For An Employee");
        System.out.println("5 Print The Max Salary Of The Employee");
        System.out.println("6 Sort All Employee by Name");
        System.out.println("Enter The Choice Number please :");
    }
}