package shoppingMall.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import shoppingMall.project.domain.UserDto;
@Controller
public class MemberViewController {
    @GetMapping("/loginForm")
    public String loginForm(@RequestParam(value = "errorMessage", required = false)String errorMessage, Model model){
        System.out.println(errorMessage);
        model.addAttribute("errorMessage",errorMessage);
       /* return "member/loginForm";*/
        return "login";
    }

    @GetMapping("/joinForm")
    public String joinForm(Model model){
        model.addAttribute("userDto",new UserDto());
        return "join";
    }
    @GetMapping("/error/login")
    public String errorlogin(){
        System.out.println("에러로그인");
        return "errolog";
    }
}
