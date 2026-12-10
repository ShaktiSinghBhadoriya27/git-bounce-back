package com.bounce_back;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("dog")
public class Dog implements Animal{

    public Dog()
    {
        System.out.println("Default Constructor called: Dog");
    }
    @Override
    public void voiceOfAnimal() {
        System.out.println("Dog barks!!!");
    }
}
