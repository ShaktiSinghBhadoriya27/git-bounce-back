package com.bounce_back;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("cat")
public class Cat implements Animal{

    public Cat()
    {
        System.out.println("Default Constructor called: Cat");
    }
    @Override
    public void voiceOfAnimal()
    {
        System.out.println("Cat Meow!!!");
	System.out.println("Testing github branch concepts...");
    }
}
