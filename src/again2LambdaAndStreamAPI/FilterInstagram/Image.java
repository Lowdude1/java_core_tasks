package again2LambdaAndStreamAPI.FilterInstagram;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Image {
    private String name;

    @Override
    public String toString() {
        return  "Image: " + name +
                ", " + description;
    }

    private String description;
}
