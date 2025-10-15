package vn.hoidanit.laptopshop.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;
import vn.hoidanit.laptopshop.domain.Cart;
import vn.hoidanit.laptopshop.domain.CartDetail;
import vn.hoidanit.laptopshop.domain.Product;
import vn.hoidanit.laptopshop.domain.User;
import vn.hoidanit.laptopshop.repository.CartDetailRepository;
import vn.hoidanit.laptopshop.repository.CartRepository;
import vn.hoidanit.laptopshop.repository.ProductRepository;
import vn.hoidanit.laptopshop.repository.RoleRepository;

@Service
public class ProductService {

  private final RoleRepository roleRepository;

  private final ProductRepository productRepository;

  private final CartRepository cartRepository;
  private final CartDetailRepository cartDetailRepository;
  private final UserSevice userSevice;

  public ProductService(ProductRepository productRepository, RoleRepository roleRepository,
      CartRepository cartRepository, CartDetailRepository cartDetailRepository, UserSevice userSevice) {
    this.productRepository = productRepository;
    this.roleRepository = roleRepository;
    this.cartRepository = cartRepository;
    this.cartDetailRepository = cartDetailRepository;
    this.userSevice = userSevice;
  }

  public Product handleSaveProduct(Product product1) {
    Product product = this.productRepository.save(product1);
    return product;
  }

  public List<Product> getAllProduct() {
    return this.productRepository.findAll();
  }

  public Product findProductById(long id) {
    return this.productRepository.findById(id);
  }

  public Product deleteById(long id) {
    return this.productRepository.deleteById(id);
  }

  public void handleAddProductToCart(String email, long productId, HttpSession session) {

    // check user đã có cart chưa ?nếu chưa tạo mới
    User user = this.userSevice.getUserByEmail(email);
    if (user != null) {
      Cart cart = this.cartRepository.findByUser(user);
      if (cart == null) {
        // tạo mới
        Cart newCart = new Cart();
        newCart.setUser(user);
        newCart.setSum(1);
        cart = (Cart) this.cartRepository.save(newCart);
      }
      // save cart
      // tìm product by id
      Optional<Product> productOptional = Optional.ofNullable(this.productRepository.findById(productId));
      if (productOptional.isPresent()) {
        Product realProduct = productOptional.get();
        // check xem có sp đấy chưa
        CartDetail oDetail = this.cartDetailRepository.findByCartAndProduct(cart, realProduct);
        if (oDetail == null) {
          CartDetail cartDetail = new CartDetail();
          cartDetail.setCart(cart);
          cartDetail.setProduct(realProduct);
          cartDetail.setPrice(realProduct.getPrice());
          cartDetail.setQuantity(1);
          this.cartDetailRepository.save(cartDetail);
          // update cartsum
          int s = cart.getSum() + 1;
          cart.setSum(s);
          this.cartRepository.save(cart);
          session.setAttribute("sum", s);
        } else {
          oDetail.setQuantity(oDetail.getQuantity() + 1);
          this.cartDetailRepository.save(oDetail);
        }

      }

    }
  }

}
