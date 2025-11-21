package com.taskmanagement.entity;

import com.taskmanagement.enums.TaskStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên công việc không được để trống")
    @Size(min = 3, max = 50, message = "Tên phải từ 3 đến 50 ký tự")
    private String name;

    @Column(length = 500)
    private String description;

    @Min(value = 1, message = "Giờ phải lớn hơn hoặc bằng 1")
    @Max(value = 200, message = "Giờ không vượt quá 200")
    private Integer hours;

    private String image;

    @Enumerated(EnumType.STRING)
    private TaskStatus status;

}

