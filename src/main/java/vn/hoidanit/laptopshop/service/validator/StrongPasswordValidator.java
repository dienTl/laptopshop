package vn.hoidanit.laptopshop.service.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StrongPasswordValidator implements ConstraintValidator<StrongPassword, String> {

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) {
      return false; // hoặc return true nếu bạn cho phép null
    }

    // Regex: ít nhất 1 số, 1 chữ thường, 1 chữ hoa, 1 ký tự đặc biệt, dài ≥ 8
    String regex = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!*()]).{8,}$";
    return value.matches(regex);
  }
}
