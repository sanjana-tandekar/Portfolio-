package c.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import c.portfolio.entity.Profile;

@Repository
public interface HealthPortfolioRepository   extends JpaRepository<Profile, Long> {
}


