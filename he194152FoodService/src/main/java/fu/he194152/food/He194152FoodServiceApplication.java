package fu.he194152.food;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class He194152FoodServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(He194152FoodServiceApplication.class, args);
	}

}
