package com.whiteclient.module;

public class Module {
    public String name;
    public boolean toggled;
    public int key;
    public String category;

    public Module(String name, String category, int key) {
        this.name = name;
        this.category = category;
        this.key = key;
        this.toggled = false;
    }

    public void toggle() {
        this.toggled = !this.toggled;
        onToggle();
    }

    public void onToggle() {}
}
