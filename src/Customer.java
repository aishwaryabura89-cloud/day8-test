Import java.util.Objects;

public class Customer {

    private String name;
    private String phone;

    public Customer(String name, String phone)
            throws InvalidPhoneException {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Customer name cannot be empty"
            );
        }

        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new InvalidPhoneException(
                    "Phone number must contain exactly 10 digits"
            );
        }

        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Customer)) {
            return false;
        }

        Customer other = (Customer) obj;

        return phone.equals(other.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(phone);
    }

    @Override
    public String toString() {
        return name + " (" + phone + ")";
    }
}
