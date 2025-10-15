package vn.hoidanit.laptopshop.service;

import java.util.List;

import org.springframework.stereotype.Service;

import vn.hoidanit.laptopshop.domain.Cart;
import vn.hoidanit.laptopshop.domain.CartDetail;
import vn.hoidanit.laptopshop.domain.Role;
import vn.hoidanit.laptopshop.domain.User;
import vn.hoidanit.laptopshop.domain.dto.RegisterDTO;
import vn.hoidanit.laptopshop.repository.RoleRepository;
import vn.hoidanit.laptopshop.repository.UserRepository;

@Service
public class UserSevice {
  private final UserRepository userRepository;
  private final RoleRepository roleRepository;

  public UserSevice(UserRepository userRepository, RoleRepository roleRepository) {
    this.userRepository = userRepository;
    this.roleRepository = roleRepository;
  }

  public List<User> getAllUsers() {
    return this.userRepository.findAll();
  }

  public User getUserById(long id) {
    return this.userRepository.findById(id);
  }

  public User handeSaveUser(User user) {
    User User = this.userRepository.save(user);
    return User;
  }

  public void deleteById(long id) {
    this.userRepository.deleteById(id);
  }

  public Role getRoleByName(String Name) {
    return this.roleRepository.findByName(Name);
  }

  public List<Role> getAllRole() {
    return this.roleRepository.findAll();
  }

  public User registerDTOtoUser(RegisterDTO registerDTO) {
    User user = new User();
    user.setFullName(registerDTO.getFirstName() + " " + registerDTO.getLastName());
    user.setEmail(registerDTO.getEmail());
    user.setPassword(registerDTO.getPassword());

    return user;
  }

  public boolean checkEmailExist(String email) {
    return this.userRepository.existsByEmail(email);
  }

  public User getUserByEmail(String email) {
    return this.userRepository.findByEmail(email);
  }

}
