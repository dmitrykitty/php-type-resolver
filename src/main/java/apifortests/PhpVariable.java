package apifortests;

public record PhpVariable(PhpDocBlock phpDocBlock, String name) {

    public PhpDocBlock getDocBlock() {
        return phpDocBlock;
    }

    public String getName() {
        return name;
    }
}
