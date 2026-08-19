package org.example;

import org.example.entity.Department;
import org.example.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        // Build the SessionFactory
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Department.class)
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        // Create a Session
        Session session = factory.openSession();

        try {
            // 1. Create the objects
            Department engineeringDept = new Department("Engineering");

            Department hrDept = new Department("Human Resources");


            Employee emp1 = new Employee("Jane", "Doe");
            Employee emp2 = new Employee("John", "Smith");
            Employee emp3 = new Employee("Jerry", "S");
            // 2. Associate the objects

            engineeringDept.addEmployee(emp1);
            hrDept.addEmployee(emp2);
            engineeringDept.addEmployee(emp3);

            // 3. Start a transaction
            session.beginTransaction(); //all or nothing operation

            // 4. Save the department
            // NOTE: Because of CascadeType.ALL, saving the Department
            // will automatically save emp1 and emp2!
            System.out.println("Saving department and associated employees...");

            int employeeId = 1;
            Employee tempEmployee = session.find(Employee.class, employeeId);
            if (tempEmployee != null) {
                System.out.println("Deleting employee: " + tempEmployee.getFirstName());
                session.remove(tempEmployee);
            } else {
                System.out.println("Could not find employee with ID: " + employeeId);
            }

            session.persist(engineeringDept);
            session.persist(hrDept);



            // 5. Commit the transaction
            session.getTransaction().commit();
            System.out.println("Done!");

        } finally {
            session.close();
            factory.close();
        }
    }
}