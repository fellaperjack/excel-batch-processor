package com.example.excelbatchprocessor.service;

import com.example.excelbatchprocessor.model.BillHeader;
import com.example.excelbatchprocessor.repository.BillHeaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BillHeaderService {

    @Autowired
    private BillHeaderRepository headerRepository;

    private Map<String, BillHeader> headerCache = new HashMap<>();

    public void loadHeadersIntoCache() {
        headerCache.clear();
        headerRepository.findAll().forEach(header ->
                headerCache.put(header.getInno(), header)
        );
        System.out.println("📥 Loaded " + headerCache.size() + " headers into cache.");
    }

    public int getHeaderCacheSize() {
        return headerCache.size();
    }


    public BillHeader findByInno(String inno) {
        return headerCache.get(inno.trim().toUpperCase());
    }

    public List<String> getHeaderKeys() {
        return new ArrayList<>(headerCache.keySet());
    }
}