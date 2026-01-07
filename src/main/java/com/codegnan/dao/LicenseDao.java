package com.codegnan.dao;

import java.util.List;

import com.codegnan.dto.License;

public interface LicenseDao {

    String save(License license);

    License findById(int licNo);

    List<License> findAll();

    String update(License license);

    String deleteById(int licNo);
}
