package com.dushyant.electronicStore.ElectronicStore.repositories;


import com.dushyant.electronicStore.ElectronicStore.entities.RefreshToken;
import com.dushyant.electronicStore.ElectronicStore.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Integer> {


    Optional<RefreshToken> findByToken(String token);
    Optional<RefreshToken> findByUser(User user);


}
