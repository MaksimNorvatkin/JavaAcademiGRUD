package org.example;

import java.sql.*;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Repository repository = new Repository();
        System.out.println("Создание БД Student для тестирования");
        try {
            String url = "jdbc:mysql://localhost:3306/Java522";
            String user = "root";
            String password = "81234567";
            try (Connection connection = DriverManager.getConnection(url, user, password)) {
                Statement statement = connection.createStatement();
                String sqlQuery = "CREATE TABLE Student(id INT PRIMARY KEY AUTO_INCREMENT, Name NVArchar(50),Age INT,groupName NVArchar(50))";
                statement.executeUpdate(sqlQuery);
                System.out.println("БД Student добавлена");
            }
        } catch (Exception e) {
            System.out.println("БД Student уже добавлена");
        }
        boolean flag = true;
        while (flag) {
            System.out.println();
            System.out.println("Меню ректора МГУ:\n" +
                    "1. Показать всех студентов\n" +
                    "2. Найти студента по ID\n" +
                    "3. Добавить нового студента по ID\n" +
                    "4. Обновить данные студента по ID\n" +
                    "5. Удалить студента по ID\n" +
                    "6. Удалить ВСЕХ студентов\n" +
                    "0. Выход");

            Scanner scanner = new Scanner(System.in);
            System.out.println();
            System.out.println("Введите пункт меню: ");
            int numberMenu = scanner.nextInt();
            scanner.nextLine();

            switch (numberMenu) {
                case 1:
                    System.out.println("Список всех студентов:");
                    List<Student> students = Repository.getAllStudents();
                    if (students.size()==0){
                        System.out.println("Список студентов пуст");
                    } else {
                        System.out.println(students);
                    }
                    break;
                case 2:
                    System.out.println("Введите ID студента для поиска: ");
                    int idGet = scanner.nextInt();
                    Student studentGet = Repository.getStudentById(idGet);
                    System.out.println(studentGet);
                    break;
                case 3:
                    System.out.println("Добавить нового студента");
                    System.out.println("Введите имя: ");
                    String name = scanner.nextLine();
                    System.out.println("Введите возраст: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите название группы: ");
                    String groupName = scanner.nextLine();
                    Student student = new Student(name, age, groupName);
                    Repository.createStudent(student);
                    break;

                case 4:
                    System.out.println("Введите ID студента для апдейта; ");
                    int idUpdate = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите новое имя студента: ");
                    String nameUpdate = scanner.nextLine();
                    System.out.println("Введите новый возраст студента; ");
                    int ageUpdate = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Введите новую группу: ");
                    String groupNameUpdate = scanner.nextLine();
                    Repository.updateStudent(idUpdate, nameUpdate,ageUpdate, groupNameUpdate);
                    break;

                case 5:
                    System.out.println("Введите Id студента для даления: ");
                    int idDel = scanner.nextInt();
                    Repository.deleteStudentById(idDel);
                    break;

                case 6:
                    Repository.deleteAllStudent();
                    break;

                case 0:
                System.out.println("Выход");
                scanner.close();
                flag = false;
                break;
            }
        }

    }

}



//                String sqlQuery = "INSERT INTO Person(id, Name, Surname) VALUES (1, 'Maksim', 'Norvatkin'),(2, 'SerGAY', 'Elschin')";
//                int insertRows = statement.executeUpdate(sqlQuery);
//                System.out.println(insertRows + " строк добавлено");
//                String sqlQuery = "UPDATE  Person set name ='Goat' where id=1";
//                int insertRows = statement.executeUpdate(sqlQuery);
//                System.out.println(insertRows + " строк изменино");
//                String sqlQuery = "DELETE from Person where id >1";
//                int insertRows = statement.executeUpdate(sqlQuery);
//                System.out.println(insertRows + " строк удалено");
//                String sqlQuery = "DROP TABLE Person";
//                statement.executeUpdate(sqlQuery);
//                int id = 3;
//                String name = "ывсв";
//                String surname = "сывс";
//                String sqlQuery = "INSERT INTO Person(id, Name, Surname) VALUES(?,?,?) ";
//                PreparedStatement statement = connection.prepareStatement(sqlQuery);
//                statement.setInt(1, id);
//                statement.setString(2, name);
//                statement.setString(3, surname);
//                int insertRows = statement.executeUpdate();
//                System.out.println(insertRows + " строк добавлено");


//                String SQL = "SELECT * FROM Person";
//                Statement statement = connection.createStatement();
//                ResultSet resultSet = statement.executeQuery(SQL);
//                while (resultSet.next()) {
//                    int id = resultSet.getInt("id");
//                    String name = resultSet.getString("Name");
//                    String surname = resultSet.getString("Surname");
//                    System.out.println(id + " " + name + " " + surname);
//                }
