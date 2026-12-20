package com.lms.alex.repository;

import com.lms.alex.Model.Source;
import com.lms.alex.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface SourceRepository  extends JpaRepository<Source, Long> {
}
