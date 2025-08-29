package in.ashokIt.__Mini_Project_User_Mngt_App.service;

import in.ashokIt.__Mini_Project_User_Mngt_App.entities.UserAccount;

import java.util.List;

public interface UserAccountService {

    public String saveOrUpdateUserAcc(UserAccount userAcc);

    public List<UserAccount> getAllUserAccounts();

    public UserAccount getUserAcc(Integer userId);

    public boolean deleteUserAcc(Integer userId);

    public boolean UpdateUserAccStatus(Integer userId, String status);
}
