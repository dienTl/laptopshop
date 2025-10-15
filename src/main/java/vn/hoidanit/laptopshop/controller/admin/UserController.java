package vn.hoidanit.laptopshop.controller.admin;

import vn.hoidanit.laptopshop.domain.User;
import vn.hoidanit.laptopshop.domain.Role;
import vn.hoidanit.laptopshop.repository.UserRepository;
import vn.hoidanit.laptopshop.service.UploadService;
import vn.hoidanit.laptopshop.service.UserSevice;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.ServletContext;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {
  private final UserSevice userSevice;
  private final UploadService uploadService;
  private final PasswordEncoder passwordEncoder;

  public UserController(UserSevice userSevice, UploadService uploadService,
      PasswordEncoder passwordEncoder) {
    this.userSevice = userSevice;
    this.uploadService = uploadService;
    this.passwordEncoder = passwordEncoder;

  }

  @RequestMapping(value = "admin/user/create", method = RequestMethod.GET)
  public String getUserPage(Model model) {
    model.addAttribute("newUser", new User());
    return "admin/User/Create";
  }

  @RequestMapping(value = "/admin/user/view/{id}", method = RequestMethod.GET)
  public String getUserDetailPage(Model model, @PathVariable long id) {
    User user = this.userSevice.getUserById(id);
    model.addAttribute("id", id);
    model.addAttribute("infoUser", user);
    return "admin/User/detail";
  }

  @PostMapping("admin/user/create")
  public String CreateUserPage(
      Model model,
      @Valid @ModelAttribute("newUser") User creatUser,
      BindingResult newUserbindingResult, // ✅ phải ở ngay sau @Valid User
      @RequestParam("fileimage") MultipartFile file) {
    // Bây giờ code này sẽ chạy

    // List<FieldError> errors = newUserbindingResult.getFieldErrors();
    // for (FieldError error : errors) {
    // System.out.println(">>>>" + error.getField() + "- " +
    // error.getDefaultMessage());
    // }

    if (newUserbindingResult.hasErrors()) {

      return "admin/User/Create";
    }

    // Không lỗi thì xử lý tiếp
    String avatar = this.uploadService.handleSaveUploadFile(file, "avatar");
    String hashPassword = this.passwordEncoder.encode(creatUser.getPassword());
    creatUser.setAvatar(avatar);
    creatUser.setPassword(hashPassword);
    this.userSevice.handeSaveUser(creatUser);
    return "redirect:/admin/user";
  }

  @GetMapping("/admin/user/update/{id}")
  public String getUpdateUserPage(Model model, @PathVariable Long id) {
    User currentUser = userSevice.getUserById(id);
    List<Role> roles = userSevice.getAllRole();

    if (currentUser.getRole() == null) {
      currentUser.setRole(new Role());
    }

    model.addAttribute("newUser", currentUser);
    model.addAttribute("roles", roles);

    return "admin/User/update";
  }

  @PostMapping("/admin/user/update")
  public String postUpdateuserPage(Model model, @ModelAttribute("newUser") User updatUser) {
    User currentUser = this.userSevice.getUserById(updatUser.getId());
    if (currentUser != null) {
      currentUser.setAddress(updatUser.getAddress());
      currentUser.setPhone(updatUser.getPhone());
      currentUser.setFullName(updatUser.getFullName());
      currentUser.setRole(updatUser.getRole());
      // lưu lại currentUser (đã được cập nhật)
      this.userSevice.handeSaveUser(currentUser);
    }
    return "redirect:/admin/user";
  }

  @RequestMapping(value = "admin/user", method = RequestMethod.GET)
  public String GetUsersPage(Model model) {
    List<User> users = this.userSevice.getAllUsers();
    List<Role> role = this.userSevice.getAllRole();
    model.addAttribute("users1", users);
    model.addAttribute("role1", role);
    return "admin/User/show";
  }

  @GetMapping("/admin/user/delete/{id}")
  public String deleteUser(Model model, @PathVariable long id) {
    User user = this.userSevice.getUserById(id); // lấy user thực tế từ DB
    model.addAttribute("newUser", user); // cho form:form
    model.addAttribute("infoUser", user); // cho phần hiển thị thông tin
    return "admin/User/delete";
  }

  @PostMapping("/admin/user/delete")
  public String postDeleteUser(@ModelAttribute("newUser") User deleteUser) {
    this.userSevice.deleteById(deleteUser.getId());
    return "redirect:/admin/user";
  }

  // @GetMapping("/")
  // public String getMethodName(@RequestParam String param) {
  // return this.userSevice.handString();
  // }

}
