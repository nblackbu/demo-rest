package com.example.demo_rest.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
public class LoggingFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request; // -> перехват запроса

        HttpServletResponse httpResponse = (HttpServletResponse) response; // -> перехват ответа

        String uri = httpRequest.getRequestURI();

        if (!uri.startsWith("/api/users")) {
            chain.doFilter(request, response);
            return;
        }

        ContentCachingResponseWrapper wrappedResponse =
                new ContentCachingResponseWrapper(httpResponse);

        String method = httpRequest.getMethod();


        // логирование данных запроса 
        System.out.println("HTTP Method: " + method);
        System.out.println("Request URI: " + uri);
        System.out.println("Request Content-Type: " + httpRequest.getContentType());

        long startTime = System.currentTimeMillis();

        chain.doFilter(request, wrappedResponse);

        long duration = System.currentTimeMillis() - startTime;

        String responseBody = new String(
                wrappedResponse.getContentAsByteArray(),
                StandardCharsets.UTF_8
        );

        // логирование данных запроса ->
        System.out.println("Response Status: " + wrappedResponse.getStatus());
        System.out.println("Response Content-Type: " + wrappedResponse.getContentType());
        System.out.println("Response body: " + responseBody);
        System.out.println("Request duration: " + duration + " ms");
        System.out.println("---");

        wrappedResponse.copyBodyToResponse();
    }
}
