package vn.hoidanit.laptopshop;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class controler {
  @GetMapping("/")
  public String getMethodName() {
    return "hello worl";
  }

}
