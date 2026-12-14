package com.campusconnect.backend.model;

public class ApplicationInfo {
    private String application;
    private String description;
    private String status;
    private String version;

    public ApplicationInfo(String application, String description, String status, String version){
        this.application = application;
        this.description=description;
        this.status = status;
        this.version = version;
    }
    public String getApplication(){
        return application;
    }

    public String getDescription(){
        return description;
    }

    public String getStatus(){
        return status;
    }

    public String getVersion(){
        return version;
    }
}
