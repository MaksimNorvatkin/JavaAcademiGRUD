package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class Repository {

        static String url = "jdbc:mysql://localhost:3306/Java522";
        static String user = "root";
        static String password = "81234567";

        public static void createStudent (Student student){
            try (Connection connection = DriverManager.getConnection(url, user, password)){
                String sqlQuery = "INSERT INTO Student(name, age, groupName) VALUES (?, ?, ?)";
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
                    preparedStatement.setString(1, student.getName());
                    preparedStatement.setInt(2, student.getAge());
                    preparedStatement.setString(3, student.getGroupName());
                    preparedStatement.executeUpdate();
                    System.out.println("Студент добавлен");
                }
            } catch (Exception e) {
                System.out.println("Ошибка добавления");
            }
        }
        public static List<Student> getAllStudents(){
            List<Student> students = new ArrayList<>();
            try (Connection connection = DriverManager.getConnection(url, user, password)){
                String sqlQuery = "SELECT * FROM Student";
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
                    ResultSet resultSet = preparedStatement.executeQuery();
                    while (resultSet.next()) {
                        Student student = new Student(
                                resultSet.getInt("id"),
                                resultSet.getString("name"),
                                resultSet.getInt("age"),
                                resultSet.getString("groupName"));
                        students.add(student);
                    }

                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return students;
        }

        public static void deleteAllStudent(){
            try (Connection connection = DriverManager.getConnection(url, user, password)){
                String sqlQuery = "DELETE FROM Student";
                try(PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
                    preparedStatement.executeUpdate();
                    System.out.println("Все студенты удалены");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        public static void deleteStudentById (int idDel){
            try (Connection connection = DriverManager.getConnection(url, user, password)){
                String sqlQuery = "DELETE FROM Student where id = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
                    preparedStatement.setInt(1, idDel);
                    preparedStatement.executeUpdate();
                    System.out.println("Студент с ID = " + idDel+ " удален!");
                }
            } catch (Exception e) {
                System.out.println("Ошибка удаления");
            }
        }

        public static void updateStudent(int idUpdate, String nameUpdate, int ageUpdate, String groupNameUpdate){
            try (Connection connection = DriverManager.getConnection(url, user, password)){
                String sqlQuery = "UPDATE Student SET name=?, age = ?, groupName = ? where id = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
                    preparedStatement.setString(1, nameUpdate);
                    preparedStatement.setInt(2, ageUpdate);
                    preparedStatement.setString(3, groupNameUpdate);
                    preparedStatement.setInt(4, idUpdate);
                    preparedStatement.executeUpdate();
                    System.out.println("Данные студента обновлены");
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        public static Student getStudentById(int idGet){
            Student studentGet = null;
            try (Connection connection = DriverManager.getConnection(url, user, password)){
                String sqlQuery = "SELECT * FROM Student WHERE id =?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(sqlQuery)) {
                    preparedStatement.setInt(1, idGet);
                    ResultSet resultSet = preparedStatement.executeQuery();
                    while (resultSet.next()) {
                         studentGet = new Student(
                                resultSet.getInt("id"),
                                resultSet.getString("name"),
                                resultSet.getInt("age"),
                                resultSet.getString("groupName"));
                        System.out.println("Студент найден!");
                    }
                }
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            return studentGet;
        }



}

