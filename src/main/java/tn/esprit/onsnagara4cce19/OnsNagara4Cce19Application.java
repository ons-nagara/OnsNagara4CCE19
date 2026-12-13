package tn.esprit.onsnagara4cce19;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableAspectJAutoProxy
public class OnsNagara4Cce19Application {

    public static void main(String[] args) {
        SpringApplication.run(OnsNagara4Cce19Application.class, args);
    }

}