package com.bounce_back;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("zebra")
public class Zebra implements Animal{

    public Zebra()
    {
        System.out.println("Default Constructor called: Zebra");
    }
    @Override
    public void voiceOfAnimal()
    {
        System.out.println("Zebra Bray!!!");
    }
}
