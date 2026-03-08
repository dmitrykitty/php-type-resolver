package apifortests;

import java.util.List;

public record PhpDocBlock(List<String> docBlock) {
    public List<DocTag> getTagsByName(String name) {
        return docBlock.stream()
                .map(String::strip)
                .filter(line -> line.startsWith("@" + name))
                .map(line -> {
                    String tagName = line.split("\\s+")[0];
                    String value = line.substring(tagName.length()).strip();
                    return new DocTag(value);
                })
                .toList();
    }
}
