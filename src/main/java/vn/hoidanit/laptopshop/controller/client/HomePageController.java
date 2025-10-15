package vn.hoidanit.laptopshop.controller.client;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import vn.hoidanit.laptopshop.domain.Product;
import vn.hoidanit.laptopshop.domain.User;
import vn.hoidanit.laptopshop.domain.dto.RegisterDTO;
import vn.hoidanit.laptopshop.service.ProductService;
import vn.hoidanit.laptopshop.service.UserSevice;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class HomePageController {

  private final ProductService productService;
  private final UserSevice userSevice;

  private final PasswordEncoder passwordEncoder;

  public HomePageController(ProductService productService, UserSevice userSevice, PasswordEncoder passwordEncoder) {
    this.productService = productService;
    this.userSevice = userSevice;
    this.passwordEncoder = passwordEncoder;
  }

  @GetMapping("/")
  public String getMethodName(Model model) {
    List<Product> products = this.productService.getAllProduct();

    model.addAttribute("products", products);
    return "admin/User/Create";
  }

  @GetMapping("/register")
  public String getGegisterPage(Model model) {
    model.addAttribute("registerUser", new RegisterDTO());
    return "client/auth/register";
  }

  @PostMapping("/register")
  public String handleRegister(@ModelAttribute("registerUser") @Valid RegisterDTO registerDTO,
      BindingResult bindingResult) {

    if (bindingResult.hasErrors()) {
      // In lỗi ra console để debug
      // Trả về lại form đăng ký
      return "client/auth/register";
    }

    // Nếu tới đây là không có lỗi => OK
    User user = this.userSevice.registerDTOtoUser(registerDTO);
    String hashPassword = this.passwordEncoder.encode(user.getPassword());
    user.setPassword(hashPassword);
    user.setRole(this.userSevice.getRoleByName("USER"));
    this.userSevice.handeSaveUser(user);

    return "redirect:/login";
  }

  @GetMapping("/login")
  public String getLoginPage(Model model) {
    return "client/auth/login";
  }

  @GetMapping("/access-deny")
  public String getDenyPage(Model model) {
    return "client/auth/deny";
  }

}
