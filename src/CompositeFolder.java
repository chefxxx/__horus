import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

interface MultiFolder extends Folder {
    List<Folder> getFolders();
}

public class CompositeFolder implements MultiFolder {
    private final String name;
    private final String size;
    private final List<Folder> subFolders;

    public CompositeFolder(String name, String size, List<Folder> subFolders) {
        this.name = name;
        this.size = size;
        this.subFolders = subFolders;
    }

    @Override
    public List<Folder> getFolders() {
        return subFolders;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getSize() {
        return size;
    }
}
