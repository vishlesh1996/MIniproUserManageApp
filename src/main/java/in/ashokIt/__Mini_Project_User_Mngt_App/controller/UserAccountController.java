package in.ashokIt.__Mini_Project_User_Mngt_App.controller;

import in.ashokIt.__Mini_Project_User_Mngt_App.entities.UserAccount;
import in.ashokIt.__Mini_Project_User_Mngt_App.service.UserAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class UserAccountController {

    @Autowired
    private UserAccountService userAccountService;

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("user",new UserAccount());

        return "index";
    }

    @PostMapping("/save-user")
    public String handleSubmitBtn(@ModelAttribute("user") UserAccount user,Model model){
        System.out.println(user);
        //TODO : save from data in db
        String msg = userAccountService.saveOrUpdateUserAcc(user);
        model.addAttribute("msg",msg);
        return "index";
    }

    @GetMapping("/users")
    public String getUsers(Model model){
        List<UserAccount> userlist = userAccountService.getAllUserAccounts();
        model.addAttribute("users",userlist);
        return "view-users";
    }

    @GetMapping("/edit")
    public String editUser(@RequestParam("id") Integer id,Model model){

        UserAccount userAcc = userAccountService.getUserAcc(id);

        model.addAttribute("user", userAcc);

        return "index";

    }

    @GetMapping("/delete")
    public String deleteUser(@RequestParam("id") Integer uid){
        boolean deleteUserAcc = userAccountService.deleteUserAcc(uid);
        return "redirect:/users";
    }

    @GetMapping("/update")
    public String statusUpdate(@RequestParam("id") Integer uid,@RequestParam("status") String status){
        userAccountService.UpdateUserAccStatus(uid,status);
        return "redirect:/users";
    }


}
