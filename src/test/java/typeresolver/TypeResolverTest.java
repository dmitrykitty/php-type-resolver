package typeresolver;

import apifortests.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TypeResolverTest {

    @Test
    void shouldInferCommonType() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpDocBlock docBlock = new PhpDocBlock(List.of("@var User"));
        PhpVariable variable = new PhpVariable(docBlock, "$user");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertEquals(new PhpType("User"), result);
    }

    @Test
    void shouldInferUnionType() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpDocBlock docBlock = new PhpDocBlock(List.of("@var string|int"));
        PhpVariable variable = new PhpVariable(docBlock, "$id");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertAll(
                () -> assertInstanceOf(UnionType.class, result),
                () -> assertEquals(new UnionType(List.of(
                        new PhpType("string"),
                        new PhpType("int")
                )), result)
        );
    }

    @Test
    void shouldInferNamedTagType() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpDocBlock docBlock = new PhpDocBlock(List.of("@var Logger $log"));
        PhpVariable variable = new PhpVariable(docBlock, "$log");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertEquals(new PhpType("Logger"), result);
    }

    @Test
    void shouldReturnMixedWhenTagIsForDifferentVariable() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpDocBlock docBlock = new PhpDocBlock(List.of("@var Admin $adm"));
        PhpVariable variable = new PhpVariable(docBlock, "$guest");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertEquals(new PhpType("mixed"), result);
    }

    @Test
    void shouldPickMatchingTagFromMultipleTags() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpDocBlock docBlock = new PhpDocBlock(List.of(
                "@var int $id",
                "@var string $name"
        ));
        PhpVariable variable = new PhpVariable(docBlock, "$name");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertEquals(new PhpType("string"), result);
    }

    @Test
    void shouldPickMatchingTagFromCommonAndEqualsTags() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpDocBlock docBlock = new PhpDocBlock(List.of(
                "@var Logger",
                "@var int $id",
                "@var string $name"
        ));
        PhpVariable variable = new PhpVariable(docBlock, "$name");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertEquals(new PhpType("string"), result);
    }

    @Test
    void shouldReturnMixedWhenNoDocBlockExists() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpVariable variable = new PhpVariable(null, "$user");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertEquals(new PhpType("mixed"), result);
    }

    @Test
    void shouldReturnMixedWhenNoVarTagsExist() {
        TypeResolver resolver = new TypeResolver(new TypeFactory());

        PhpDocBlock docBlock = new PhpDocBlock(List.of("@param User $user"));
        PhpVariable variable = new PhpVariable(docBlock, "$user");

        PhpType result = resolver.inferTypeFromDoc(variable);

        assertEquals(new PhpType("mixed"), result);
    }
}