package com.test.everyday.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class FolerPathConfig implements WebMvcConfigurer {

//	 @Value("${file.upload-dir}")
//	    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry)   // folder ka path manage,search
    {     
    	// kindly check these folders, when you read the resources
        registry.addResourceHandler("/empPic/**")            // manage empPic along with its subfolder
                .addResourceLocations("file:empPic/");      // file system architecture me ye folder hai

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:uploads/");
        
//        registry.addResourceHandler("/uploadFiles/**")
//        .addResourceLocations("file:"+uploadDir+"/");


       
    }
}