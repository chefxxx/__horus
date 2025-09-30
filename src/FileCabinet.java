import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

interface Cabinet {
    // returns any element of given name
    Optional<Folder> findFolderByName(String name);
    // returns all folders of given size
    List<Folder> findFoldersBySize(String size);
    // returns count fo all objects
    int count();
}

public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    public FileCabinet(List<Folder> allFolders) {
        this.folders = allFolders;
    }

    private Stream<Folder> flatten(Folder folder) {
        if (folder instanceof MultiFolder) {
            MultiFolder multi = (MultiFolder) folder;
            return Stream.concat(
                    Stream.of(folder),
                    multi.getFolders().stream().flatMap(this::flatten)
            );
        } else {
            return Stream.of(folder);
        }
    }

    @Override
    public Optional<Folder> findFolderByName(String name) {
        return folders.stream().flatMap(this::flatten)
                .filter(folder -> folder.getName().equals(name))
                .findAny();
    }

    @Override
    public List<Folder> findFoldersBySize(String size) {
        return folders.stream().flatMap(this::flatten)
                .filter(folder -> Objects.equals(folder.getSize(), size))
                .collect(Collectors.toList());
    }

    @Override
    public int count() {
        return (int) folders.stream().flatMap(this::flatten)
                .count();
    }
}