package com.example.oberlo.repositories;

import com.example.oberlo.entity.Cars;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository  //Bu annotasiya Spring-ə bildirir ki, bu interfeys bir repository-dir (yəni verilənlər bazası ilə əlaqəli qatdır).
public interface CarRepository extends JpaRepository<Cars,String> {
  Optional<Cars> findById(Long id);
  //optional collectiondu
}
//jpa jdbcye melumat oturulur amma melumatlar entityden gelir ordan gelmir
//repositoryde melumat saxlamiriq burada crud emeliyyatlari yerine yetiririk



