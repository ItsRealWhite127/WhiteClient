package com.whiteclient;

import com.whiteclient.module.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> modules = new ArrayList<>();

    public static void init() {
        modules.add(new HitboxModule());
        modules.add(new ReachModule());
        modules.add(new FlyModule());
    }
}
