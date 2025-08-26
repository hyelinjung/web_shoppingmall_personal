package shoppingMall.project.controller;

import jakarta.mail.Authenticator;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import shoppingMall.project.domain.UserDto;
import shoppingMall.project.service.MailService;
import shoppingMall.project.service.UserService;
import shoppingMall.project.util.CookieUtil;


import java.util.Random;

@Controller
@RequiredArgsConstructor
public class MemberApiController {
   
    private final UserService userService;
    private final MailService mailService;


   


    //회원가입
    //아이디는 중복이면 안됨
    @PostMapping("/join")
    public String joinPost(@Valid UserDto userDto, BindingResult bindingResult, Model model) {

        if (bindingResult.hasErrors()){ //유효성 검사
            return "join";
        }
        try {
            userService.savedUser(userDto);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
            model.addAttribute("errorMessage", e.getMessage());
            return "join";
        }
        return "redirect:/";
    }
    @GetMapping("/mailCheck/{email}")
    @ResponseBody
    public String mailCheck(@PathVariable("email") String email){
        System.out.println("메일전송:"+email);
        String randomNm = mailService.generateVerificationCode();
        mailService.sendVerificationEmail(email, randomNm);
        return randomNm;
    }

    @PostMapping("/logout")
    @ResponseBody
    public ResponseEntity logout(HttpServletResponse response, HttpServletRequest request){
        System.out.println("로그아웃");
        CookieUtil.deleteCookie(response,request,"refresh_token");
        CookieUtil.deleteCookie(response,request,"access_token");
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
