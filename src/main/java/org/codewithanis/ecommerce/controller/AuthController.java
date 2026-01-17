package org.codewithanis.ecommerce.controller;

import org.codewithanis.ecommerce.dto.UserDto;
import org.codewithanis.ecommerce.exceptions.AlreadyExistsException;
import org.codewithanis.ecommerce.model.User;
import org.codewithanis.ecommerce.request.CreateUserRequest;
import org.codewithanis.ecommerce.request.LoginRequest;
import org.codewithanis.ecommerce.response.ApiResponse;
import org.codewithanis.ecommerce.response.JwtResponse;
import org.codewithanis.ecommerce.security.jwt.JwtUtils;
import org.codewithanis.ecommerce.security.user.ShopUserDetails;
import org.codewithanis.ecommerce.service.user.IUserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/auth")
@Tag(name = "Authentication", description = "Operations related to User Authentication")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;
    private final IUserService userService;

    @Operation(summary = "Register a new user", description = "Creates a new user account with the provided details")
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse> registerUser(@RequestBody @Valid CreateUserRequest request) {
        try {
            /*
             * String password = passwordEncoder.encode(request.getPassword());
             * request.setPassword(password);
             */
            User user = userService.createUser(request);
            UserDto userDto = userService.convertUserToDto(user);
            return ResponseEntity.ok(new ApiResponse("Registration Success!", userDto));
        } catch (AlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse(e.getMessage(), null));
        }
    }

    @Operation(summary = "User Login", description = "Authenticates user and returns a JWT token")
    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()));

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtUtils.generateJwtToken(authentication);

            ShopUserDetails userDetails = (ShopUserDetails) authentication.getPrincipal();
            JwtResponse jwtResponse = new JwtResponse(userDetails.getId(), jwt);

            return ResponseEntity.ok(new ApiResponse("Login Success", jwtResponse));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiResponse(e.getMessage(), null));
        }
    }

}
