package com.security.oauth.repository;

import com.security.oauth.entity.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserData, Long> {
    Optional<UserData> findByProviderAndProviderSubject(String provider, String providerSubject);
}
