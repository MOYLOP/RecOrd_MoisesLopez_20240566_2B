package RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RecOrdMoyLopez202405662BApplication {

	public static void main(String[] args) {
		Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
		dotenv.entries().forEach(entry ->
				System.setProperty(entry.getKey(), entry.getValue())
		);
		SpringApplication.run(RecOrdMoyLopez202405662BApplication.class, args);
	}

}
