import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {

        Folder folder1 = new SimpleFolder("folder1", "MEDIUM");
        Folder folder2 = new SimpleFolder("folder2", "SMALL");
        List<Folder> subFolders = new ArrayList<>();
        subFolders.add(folder1);
        subFolders.add(folder2);
        Folder folder3 = new CompositeFolder("folder3", "LARGE", subFolders);
        Folder folder4 = new SimpleFolder("folder4", "MEDIUM");
        List<Folder> subFolders2 = new ArrayList<>();
        subFolders2.add(folder3);
        subFolders2.add(folder4);
        Folder folder5 = new CompositeFolder("folder5", "LARGE", subFolders2);
        Folder folder6 = new SimpleFolder("folder6", "MEDIUM");
        List<Folder> allFolders = new ArrayList<>();
        allFolders.add(folder5);
        allFolders.add(folder6);
        FileCabinet cabinet = new FileCabinet(allFolders);

        System.out.println("Size of file cabinet " + cabinet.count());
        for (Folder f : cabinet.findFoldersBySize("MEDIUM")) {
            System.out.println(f.getName());
        }
        Optional<Folder> found = cabinet.findFolderByName("folder5");
        found.ifPresent(f -> System.out.println(f.getName()));
    }
}