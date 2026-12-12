package shubhamgaur.dev.mydukaan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyDukaanApplication {

	public static void main(String[] args) throws Exception {
		SpringApplication.run(MyDukaanApplication.class, args);
		System.out.println("Listening on port 8080");
	}

}



