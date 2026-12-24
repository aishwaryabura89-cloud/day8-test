
import java.util.Objects;

public class Customer {

    private final String name;
    private final String phone;

    public Customer(String name, String phone) {

        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException(
                    "Phone must have 10 digits"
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
}
