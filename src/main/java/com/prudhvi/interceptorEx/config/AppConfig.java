package com.prudhvi.interceptorEx.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;

import com.prudhvi.interceptorEx.controller.RequestInterceptor;

@Configuration
public class AppConfig extends WebMvcConfigurationSupport{
	
	private RequestInterceptor interceptor;
	
	//instead of this constructor injection , we can also use @Autowired
	public AppConfig(RequestInterceptor interceptor) {
		this.interceptor=interceptor;
	}
	
	@Override
	protected void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(interceptor);
		super.addInterceptors(registry);
	}
}
