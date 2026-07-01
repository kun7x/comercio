package com.example.comercio.service;

import com.example.comercio.dto.auth.AuthResponse;
import com.example.comercio.dto.auth.LoginRequest;
import com.example.comercio.dto.auth.RegisterRequest;
import com.example.comercio.entity.Cart;
import com.example.comercio.entity.User;
import com.example.comercio.entity.WishList;
import com.example.comercio.enums.Role;
import com.example.comercio.exception.DuplicateResourceException;
import com.example.comercio.exception.ResourceNotFoundException;
import com.example.comercio.repository.UserRepository;
import com.example.comercio.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "Email Already Exists"
            );
        }

        if(userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new DuplicateResourceException(
                    "Phone Number Already Exists"
            );
        }

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
        user.setRole(Role.CUSTOMER);
        user.setEnabled(true);

        Cart cart = new Cart();
        cart.setUser(user);

        WishList wishList = new WishList();
        wishList.setUser(user);

        user.setCart(cart);
        user.setWishlist(wishList);

        userRepository.save(user);

        String token = jwtService.generateToken(
                new com.example.comercio.security.CustomUserDetails(user)
        );
        return new AuthResponse(token);
    }

    public AuthResponse login(LoginRequest request){
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(()->
                        new ResourceNotFoundException("User Not Found")
                );

        String token = jwtService.generateToken(

                new com.example.comercio.security.CustomUserDetails(user)

        );
        return new AuthResponse(token);
    }

}