package com.application.models;

import java.util.Date;

public class CiphersDB
{
    private String id;
    private String type;
    private String name;
    private String path;
    private String extension;
    private String encryption;
    private boolean password;
    private boolean fingerprint;
    private Date date;


    public CiphersDB(String id, String type, String name, String path, String extension, String encryption)
    {
        this.id = id;
        this.type = type;
        this.name = name;
        this.path = path;
        this.extension = extension;
        this.encryption = encryption;
        this.date = new Date();
        this.password = false;
        this.fingerprint = false;
    }

    public void setPassword(boolean password) {
        this.password=password;
    }
    public void setFingerprint(boolean fingerprint) {
        this.fingerprint=fingerprint;
    }


    public boolean save() {
        try {

        } catch (Exception e) {

        }
        return false;
    }
}
