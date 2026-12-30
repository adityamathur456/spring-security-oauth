package com.security.oauth.service;

import com.security.oauth.entity.UserData;
import com.security.oauth.repository.UserRepository;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserData registerOrUpdate(String provider,
                                     OidcUser oidcUser) {

        String providerSubject = oidcUser.getSubject();
        String name = oidcUser.getClaimAsString("name");
        String email = oidcUser.getClaimAsString("email");

        Optional<UserData> existingUser =
                userRepository.findByProviderAndProviderSubject(
                        provider, providerSubject
                );

        if(existingUser.isPresent()) {
            UserData user = existingUser.get();
            user.setName(name);
            user.setEmail(email);

            return user;
        }

        UserData newUser =
                new UserData(name, email, provider, providerSubject);

        return userRepository.save(newUser);
    }

    public Optional<UserData> findByProviderAndSubject(
            String provider,
            String subject) {

        return userRepository.findByProviderAndProviderSubject(
                provider, subject);
    }
}
