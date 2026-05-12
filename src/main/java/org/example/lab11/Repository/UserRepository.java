package org.example.lab11.Repository;

import jakarta.transaction.Transactional;
import org.example.lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User findUserById(Integer id);

    User findUserByUsernameAndPassword(String username, String password);


    @Transactional
    @Modifying
    @Query("update User u set u.password=?2 where u.id=?1")
    void resetUserPassword(Integer id, String password);
}
