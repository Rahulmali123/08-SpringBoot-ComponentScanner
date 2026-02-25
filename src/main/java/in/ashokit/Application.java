package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

import com.wallmart.dao.ReportDao;



@SpringBootApplication
@ComponentScan(basePackages = {"com.wallmart","in.ashokit"})

public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	
	/*
	 * @Bean public AppSecurity createInstance() { AppSecurity as=new AppSecurity();
	 * 
	 * return as; }
	 */
	
	@Bean
	public ReportDao dao()
	{
		ReportDao reportDao=new ReportDao();
		return reportDao;
	}

}
