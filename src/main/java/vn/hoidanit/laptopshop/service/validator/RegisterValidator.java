package vn.hoidanit.laptopshop.service.validator;

import org.springframework.stereotype.Service;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import vn.hoidanit.laptopshop.domain.dto.RegisterDTO;
import vn.hoidanit.laptopshop.service.UserSevice;

@Service
public class RegisterValidator implements ConstraintValidator<RegisterChecked, RegisterDTO> {
  public final UserSevice userSevice;

  public RegisterValidator(UserSevice userSevice) {
    this.userSevice = userSevice;
  }

  @Override
  public boolean isValid(RegisterDTO user, ConstraintValidatorContext context) {
    boolean valid = true;

    // check if password fields match
    if (!user.getPassword().equals(user.getConfirmPassword())) {
      context.buildConstraintViolationWithTemplate("Không khớp với password")
          .addPropertyNode("confirmPassword")
          .addConstraintViolation()
          .disableDefaultConstraintViolation();
      valid = false;
    }

    // end check if password

    // check email exist
    if (this.userSevice.checkEmailExist(user.getEmail())) {
      context.buildConstraintViolationWithTemplate("Email đã tồn tại")
          .addPropertyNode("email")
          .addConstraintViolation()
          .disableDefaultConstraintViolation();
      valid = false;
    }
    return valid;
  }

}
