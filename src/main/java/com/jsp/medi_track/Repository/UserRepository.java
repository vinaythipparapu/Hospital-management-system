package com.jsp.medi_track.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.medi_track.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByEmail(String email);
}
