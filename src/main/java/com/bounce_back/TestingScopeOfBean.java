package com.bounce_back;

import org.springframework.stereotype.Component;

@Component
public class TestingScopeOfBean {
    public TestingScopeOfBean()
    {
        System.out.println("Testing Scope of Bean using hashcode: TestingScopeOfBean Constructor");
    }
    public void testScopeOfBean()
    {
        System.out.println("Test Scope of Bean: test method");
    }
}
