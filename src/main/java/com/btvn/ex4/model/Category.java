package com.btvn.ex4.model;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "categories")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100, unique = true)
    private String name;

    // Quan hệ One-to-Many: Một danh mục có nhiều loại thuốc
    // mappedBy: Trỏ về thuộc tính 'category' trong class Medicine
    // cascade = CascadeType.ALL: Để khi lưu/xóa danh mục, các thuốc bên trong cũng bị ảnh hưởng
    // orphanRemoval = true: Nếu xóa một thuốc khỏi danh sách, thuốc đó bị xóa khỏi DB
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Medicine> medicines = new ArrayList<>();

    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
        medicine.setCategory(this);
    }

    public void removeMedicine(Medicine medicine) {
        medicines.remove(medicine);
        medicine.setCategory(null);
    }
}
