package com.seduc1.MundiStore.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.seduc1.MundiStore.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Integer> {

}