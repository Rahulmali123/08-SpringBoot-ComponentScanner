package com.wallmart.dao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


/*@Component
@Repository */
@Configuration
public class WallDao 
{

	public WallDao() 
	{
		System.out.println("WallDao :: Constructor");
	}

	@Bean
	public WallDao wd() 
	{
		WallDao wallDao=new WallDao();
		return wallDao;
	}
	
	

}
