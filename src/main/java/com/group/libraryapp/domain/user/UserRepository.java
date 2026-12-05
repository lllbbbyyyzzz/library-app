package com.group.libraryapp.domain.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// JpaRepository를 상속한 것만으로 스프링 빈 관리가 됨.
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByName(String name);

}
