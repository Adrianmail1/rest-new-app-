package Pixel.academy.rest_new_app.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class DemoRestControler {

    @GetMapping("/hello")
    public String sayHello(){
        return"Hello  World!";
    }

}
