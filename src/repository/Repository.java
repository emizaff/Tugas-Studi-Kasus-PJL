package repository;
import java.util.List;
    
public interface Repository {
    <T> void tambah(T item);
    <T> List<T> ambilSemua();
} 