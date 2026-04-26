package ss15.bai1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ss15.bai1.model.Todo;

public interface TodoRepository extends JpaRepository<Todo,Long> {
}
