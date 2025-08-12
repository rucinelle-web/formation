package com.example.toudolist;

import com.example.toudolist.Controller.TaskController;
import com.example.toudolist.Dto.TaskDto;
import com.example.toudolist.Entity.Task;
import com.example.toudolist.Services.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class TaskControllerTests {
    private TaskService taskService;
    private TaskController taskController;

    @BeforeEach
    void setUp() {
        // Création d'un mock du service
        taskService = Mockito.mock(TaskService.class);
        // Injection du mock dans le contrôleur
        taskController = new TaskController(taskService);
    }
    @Test
    void testAjouter() {
        // Préparer les données
        TaskDto dto = new TaskDto();
        dto.setName("Test Task");
        dto.setDescription("Description test");

        Task fakeTask = new Task();
        fakeTask.setId(1L);
        fakeTask.setName("Test Task");
        fakeTask.setDescription("Description test");

        // Configurer le mock
        Mockito.when(taskService.ajouter(any(TaskDto.class))).thenReturn(fakeTask);

        // Appeler la méthode à tester
        Task result = taskController.ajouter(dto);

        // Vérifier le résultat
        assertEquals(1L, result.getId());
        assertEquals("Test Task", result.getName());
        assertEquals("Description test", result.getDescription());

        // Vérifier que le service a bien été appelé
        Mockito.verify(taskService, Mockito.times(1)).ajouter(dto);
    }

}
