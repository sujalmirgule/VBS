package com.vbs.demo.repositories;

import com.vbs.demo.models.History;

import java.util.List;

public interface HistoryRepo {
    List<History> findAll();
}
