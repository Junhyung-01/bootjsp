package com.example.bootjsp;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller // Application Scan할 때...
public class HelloJspController {

    @GetMapping("/hello-jsp")
    public String helloJsp() {
        // /WEB-INF/views + {} + .jsp
        return "hello";
    }
}

