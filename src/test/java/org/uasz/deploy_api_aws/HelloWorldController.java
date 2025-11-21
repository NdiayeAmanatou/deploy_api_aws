package org.uasz.deploy_api_aws;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    @RequestMapping("/HelloWorld")

    public String HelloWorld() {
        return "Hello World";
    }
}