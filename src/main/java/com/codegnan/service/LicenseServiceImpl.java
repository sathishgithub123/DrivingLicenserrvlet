package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.LicenseDao;
import com.codegnan.dao.LicenseDaoImpl;
import com.codegnan.dto.License;

public class LicenseServiceImpl implements LicenseService {

    LicenseDao dao = new LicenseDaoImpl();

    @Override
    public String addLicense(License license) {
        return dao.save(license);
    }

    @Override
    public License getLicenseById(int licNo) {
        return dao.findById(licNo);
    }

    @Override
    public List<License> getAllLicenses() {
        return dao.findAll();
    }

    @Override
    public String updateLicense(License license) {
        return dao.update(license);
    }

    @Override
    public String deleteLicense(int licNo) {
        return dao.deleteById(licNo);
    }
}