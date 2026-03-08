package apifortests;

import java.util.Objects;

public class PhpType {
    private final String name;

    public PhpType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PhpType phpType)) return false;
        return Objects.equals(name, phpType.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
