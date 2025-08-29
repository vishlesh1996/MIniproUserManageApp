package in.ashokIt.__Mini_Project_User_Mngt_App.service;

import in.ashokIt.__Mini_Project_User_Mngt_App.Repo.UserAccRepo;
import in.ashokIt.__Mini_Project_User_Mngt_App.entities.UserAccount;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserAccountServiceImpl implements  UserAccountService{

    @Autowired
    private UserAccRepo userAccRepo;

    @Override
    public String saveOrUpdateUserAcc(UserAccount userAcc)
    {
        Integer userId = userAcc.getUserId();

            //UPSERT (INSERT OR UPDATE)
        userAccRepo.save(userAcc);
        if (userId==null){
            return "User Record saved";
        }else {
            return "User Record updated";
        }
    }

    @Override
    public List<UserAccount> getAllUserAccounts() {
       // List<UserAccount> accounts = userAccRepo.findAll();
       // return accounts;

        return userAccRepo.findAll();
    }

    @Override
    public UserAccount getUserAcc(Integer userId) {

        Optional<UserAccount> findByID = userAccRepo.findById(userId);
        if (findByID.isPresent()){
            return findByID.get();
        }
        return null;
    }

    @Override
    public boolean deleteUserAcc(Integer userId) {

        boolean existsById = userAccRepo.existsById(userId);

        if (existsById){
            userAccRepo.deleteById(userId);
            return true;
        }
        return false;
    }

    @Override
    public boolean UpdateUserAccStatus(Integer userId, String status) {

       try {
           userAccRepo.updateUserAccStatus(userId,status);
           return true;
       }catch (Exception e){
           e.printStackTrace();
       }
        return false;
    }
}
