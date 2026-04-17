package again2LambdaAndStreamAPI.FilterInstagram;

import java.util.function.Function;

public class FilterProcessor {
    public static Image applyFilter(Image image, Function<Image, Image> filter) {
        return filter.apply(image);
    }

    public static Function<Image, Image> combineFilters(
            Function<Image, Image> f1,
            Function<Image, Image> f2
            ) {
        return image -> f2.apply(f1.apply(image));
    }
}
