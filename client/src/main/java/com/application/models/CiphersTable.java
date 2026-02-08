package com.application.models;

import java.util.Date;

public class CiphersTable
{
    private Integer type;
    private String name;
    private String location;
    private String encryptionType;
    private Boolean password;
    private Boolean fingerprint;
    private Date date;

    public CiphersTable() {
        type=1;
        name="abc.txt";
        location="/Users/Ayush/";
        encryptionType="AES";
        password=true;
        fingerprint=false;
        date=new Date();
    }

    public Integer getType()
    {
        return type;
    }

    public String getName()
    {
        return name;
    }

    public String getLocation()
    {
        return location;
    }

    public String getEncryptionType()
    {
        return encryptionType;
    }

    public Boolean isPassword()
    {
        return password;
    }

    public Boolean isFingerprint()
    {
        return fingerprint;
    }

    public Date getDate()
    {
        return date;
    }
}
