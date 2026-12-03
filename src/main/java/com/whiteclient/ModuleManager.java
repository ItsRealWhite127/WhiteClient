
package com.whiteclient;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    public static final List<com.whiteclient.module.Module> modules =
            new ArrayList<>();

    public static void init() {
        modules.clear();
    }
}
