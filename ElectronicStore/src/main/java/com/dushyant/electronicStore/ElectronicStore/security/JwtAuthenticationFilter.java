package com.dushyant.electronicStore.ElectronicStore.security;

import com.dushyant.electronicStore.ElectronicStore.services.impl.CustomUserDetailService;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private Logger logger = LoggerFactory.getLogger(OncePerRequestFilter.class);

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private UserDetailsService userDetailsService;

//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        //Authorization
//        String requestHeader = request.getHeader("Authrization");
//        //Bearer 123jhbjhwsbdjhnwsbdfjbj223nbn
//        logger.info("Header : {}", requestHeader);
//        String username = null;
//        String token = null;
//        if(requestHeader != null && requestHeader.startsWith("Bearer")){
//            //looking good
//            token = requestHeader.substring(7);
//            try {
//                username = this.jwtHelper.getUsernameFromToken(token);
//
//
//            } catch (IllegalArgumentException e) {
//                logger.info("Illegal Argument while fetching the username !!");
//                e.printStackTrace();
//            }catch (ExpiredJwtException e){
//                logger.info("Given jwt token is expired !!");
//                e.printStackTrace();
//            }catch (MalformedJwtException e){
//                logger.info("Some changed has done is token !! Invalid token !!");
//                e.printStackTrace();
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//
//
//
//        }else{
//            logger.info("Invalid Header Value !!!!!");
//        }
//        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null){
//            //fetch user detail from userName
//            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);
//            Boolean validateToken = this.jwtHelper.validateToken(token, userDetails);
//
//            if(validateToken){
//
//                //set the Authentication
//                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
//
//
//            }
//            else{
//                logger.info("Validation fails !!");
//            }
//
//        }
//        filterChain.doFilter(request, response);
//
//    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // Get Authorization header
        String requestHeader = request.getHeader("Authorization"); // ✅ Fixed spelling
        logger.info("Header : {}", requestHeader);
        logger.info("All Headers: {}", Collections.list(request.getHeaderNames()));


        String username = null;
        String token = null;

        // Check if header contains Bearer token
        if (requestHeader != null && requestHeader.startsWith("Bearer ")) { // ✅ Added space after Bearer
            token = requestHeader.substring(7);
            try {
                username = this.jwtHelper.getUsernameFromToken(token);

            } catch (IllegalArgumentException e) {
                logger.warn("Illegal argument while fetching the username from token", e);
            } catch (ExpiredJwtException e) {
                logger.warn("JWT token is expired", e);
            } catch (MalformedJwtException e) {
                logger.warn("Invalid JWT token", e);
            } catch (Exception e) {
                logger.error("Unexpected error while parsing JWT token", e);
            }

        } else {
            logger.warn("Invalid Authorization header format");
        }

        // Once we get the token, validate it
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);
            boolean isValid = this.jwtHelper.validateToken(token, userDetails);

            if (isValid) {
                UsernamePasswordAuthenticationToken authenticationToken =
                        new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            } else {
                logger.warn("JWT token validation failed");
            }
        }

        // Continue the filter chain
        filterChain.doFilter(request, response);
    }


}
