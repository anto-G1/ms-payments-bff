package cl.gamehost;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsPaymentsBffApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsPaymentsBffApplication.class, args);
	}
}