package PDS.PDS.controller;

import PDS.PDS.service.HelloWorldService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController
{
    private HelloWorldService helloWorldService;

    public HelloWorldController(HelloWorldService helloWorldService)
    {
        this.helloWorldService = helloWorldService;
    }

    @GetMapping("/ola-mundo")
    public String helloWorld()
    {
        return this.helloWorldService.helloWorld("Luís");
    }

}
