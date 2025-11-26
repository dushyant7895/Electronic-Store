package com.dushyant.electronicStore.ElectronicStore.controller;

import com.dushyant.electronicStore.ElectronicStore.dtos.*;
import com.dushyant.electronicStore.ElectronicStore.entities.User;
import com.dushyant.electronicStore.ElectronicStore.exceptions.BadApiRequestException;
import com.dushyant.electronicStore.ElectronicStore.security.JwtHelper;
import com.dushyant.electronicStore.ElectronicStore.services.RefreshTokenService;
import com.dushyant.electronicStore.ElectronicStore.services.UserService;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.util.Value;
import io.opencensus.common.ExperimentalApi;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.userdetails.UserDetailsService;
import com.google.api.client.json.jackson2.JacksonFactory;

import java.security.Principal;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;

@RestController
@RequestMapping("/auth")
//@CrossOrigin("*")
//@CrossOrigin(origins = "http://localhost:3000",
//        allowedHeaders = {"Authorization"},
//        methods = {RequestMethod.GET, RequestMethod.POST},
//        maxAge = 3600)
public class AuthController {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Value("${googleClientId}")
    private String googleClientId;
    @Value("${newPassword}")
    private String newPassword;

    private Logger logger = LoggerFactory.getLogger(UserController.class);


    @GetMapping("/current")
    public ResponseEntity<UserDto> getCurrentUser(Principal principal){
        String name = principal.getName();
        return new ResponseEntity<>(modelMapper.map(userDetailsService.loadUserByUsername(name), UserDto.class), HttpStatus.OK);
    }

    //Generate Token
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request){
        this.doAuthenticate(request.getEmail(), request.getPassword());

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        UserDto userDto = modelMapper.map(userDetails, UserDto.class);

        //generate token
        String token = this.jwtHelper.generateToken(userDetails);

        //refresh Token
        RefreshTokenDto refreshToken = refreshTokenService.createRefreshToken(userDto.getEmail());

        JwtResponse response = JwtResponse.builder()
                .jwtToken(token)
                .refreshToken(refreshToken)
                .user(userDto)
                .build();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    private void doAuthenticate(String email, String password) {
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, password);
        try{
            authenticationManager.authenticate(authentication);

        }catch(BadCredentialsException e){
            throw new BadApiRequestException("Invalid Username and Password !!");
        }
    }


    //login with google api
    @PostMapping("/google")
    public ResponseEntity<JwtResponse> loginWithGoogle(@RequestBody Map<String, Object> data) {
        try {
            String idToken = data.get("idToken").toString();

            NetHttpTransport transport = new NetHttpTransport();
            JacksonFactory jsonFactory = JacksonFactory.getDefaultInstance();

            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(transport, jsonFactory)
                    .setAudience(Collections.singletonList(googleClientId)) // 🔹 Replace with your client ID
                    .build();

            GoogleIdToken googleIdToken = verifier.verify(idToken);
            if (googleIdToken != null) {
                GoogleIdToken.Payload payload = googleIdToken.getPayload();

                logger.info("Payload : {}", payload);

                String email = payload.getEmail();

                User user = null;

                user = userService.findUserByEmailOptional(email).orElse(null);

                if(user == null){
                    //create a new user
                     user = this.saveUser(email, data.get("name").toString(), data.get("photoUrl").toString());
                }

                ResponseEntity<JwtResponse> jwtResponseEntity = this.login(JwtRequest.builder().email(user.getEmail()).password(newPassword).build());

                // Now create user or login as needed
                logger.info("Google login success for: " + email);

                return jwtResponseEntity;
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
            }

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private User saveUser(String email, String name, String photoUrl) {

        UserDto newUser = UserDto.builder()
                .name(name)
                .email(email)
                .password(newPassword)
                .imageName(photoUrl)
                .roles(new HashSet<>())
                .build();

        UserDto user = userService.createUser(newUser);

        return this.modelMapper.map(user, User.class);
    }


    //Regenerate Refresh Token
    @PostMapping("/regenerate-token")
    public ResponseEntity<JwtResponse> regenerateToken(@RequestBody RefreshTokenRequest request){

        RefreshTokenDto refreshTokenDto = refreshTokenService.findByToken(request.getRefreshToken());
        RefreshTokenDto refreshTokenDto1 = refreshTokenService.verifyRefreshToken(refreshTokenDto);
        UserDto user = refreshTokenService.getUser(refreshTokenDto1);
        String jwtToken = jwtHelper.generateToken(modelMapper.map(user, User.class));

        JwtResponse response = JwtResponse.builder()
                .jwtToken(jwtToken)
                .refreshToken(refreshTokenDto)
                .user(user)
                .build();

        return ResponseEntity.ok(response);

    }



}
