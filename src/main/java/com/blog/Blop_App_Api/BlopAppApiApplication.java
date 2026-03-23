package com.blog.Blop_App_Api;

import com.blog.Blop_App_Api.entity.Post;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BlopAppApiApplication {
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
	public static void main(String[] args) {

        SpringApplication.run(BlopAppApiApplication.class, args);

	}

}
