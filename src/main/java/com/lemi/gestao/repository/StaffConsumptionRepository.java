package com.lemi.gestao.repository;

import com.lemi.gestao.model.StaffConsumption;
import com.lemi.gestao.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StaffConsumptionRepository extends JpaRepository<StaffConsumption, Long> {
    List<StaffConsumption> findByUser(User user);
}