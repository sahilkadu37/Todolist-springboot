package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/todolist")
public class TodolistController {

    @Autowired
    private TodoRepository todoRepository;

    @GetMapping
    public List<ListItem> getAllItems() {
        return todoRepository.findAll();
    }

    @PostMapping
    public ListItem addItem(@RequestBody ListItem item) {
        if (item.getPriority() == null) item.setPriority("Medium");
        return todoRepository.save(item);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ListItem> updateItem(@PathVariable Integer id, @RequestBody ListItem updatedItem) {
        return todoRepository.findById(id)
                .map(item -> {
                    item.setTitle(updatedItem.getTitle());
                    item.setDescription(updatedItem.getDescription());
                    item.setCompleted(updatedItem.isCompleted());
                    item.setPriority(updatedItem.getPriority());
                    return ResponseEntity.ok(todoRepository.save(item));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Integer id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
