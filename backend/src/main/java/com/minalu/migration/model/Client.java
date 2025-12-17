package com.minalu.migration.model;

public class Client {

    private Long id;
    private String name;
    private boolean migrated;

    public Client(Long id, String name) {
        this.id = id;
        this.name = name;
        this.migrated = false;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isMigrated() {
        return migrated;
    }

    public void setMigrated(boolean migrated) {
        this.migrated = migrated;
    }
}
