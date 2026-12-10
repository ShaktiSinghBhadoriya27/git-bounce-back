package com.bounce_back;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("person")
public class Person {


    Animal animal;
    @Autowired
    public Person(@Qualifier("zebra") Animal animal)
    {
        this.animal =animal;
        System.out.println("Parametrised Constructor called: Person");
        System.out.println("Injecting animal object/bean into Person using constructor based DI");
    }
    public void animalSound()
    {
        System.out.println("Person will show, How animal sounds looks like!!!");
        animal.voiceOfAnimal();
    }
}
