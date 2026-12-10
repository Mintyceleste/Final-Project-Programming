package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@ToString
@EqualsAndHashCode
@Getter
public class Address {
    private Integer streetNo;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

  public enum Province {
       AB, BC, MB, NB, NL, NS, ON, PE, QC, SK, NT, NU, YT
  }

    /**
     * checks if postal code is valid of length 6 and is either a digit or a number
     * @param postalCode the input postalCode
     * @return true or false if it is a postal code or not
     */
  public static boolean isPostalCodeValid(String postalCode) {
      if (postalCode == null || postalCode.length() != 6) {
          return false;
      }
      for (int i = 0; i < postalCode.length(); i++) {
          if (i % 2 == 0) {
              if (!Character.isLetter(postalCode.charAt(i))) {
                  return false;
              }
          } else {
              if (!Character.isDigit(postalCode.charAt(i))) {
                  return false;
              }
          }
      }

      return true;
  }

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = null;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * sets the postal code if true if not its null
     * @param postalCode the input postal code
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.postalCode = null;
        }
    }
}
