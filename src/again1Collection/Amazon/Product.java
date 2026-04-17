package again1Collection.Amazon;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {
    private int id;
    private String name;
    private Category category;

    @Override
    public String toString() {
        return "id:" + id +
                ", name:" + name +
                ", category:" + category;
    }
}
