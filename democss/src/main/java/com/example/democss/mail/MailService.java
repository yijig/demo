// package com.example.democss.mail;




// import java.io.ByteArrayOutputStream;
// import java.io.IOException;

// import org.springframework.beans.factory.annotation.Autowired;

// import org.springframework.mail.javamail.JavaMailSender;
// import org.springframework.mail.javamail.MimeMessageHelper;
// import org.springframework.stereotype.Service;

// import jakarta.mail.MessagingException;
// import jakarta.mail.internet.MimeMessage;



// @Service
// public class MailService {

//     @Autowired
//     private JavaMailSender mailSender;

//     public void sendVerificationCode(String toEmail, String code) {
//     try {
//             MimeMessage message = mailSender.createMimeMessage();

//             // 第二個參數 true = multipart (可加附件)，第三個參數為編碼
//             MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");

//             // String content ="您的驗證碼是：" + code;
//  System.out.println("有進入1");
//             helper.setTo(toEmail);
//             helper.setSubject("驗證碼通知","UTF-8");
//             helper.setText( " xxx", false);
//  System.out.println("有進入2");
        
 
//      ByteArrayOutputStream out = new ByteArrayOutputStream();
//         message.writeTo(out);
//         String rawMessage = out.toString("UTF-8");

//         System.out.println("📦 以下為完整寄出內容（含標頭、編碼、主體）：");
//         System.out.println(rawMessage);


//             mailSender.send(message);
//             System.out.println("寄件成功");
//         } catch (MessagingException | IOException e) {
//     System.out.println("❌ 信件處理失敗：" + e.getMessage());
//     e.printStackTrace();
//            }
//         }
// }




package com.example.democss.mail;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendVerificationCode(String toEmail, String code) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message);
// SimpleMailMessage message =new SimpleMailMessage();
//              message.setTo(toEmail);
//             message.setSubject("發通知信");
//             message.setText(code);
//             message.setFrom("lu84053077@gmail.com");
//            


helper.setTo(toEmail);
            System.out.println(toEmail);
            helper.setSubject("驗證碼通知");
 System.out.println(toEmail);
            // 設定為純文字內容（避免 HTML 錯誤）
            String text = "這是測試" ;
            helper.setText(text, true);
            helper.setFrom("lu84053077@gmail.com");
System.out.println("有進入1");




            mailSender.send(message);

            System.out.println("✅ 郵件寄送成功");
        } catch (MessagingException e) {
            System.out.println("❌ 郵件寄送失敗：" + e.getMessage());
            e.printStackTrace();
        }
    }
}