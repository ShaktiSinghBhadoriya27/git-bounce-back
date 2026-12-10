package com.bounce_back;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ApplicationConfiguration {
    @Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
    @Bean(name="myBean1")
    public MyBean getMyBean()
    {
        return new MyBean();
    }

    @Bean(name="myBean2")
    public MyBean getBean2()
    {
        return new MyBean();
    }

}
