package com.lms.alex.repository;

import com.lms.alex.Model.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ModuleRepository  extends JpaRepository<Module, Long> {
}

