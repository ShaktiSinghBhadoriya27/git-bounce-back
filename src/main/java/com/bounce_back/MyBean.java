package com.bounce_back;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;


public class MyBean {
    @Autowired
    TestingScopeOfBean testingScopeOfBean;

    public MyBean()
    {
        System.out.println("Default Constructor called: MyBean");
    }
    public void testMyBean()
    {
        System.out.println("testing my bean....");
        testingScopeOfBean.testScopeOfBean();
    }
}
