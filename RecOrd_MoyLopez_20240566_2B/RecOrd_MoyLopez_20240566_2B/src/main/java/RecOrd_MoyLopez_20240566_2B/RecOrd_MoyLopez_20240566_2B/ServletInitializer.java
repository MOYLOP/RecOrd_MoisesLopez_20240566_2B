package RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(RecOrdMoyLopez202405662BApplication.class);
	}

}
