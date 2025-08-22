package com.example.springaimcpserverdemo;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.springaimcpserverdemo.service.MCPToolProviderService;

@SpringBootApplication
public class SpringaimcpserverdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringaimcpserverdemoApplication.class, args);
	}

	@Bean
	public ToolCallbackProvider mcpTools(MCPToolProviderService toolProviderService) {
		return  MethodToolCallbackProvider.builder().toolObjects(toolProviderService).build();
	}
}
