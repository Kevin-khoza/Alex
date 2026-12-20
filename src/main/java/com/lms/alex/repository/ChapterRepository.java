package com.lms.alex.repository;

import com.lms.alex.Model.Chapter;
import com.lms.alex.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChapterRepository  extends JpaRepository<Chapter, Long> {

}
