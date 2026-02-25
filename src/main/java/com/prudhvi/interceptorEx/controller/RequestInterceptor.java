package com.prudhvi.interceptorEx.controller;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class RequestInterceptor implements HandlerInterceptor{
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		System.out.println("preHandle method called");
		request.setAttribute("startTime", System.currentTimeMillis());
		if("prudhvi".equals(request.getParameter("clientId"))) {
			return true;
		}
		response.getWriter().write("invalid request");
		return false;
	}
	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable ModelAndView modelAndView) throws Exception {
		System.out.println("postHandle method called");
		long endTime= System.currentTimeMillis();
		long startTime=(long) request.getAttribute("startTime");
		System.out.println("Time taken to process the request "+request.getRequestURL()+" : "+(endTime-startTime));
		HandlerInterceptor.super.postHandle(request, response, handler, modelAndView);
	}
}
