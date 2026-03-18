package com.learn.journalApp.JournalService;

import com.learn.journalApp.JournalRepository.JournalRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import com.learn.journalApp.JournalEntry;

@Service
public class JournalService {

    @Autowired
    private JournalRepository repository;

    public void saveEntry(JournalEntry myEntry) {
        repository.save(myEntry);
    }

    public List<JournalEntry> getAll(){
        return repository.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id) {
        return repository.findById(id);
    }

    public void deleteById(ObjectId id) {
        repository.deleteById(id);
    }


}