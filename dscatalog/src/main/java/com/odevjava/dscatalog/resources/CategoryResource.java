package com.odevjava.dscatalog.resources;

import com.odevjava.dscatalog.entities.Categoty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/categories")
public class CategoryResource {

    @GetMapping
    public ResponseEntity<List<Categoty>> findAll() {
        List<Categoty> list = new ArrayList<>();
        list.add(new Categoty(1L, "Books"));
        list.add(new Categoty(2L, "ELectronics"));
        return ResponseEntity.ok().body(list);
    }
}
