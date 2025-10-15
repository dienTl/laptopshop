package vn.hoidanit.laptopshop.domain;

import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import vn.hoidanit.laptopshop.service.validator.StrongPassword;

@Entity
@Table(name = "users")
public class User {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;

  // ----------- EMAIL -----------
  @NotBlank()
  @Email(message = "Email không hợp lệ", regexp = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$")
  private String email;

  @NotBlank()
  @Size(min = 6, max = 100)
  @StrongPassword()
  private String password;

  // ----------- FULL NAME -----------
  @NotBlank(message = "Họ tên không được để trống")
  @Size(min = 2, max = 50, message = "Họ tên phải có ít nhất 2 ký tự")
  private String fullName;

  // ----------- ADDRESS -----------
  @Size(max = 200, message = "Địa chỉ tối đa 200 ký tự")
  private String address;

  // ----------- PHONE -----------
  @Pattern(regexp = "^(0|\\+84)[0-9]{9}$", message = "Số điện thoại không hợp lệ")
  private String phone;

  private String avatar;

  @OneToOne(mappedBy = "user")
  private Cart cart;
  // ----------- RELATIONSHIPS -----------
  @ManyToOne
  @JoinColumn(name = "role_id")
  private Role role;

  @OneToMany(mappedBy = "user")
  private List<Order> orders;

  // ----------- GETTER/SETTER -----------

  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = fullName;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }

  public String getPhone() {
    return phone;
  }

  public void setPhone(String phone) {
    this.phone = phone;
  }

  public String getAvatar() {
    return avatar;
  }

  public void setAvatar(String avatar) {
    this.avatar = avatar;
  }

  public Role getRole() {
    return role;
  }

  public void setRole(Role role) {
    this.role = role;
  }

  public List<Order> getOrders() {
    return orders;
  }

  public void setOrders(List<Order> orders) {
    this.orders = orders;
  }

  public Cart getCart() {
    return cart;
  }

  public void setCart(Cart cart) {
    this.cart = cart;
  }
}
