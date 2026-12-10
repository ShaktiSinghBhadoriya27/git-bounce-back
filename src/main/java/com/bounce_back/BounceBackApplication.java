package com.bounce_back;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class BounceBackApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BounceBackApplication.class, args);
//        Animal animal = new Dog();
//        Animal animal = new Cat();
//        Person p = new Person(animal);
   /*     Person p = context.getBean("person",Person.class);
        p.animalSound();
        System.out.println("***************Calling from IoC container**************");
        Animal cat = context.getBean("cat", Animal.class);
        cat.voiceOfAnimal();

        Animal dog = context.getBean("dog", Animal.class);
        dog.voiceOfAnimal();*/
        MyBean myBean = context.getBean("myBean1",MyBean.class);
        myBean.testMyBean();
        System.out.println("HashCode>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>"+myBean);

        MyBean myBean2 = context.getBean("myBean2", MyBean.class);
        System.out.println("Hashcode: >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>"+myBean2);

    }

}
