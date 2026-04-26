package ss15.bai1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ss15.bai1.model.Todo;
import ss15.bai1.repository.TodoRepository;

@Controller
@RequiredArgsConstructor
public class TodoController {
    private final TodoRepository todoRepository;

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("todos",todoRepository.findAll());
        model.addAttribute("todo",new Todo());
        return "home";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("todo") Todo todo,
                       BindingResult result,
                       Model model) {

        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "home";
        }

        todoRepository.save(todo);
        return "redirect:/";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("todo") Todo todo,
                       BindingResult result,
                       Model model,
                       RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());
            return "home";
        }

        todoRepository.save(todo);

        redirectAttributes.addFlashAttribute("message", "Lưu thành công!");
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        java.util.Optional<Todo> optional = todoRepository.findById(id);

        if (optional.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Không tìm thấy task!");
            return "redirect:/";
        }

        model.addAttribute("todo", optional.get());
        model.addAttribute("todos", todoRepository.findAll());
        return "home"; // reuse form
    }

    // 👉 DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        if (!todoRepository.existsById(id)) {
            redirectAttributes.addFlashAttribute("message", "Task không tồn tại!");
            return "redirect:/";
        }

        todoRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Xóa thành công!");
        return "redirect:/";
    }
}
