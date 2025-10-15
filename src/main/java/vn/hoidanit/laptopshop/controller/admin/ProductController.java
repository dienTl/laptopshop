package vn.hoidanit.laptopshop.controller.admin;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.Valid;
import vn.hoidanit.laptopshop.domain.Product;
import vn.hoidanit.laptopshop.domain.User;
import vn.hoidanit.laptopshop.service.ProductService;
import vn.hoidanit.laptopshop.service.UploadService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ProductController {

  private final ProductService productService;
  private final UploadService uploadService;

  public ProductController(UploadService uploadService, ProductService productService) {
    this.uploadService = uploadService;
    this.productService = productService;

  }

  @GetMapping("/admin/product")
  public String getDashboard(Model model) {
    List<Product> products = this.productService.getAllProduct();
    model.addAttribute("products", products);
    return "admin/product/show";
  }

  @GetMapping("/admin/product/create")
  public String getMethodName(Model model) {
    model.addAttribute("newProduct", new Product());
    return "admin/product/create";
  }

  @PostMapping("/admin/product/create")
  public String postCreateProduct(Model model, @Valid @ModelAttribute("newProduct") Product product,
      BindingResult bindingResult,
      @RequestParam("fileimage") MultipartFile file) {
    if (bindingResult.hasErrors()) {
      bindingResult.getFieldErrors()
          .forEach(error -> System.out.println(error.getField() + " - " + error.getDefaultMessage()));
      return "admin/product/create";
    }

    String avatar = this.uploadService.handleSaveUploadFile(file, "avatar");
    product.setImage(avatar);
    this.productService.handleSaveProduct(product);
    return "redirect:/admin/product";
  }

  @GetMapping("/admin/product/view/{id}")
  public String getViewPage(Model model, @PathVariable long id) {
    Product product = this.productService.findProductById(id);
    model.addAttribute("product", product);
    return "admin/product/detail";
  }

  @GetMapping("/admin/product/delete/{id}")
  public String getDeletePage(Model model, @PathVariable long id) {
    Product product = this.productService.findProductById(id);
    model.addAttribute("product", product);
    return "admin/product/delete";
  }

  @PostMapping("/admin/product/delete")
  public String postDeletePage(@ModelAttribute("product") User deleteUser) {
    Product product = this.productService.deleteById(deleteUser.getId());
    return "redirect:/admin/product";
  }

  @GetMapping("/admin/product/update/{id}")
  public String getMethodName(@PathVariable long id, Model model) {
    Product product = this.productService.findProductById(id);
    model.addAttribute("product", product);
    return "admin/product/update";
  }

  @PostMapping("/admin/product/update")
  public String postUpdateuserPage(Model model, @ModelAttribute("newUser") Product updatProduct) {
    Product currentUser = this.productService.findProductById(updatProduct.getId());
    if (currentUser != null) {
      currentUser.setName(updatProduct.getName());
      currentUser.setPrice(updatProduct.getPrice());
      currentUser.setDetaildesc(updatProduct.getDetaildesc());
      currentUser.setShortDesc(updatProduct.getShortDesc());
      currentUser.setQuantity(updatProduct.getQuantity());
      currentUser.setFactory(updatProduct.getFactory());
      currentUser.setTarget(updatProduct.getTarget());
      currentUser.setTarget(updatProduct.getTarget());
      // lưu lại currentUser (đã được cập nhật)
      this.productService.handleSaveProduct(currentUser);
    }
    return "redirect:/admin/product";
  }

}
