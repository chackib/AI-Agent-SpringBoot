package com.chakib.aiagent.tools;

import com.chakib.aiagent.model.Task;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class TaskTools {

    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Tool(description = """
        Create a new task.
        Use this when the user asks to add, create, remember,
        or schedule something they need to do.
        """)
    public Task createTask(String description) {
        long id = sequence.incrementAndGet();
        Task task = new Task(id, description, false);

        tasks.put(id, task);

        return task;
    }

    @Tool(description = """
        Return all existing tasks.
        Use this when the user asks to see, list, or review their tasks.
        """)
    public List<Task> listTasks() {
        return tasks.values()
            .stream()
            .sorted((first, second) ->
                Long.compare(first.id(), second.id()))
            .toList();
    }

    @Tool(description = """
        Mark a task as completed.
        The task ID must come from the task list or the user.
        """)
    public String completeTask(long taskId) {
        Task existing = tasks.get(taskId);

        if (existing == null) {
            return "Task " + taskId + " was not found.";
        }

        tasks.put(
            taskId,
            new Task(
                existing.id(),
                existing.description(),
                true
            )
        );

        return "Task " + taskId + " was completed.";
    }
}