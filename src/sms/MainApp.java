package sms;

import java.util.List;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAOImpl();

        while (true) {

            System.out.println("\n==== = Student Management System ====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View Student By ID");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    dao.addStudent(new Student(id, name, email, course));
                    break;

                case 2:
                    System.out.print("Enter ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String uname = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String uemail = sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String ucourse = sc.nextLine();

                    dao.updateStudent(new Student(uid, uname, uemail, ucourse));
                    break;

                case 3:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();
                    dao.deleteStudent(did);
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    Student s = dao.getStudentById(sid);

                    if (s != null) {
                        System.out.println(s.getId() + " " +
                                s.getName() + " " +
                                s.getEmail() + " " +
                                s.getCourse());
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 5:
                    List<Student> students = dao.getAllStudents();
                    for (Student stu : students) {
                        System.out.println(stu.getId() + " " +
                                stu.getName() + " " +
                                stu.getEmail() + " " +
                                stu.getCourse());
                    }
                    break;

                case 6:
                    System.exit(0);
            }
        }

	}

}
