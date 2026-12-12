public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee();

        employee.setFirstName("Emma");
        employee.setLastName("Wilson");
        employee.setSalary(350000.0);

        System.out.println(employee.getId());
        System.out.println(employee.getFirstName());
        System.out.println(employee.getLastName());
        System.out.println(employee.getSalary());

        System.out.println(employee);
    }
}
