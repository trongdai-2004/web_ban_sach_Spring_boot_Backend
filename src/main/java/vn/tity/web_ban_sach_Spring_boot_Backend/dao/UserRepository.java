package vn.tity.web_ban_sach_Spring_boot_Backend.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;
import vn.tity.web_ban_sach_Spring_boot_Backend.entity.User;

@RepositoryRestResource(path = "user")
public interface UserRepository extends JpaRepository<User, Integer> {
    public boolean existsByUserName(@Param("userName") String userName);

    public boolean existsByEmail(@Param("email") String email);

    public User findByUserName(@Param("userName") String userName);


    public User findByEmail(@Param("email") String email);


}
