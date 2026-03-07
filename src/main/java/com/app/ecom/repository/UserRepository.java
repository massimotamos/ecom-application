package com.app.ecom.repository;

import com.app.ecom.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//public interface UserRepository extend CrudRepository<User, Long> {
//}

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}