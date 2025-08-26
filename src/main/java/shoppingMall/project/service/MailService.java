package shoppingMall.project.service;

import java.util.Random;

import org.hibernate.pretty.MessageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class MailService {

 private final JavaMailSender javaMailSender;
@Value("${spring.mail.username}")
private String username;
    

 //인증 코드(4자리)
 public String generateVerificationCode(){
    Random random = new Random();
    int ranNum = random.nextInt(8888) +1111;
    return String.valueOf(ranNum);
 }

 //메일 전송
 public void sendVerificationEmail(String email,String code){
    String title ="쇼핑몰 회원가입 인증 메일입니다.";
    String content = createVerificationEmailContent(code);
    try {
         MimeMessage message = javaMailSender.createMimeMessage();
         MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom(username);
        helper.setSubject(title);
        helper.setTo(email);
        helper.setText(content,true);
        javaMailSender.send(message);        
    } catch (Exception e) {
        System.out.println("이메일 전송 실패:"+e.getMessage());
        e.printStackTrace();
    }    

 }
 private String createVerificationEmailContent(String verificationCode) {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>이메일 인증</title>
                <style>
                    body {
                        font-family: 'Apple SD Gothic Neo', 'Malgun Gothic', '맑은 고딕', sans-serif;
                        background-color: #f4f4f4;
                        margin: 0;
                        padding: 0;
                    }
                    .container {
                        max-width: 600px;
                        margin: 0 auto;
                        background-color: #ffffff;
                        border-radius: 8px;
                        overflow: hidden;
                        box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1);
                    }
                    .header {
                        background-color: #000000;
                        color: #ffffff;
                        padding: 24px;
                        text-align: center;
                    }
                    .header h1 {
                        margin: 0;
                        font-size: 24px;
                        font-weight: 700;
                    }
                    .content {
                        padding: 30px;
                        text-align: center;
                    }
                    .code-box {
                        background-color: #f8f8f8;
                        border: 1px solid #e1e1e1;
                        border-radius: 6px;
                        padding: 16px;
                        margin: 24px 0;
                        font-size: 28px;
                        font-weight: 700;
                        letter-spacing: 4px;
                        color: #c41e20;
                    }
                    .message {
                        color: #555555;
                        font-size: 16px;
                        line-height: 1.6;
                        margin-bottom: 24px;
                    }
                    .footer {
                        background-color: #f4f4f4;
                        padding: 16px;
                        text-align: center;
                        font-size: 12px;
                        color: #999999;
                    }
                    .button {
                        display: inline-block;
                        background-color: #c41e20;
                        color: #ffffff;
                        text-decoration: none;
                        padding: 12px 24px;
                        border-radius: 4px;
                        font-weight: 600;
                        margin-top: 16px;
                    }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h1>회원가입 이메일 인증</h1>
                    </div>
                    <div class="content">
                        <p class="message">안녕하세요!<br>회원가입을 완료하기 위해 아래 인증번호를 입력해주세요.</p>
                        <div class="code-box">
                            %s
                        </div>
                        <p class="message">인증번호는 3분 동안만 유효합니다.<br>인증번호를 입력하여 회원가입을 완료해주세요.</p>
                        <a href="#" class="button">쇼핑몰로 돌아가기</a>
                    </div>
                    <div class="footer">
                        본 메일은 발신 전용으로 회신되지 않습니다.<br>
                        &copy; 2023 쇼핑몰. All rights reserved.
                    </div>
                </div>
            </body>
            </html>
            """.formatted(verificationCode);
    }


}