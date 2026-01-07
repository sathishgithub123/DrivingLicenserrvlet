package com.codegnan.service;

import java.util.List;

import com.codegnan.dto.License;

public interface LicenseService {

    String addLicense(License license);

    License getLicenseById(int licNo);

    List<License> getAllLicenses();

    String updateLicense(License license);

    String deleteLicense(int licNo);
}
