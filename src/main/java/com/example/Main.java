package com.example;

import com.example.entity.Task;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration()
                .configure().
                addAnnotatedClass(Task.class)
                .buildSessionFactory()){
            Scanner scanner = new Scanner(System.in);
            short num ;
            do{

                System.out.println("1. Создать задачу\n2.Показать все задачи\n3.Отметить задачу как выполненную(по ID)\n4.Выйти");
                num = scanner.nextShort();

                if(num == 1) {
                    System.out.println("Название:");
                    String title = scanner.next();
                    System.out.println("Описание:");
                    String description = scanner.next();

                    if (!title.isEmpty() && !description.isEmpty()){
                        try (Session session = factory.openSession()){
                            session.beginTransaction();
                            Task task = new Task();
                            task.setTitle(title);
                            task.setDescription(description);
                            session.persist(task);
                            session.getTransaction().commit();
                        }
                    }else {
                        System.out.println("pls enter correct answers");
                    }

                }else if (num == 2) {
                    try (Session session = factory.openSession()){
                        session.beginTransaction();
                        List<Task> task = session.createQuery("from Task", Task.class).getResultList();
                        session.getTransaction().commit();
                        task.forEach( a -> {
                            System.out.println("ID: " + a.getId());
                            System.out.println("Title: " + a.getTitle());
                            System.out.println("Description: " + a.getDescription());
                            System.out.println("Status:" + (a.isCompleted() ? "Completed" : "Not Completed"));
                        });
                    }
                }else if (num == 3) {
                    try (Session session = factory.openSession()){
                        System.out.println("Введи айди выполненного задания:");
                        Long num1 = scanner.nextLong();

                        session.beginTransaction();
                        Task task = session.find(Task.class, num1);
                        if (task != null){
                            task.setCompleted(true);
                            session.getTransaction().commit();

                        }

                    }
                }else {
                    System.out.println("pls enter correct answers");
                }
            }while (num != 4);

            scanner.close();

        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
