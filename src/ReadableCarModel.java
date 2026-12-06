import java.util.List;

public interface ReadableCarModel
{
    List<ReadableCar> getCars();
    void addObserver(ModelObserver observer);
}
