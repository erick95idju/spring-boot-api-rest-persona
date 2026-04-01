package com.persona.ratelimiting;



import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;


@Component

public class RateLimitingFilter implements Filter{
	private final Map<String, AtomicInteger> requestCount = new ConcurrentHashMap<>();
	private final int MAX_REQUEST = 3;
	private final long TIME_WINDOW = 60000;
	private long windowStart = System.currentTimeMillis();
	
	
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
	        throws IOException, ServletException {

	    //String clientIP = ((HttpServletRequest) request).getRemoteAddr();
		String clientIP = ((HttpSerletResquest) request).getRemoteAddr();
	    long currentTime = System.currentTimeMillis();

	    if (currentTime - windowStart > TIME_WINDOW) {
	        windowStart = currentTime;
	        requestCount.clear();
	    }

	    requestCount.putIfAbsent(clientIP, new AtomicInteger());

	    int currentCount = requestCount.get(clientIP).incrementAndGet();

	    if (currentCount > MAX_REQUEST) {
	        ((HttpServletResponse) response).setStatus(429);
	        response.getWriter().write("DEMASIADAS SOLICITUDES INTENTE DE NUEVO EN 1 MINUTO...");
	        return;
	    }

	    chain.doFilter(request, response);
	}

}
