package com.learn.journalApp;

import com.learn.journalApp.JournalService.JournalRequest;
import com.learn.journalApp.JournalService.JournalService;
import jakarta.validation.Valid;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/journal")
public class JournalController {

    @Autowired
    private JournalService jservice;

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody JournalRequest request) {

        JournalEntry entry = new JournalEntry();
        entry.setName(request.getName());
        entry.setAge(request.getAge());

        jservice.saveEntry(entry);

        return ResponseEntity.ok(entry);
    }

    @GetMapping
    public List<JournalEntry> getAll(){
        return jservice.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> find(@PathVariable ObjectId id){

        Optional<JournalEntry> entry = jservice.findById(id);

        if(entry.isPresent()){
            return ResponseEntity.ok(entry.get());
        } else {
            return ResponseEntity.status(404).body("Entry not found");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> look(@PathVariable ObjectId id){
        Optional<JournalEntry> entry = jservice.findById(id);

        if(entry.isPresent()){
            jservice.deleteById(id);
            return ResponseEntity.status(200).body("Deleted");
        }
        else{
            return ResponseEntity.status(404).body("Id Not Found");
        }
    }


    @PutMapping("/{id}")
    public JournalEntry updations(@PathVariable ObjectId id, @RequestBody JournalEntry myEntry){

        JournalEntry old = jservice.findById(id).orElse(null);

        if(old != null){
            if(myEntry.getName() != null && !myEntry.getName().isEmpty()){
                old.setName(myEntry.getName());
            }

            if(myEntry.getAge() != 0){
                old.setAge(myEntry.getAge());
            }

            jservice.saveEntry(old);
        }

        return old;
    }

}