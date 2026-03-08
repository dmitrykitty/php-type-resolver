package typeresolver;

import apifortests.*;

import java.util.Arrays;
import java.util.List;

public class TypeResolver {
    private final TypeFactory typeFactory;

    public TypeResolver(TypeFactory typeFactory) {
        this.typeFactory = typeFactory;
    }

    public PhpType inferTypeFromDoc(PhpVariable variable) {
        if (variable == null) {
            throw new IllegalArgumentException("Provided variable is null");
        }

        PhpDocBlock docBlock = variable.getDocBlock();
        if (docBlock == null) {
            return mixedType();
        }

        List<DocTag> tags = docBlock.getTagsByName("var");
        if (tags == null || tags.isEmpty()) {
            return mixedType();
        }

        String commonType = null;

        for (DocTag tag : tags) {
            if(tag == null || tag.getValue() == null ||  tag.getValue().isBlank()) {
                continue;
            }
            String[] pairTypeName = parseTag(tag.getValue());
            if (pairTypeName == null || pairTypeName[0] == null || pairTypeName[0].isBlank()) {
                continue;
            }

            String varName = pairTypeName[1];
            String typeName = pairTypeName[0];

            if(varName != null){
                if(varName.equals(variable.getName())){
                    return parsePhpType(typeName);
                }
            } else if (commonType == null) {
                commonType = typeName;
            }
        }

        return commonType ==  null ? mixedType() : parsePhpType(commonType);
    }

    private PhpType parsePhpType(String phpType) {
        if (phpType == null || phpType.isBlank()) {
            return mixedType();
        }
        String[] split = phpType.split("\\|");

        if (split.length < 2) {
            return typeFactory.createType(split[0].trim());
        }

        List<PhpType> types = Arrays.stream(split)
                .map(String::trim)
                .filter(type -> !type.isEmpty())
                .map(typeFactory::createType)
                .toList();

        if (types.isEmpty()) {
            return mixedType();
        }

        return types.size() == 1 ? types.getFirst() : typeFactory.createUnionType(types);
    }

    private String[] parseTag(String stringTag) {
        if (stringTag == null) {
            return null;
        }

        String trimmed = stringTag.strip();
        if (trimmed.isEmpty()) {
            return null;
        }

        String[] split = trimmed.split("\\s+");

        String[] result = new String[2];
        result[0] = split[0];

        if(split.length > 1 && split[1].startsWith("$")){
            result[1] = split[1];
        }

        return result;
    }

    private PhpType mixedType() {
        return typeFactory.createType("mixed");
    }
}
