package com.gaei.bank.app;

import com.gaei.bank.app.config.RequestCachingFilter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:application-${spring.profiles.active}.properties")
public class Application {

    public static void main(String[] args) {
        String activeProfile = System.getProperty("spring.profiles.active", "dev");
        System.setProperty("logging.file.path", "logs/" + activeProfile + ".log");
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public FilterRegistrationBean<RequestCachingFilter> loggingFilter(){
        FilterRegistrationBean<RequestCachingFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new RequestCachingFilter());
        registrationBean.addUrlPatterns("/*");
        return registrationBean;
    }

}
