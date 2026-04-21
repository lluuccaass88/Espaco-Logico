package app.tcc.enums;

import java.util.Objects;

public enum Role {
  STUDENT(1), TEACHER(2);

  public final Integer codigo;

  Role(Integer codigo) {
    this.codigo = codigo;
  }

  public static Role valueOfCodigo(Integer codigo) {
    for (Role c : values()) {
      if (Objects.equals(c.codigo, codigo)) {
        return c;
      }
    }
    return null;
  }
}
