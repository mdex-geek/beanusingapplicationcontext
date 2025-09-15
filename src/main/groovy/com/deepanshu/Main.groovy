package com.deepanshu

import com.deepanshu.bean.UserConfig
import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.ApplicationContext
import org.springframework.context.support.ClassPathXmlApplicationContext

@SpringBootApplication
class App{

    static void main(String[] args) {
        SpringApplication.run(App.class,args);
        // Load the Spring container from the XML file
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Retrieve beans from the container
        UserConfig config =(UserConfig)  context.getBean("userConfigBean");

    }

}
