package com.github.marciokleber.timeorchestator;

import com.github.marciokleber.timeorchestator.domain.Scheduling;
import com.github.marciokleber.timeorchestator.domain.Task;
import com.github.marciokleber.timeorchestator.domain.TypeTask;
import com.github.marciokleber.timeorchestator.repository.SchedulingRepository;
import com.github.marciokleber.timeorchestator.repository.TaskRepository;
import com.github.marciokleber.timeorchestator.repository.TypeTaskRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AuditingEntityTests {

    private final SchedulingRepository schedulingRepository;
    private final TaskRepository taskRepository;
    private final TypeTaskRepository typeTaskRepository;

    @Autowired
    public AuditingEntityTests(SchedulingRepository schedulingRepository, TaskRepository taskRepository, TypeTaskRepository typeTaskRepository){
        this.schedulingRepository = schedulingRepository;
        this.taskRepository = taskRepository;
        this.typeTaskRepository = typeTaskRepository;
    }

    @Test
    void AuditingEntityScheduling() {
        Scheduling scheduling = schedulingRepository.save(new Scheduling());
        Assertions.assertAll(
                () -> Assertions.assertNotNull(scheduling.getId()),
                () -> Assertions.assertNotNull(scheduling.getCreatedAt()),
                () -> Assertions.assertNotNull(scheduling.getUpdatedAt())
        );
    }

    @Test
    void AuditingEntityTask() {
        Task task = taskRepository.save(new Task());
        Assertions.assertAll(
                () -> Assertions.assertNotNull(task.getId()),
                () -> Assertions.assertNotNull(task.getCreatedAt()),
                () -> Assertions.assertNotNull(task.getUpdatedAt())
        );
    }

    @Test
    void AuditingEntityTypeTask() {
        TypeTask typeTask = typeTaskRepository.save(new TypeTask());
        Assertions.assertAll(
                () -> Assertions.assertNotNull(typeTask.getId()),
                () -> Assertions.assertNotNull(typeTask.getCreatedAt()),
                () -> Assertions.assertNotNull(typeTask.getUpdatedAt())
        );
    }

}
