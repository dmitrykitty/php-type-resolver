package apifortests;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class UnionType extends PhpType {
    private final List<PhpType> types;

    public UnionType(List<PhpType> types) {
        super(buildName(types));
        this.types = new ArrayList<>(types);
    }

    public List<PhpType> getTypes() {
        return new ArrayList<>(types);
    }

    private static String buildName(List<PhpType> types) {
        return types.stream()
                .map(PhpType::getName)
                .collect(Collectors.joining("|"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UnionType unionType)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(types, unionType.types);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), types);
    }
}

