package in.ashokIt.__Mini_Project_User_Mngt_App.Repo;

import in.ashokIt.__Mini_Project_User_Mngt_App.entities.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface UserAccRepo  extends JpaRepository<UserAccount,Integer> {

    @Modifying
    @Transactional
    @Query("update UserAccount set activeSw=:status where userId=:userId")
    public void updateUserAccStatus(Integer userId,String status);

}
