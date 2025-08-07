package com.raposo.first_spring_app.controller;

import com.raposo.first_spring_app.domain.User;
import com.raposo.first_spring_app.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
// STATELESS -> a cada nova requisição eu recebo todas as informaçoes que eu preciso para fazer aquela funcionalidade que o cliente esta pedindo, STATEFULL -> o estado de cada criente é mantindo no servidor
public class HelloWorldController {

    @Autowired
    private HelloWorldService helloWorldService;

    public HelloWorldController(HelloWorldService helloWorldService) {
        this.helloWorldService = helloWorldService;
    }
    // post, get, put, delete, patch, options, head

    //GET /hello-world
   @GetMapping
   public String helloWorld(){
       return helloWorldService.helloWorld("Raposo");
   }

   @PostMapping("/{id}")
    public String helloWorldPost(@PathVariable("id") String id, @RequestParam(value= "filter" , defaultValue="Nunhum") String filter , @RequestBody User body){
         return "Hello World " + filter; //body.getName() + filter;
    }


}
