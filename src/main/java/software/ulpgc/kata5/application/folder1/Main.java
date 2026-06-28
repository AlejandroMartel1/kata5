package software.ulpgc.kata5.application.folder1;

import software.ulpgc.kata5.application.folder2.DesktopBuilder;
import software.ulpgc.kata5.application.folder2.MovieDeserializer;

public class Main {
        public static void main(String[] args) {
            DesktopBuilder.with(new RemoteStore(MovieDeserializer::fromTsv))
                    .display()
                    .setVisible(true);
        }
}
