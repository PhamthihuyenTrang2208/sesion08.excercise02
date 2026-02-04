package com.example.session08excercise02.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/v1/maths")
public class MathController {
  @GetMapping("/divide")
    public int divide(@RequestParam int a,
                      @RequestParam int b ){
      if(b==0){
          throw new ArithmeticException("Không thể chia cho 0");
      }return a/b;
  }


}
