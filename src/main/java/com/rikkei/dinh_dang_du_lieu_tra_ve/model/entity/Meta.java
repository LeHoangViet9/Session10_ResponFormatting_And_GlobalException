package model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Meta {
    @Id
    @GeneratedValue
    private int id;
    private long totalElements;
    private int totalPages;
    private int currentPage;
    private int pageSize;
}
