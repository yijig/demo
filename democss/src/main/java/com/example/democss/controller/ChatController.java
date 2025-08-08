package com.example.democss.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.democss.model.Member;
import com.example.democss.Repository.MemberRepository;



@Controller
public class ChatController {
 


 @Autowired
    private MemberRepository memberRepository;

    // @GetMapping("/")
    // public String index() {
    //     return "indexchat";
    // }

    @PostMapping("/chatroom")
    public String chat(@RequestParam String account,
                        @RequestParam String password,Model model) {
    

        // model.addAttribute("username", account);

        Member member = memberRepository.findByAccountAndPassword(account, password);



      if (member != null) {
            model.addAttribute("account", member.getAccount());
            if ("admin".equals(member.getRole())) {
             
                return "adminchat";
            } else {
                
                return "userchat";
            }
        } else {
            model.addAttribute("error", "帳號或密碼錯誤");
            return "indexchat";
        }
       
    }
    @PostMapping("/upload")
@ResponseBody
public String handleUpload(@RequestParam("file") MultipartFile file) throws IOException {
    String filename = UUID.randomUUID() + "-" + file.getOriginalFilename();
    Path path = Paths.get("democss/src/main/resources/static/assets/img/chat-photo/" + filename);
    System.out.println("有近來");
    Files.write(path, file.getBytes());
    

    return "/assets/img/chat-photo/" + filename; // 回傳前端可用的路徑
}
//         @PostMapping("/upload")
// @ResponseBody
// public String handleUpload(@RequestParam("file") MultipartFile file) throws IOException {
//    String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
// Path path = Paths.get(System.getProperty("user.dir"), "uploads", filename);
// Files.createDirectories(path.getParent()); // 確保目錄存在
// Files.write(path, file.getBytes());
// System.out.println("有近來");
// return "/uploads/" + filename;

//     // 回傳前端可用的路徑
// }
}



