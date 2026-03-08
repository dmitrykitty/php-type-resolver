package apifortests;

import java.util.List;

public class TypeFactory {
    public PhpType createType(String typeName){
        return new PhpType(typeName);
    }
    public UnionType createUnionType(List<PhpType> phpTypes){
        return new UnionType(phpTypes);
    }
}
