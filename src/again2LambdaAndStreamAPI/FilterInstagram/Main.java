package again2LambdaAndStreamAPI.FilterInstagram;

import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        Image img = new Image("photo.jpg", "original");

        Function<Image, Image> blur = image ->
                new Image(
                        image.getName(),
                        image.getDescription() + " + blur");

        Function<Image, Image> bright = image ->
                new Image(
                        image.getName(),
                        image.getDescription() + " + bright");

        Image r1 = FilterProcessor.applyFilter(img, blur);

        Function<Image, Image> combineImg = FilterProcessor.combineFilters(blur, bright);

        Image r2 = FilterProcessor.applyFilter(img, combineImg);

        System.out.println(r1);
        System.out.println(r2);
    }
}
