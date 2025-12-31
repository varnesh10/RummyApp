
package com.rummy.app.repository;

import com.rummy.app.entity.Player;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Long> {

    Optional<Player> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);
}

