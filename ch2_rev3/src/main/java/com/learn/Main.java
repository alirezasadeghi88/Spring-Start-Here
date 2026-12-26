package com.learn;

import com.learn.config.ProjectConfig;
import com.learn.model.Parrot;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        Parrot p = new Parrot();
        var context =
                new AnnotationConfigApplicationContext(ProjectConfig.class);

        Parrot parrot = context.getBean(Parrot.class);

        System.out.println(parrot.getName());
    }
}
