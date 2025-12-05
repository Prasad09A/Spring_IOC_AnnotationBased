package com.example.Main;

import com.example.config.SpringConfigFile;
import com.example.ioc.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotationUsingJavaConfigFile {
    public static void main(String[] args) {
        ApplicationContext context2= new AnnotationConfigApplicationContext(SpringConfigFile.class);

        Student std2= (Student) context2.getBean("student");
        std2.display();
    }
}
