package com.example.studentinfo;

import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.List;
import java.util.ArrayList;

import com.example.studentinfo.model.Module;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;


public class ModuleRepository {
    private static final String MODULES_PATH = "src/main/resources/data/modules.json";
    private final Gson gson = new Gson();
    private final Type listType = new TypeToken<List<Module>>() {}.getType();
    private List<Module> modules = new ArrayList<>();

    public ModuleRepository() {
        loadModules();
    }

    private void loadModules() {
        try (Reader reader = new FileReader(MODULES_PATH)) {
            List<Module> loaded = gson.fromJson(reader, listType);
            modules = (loaded != null) ? loaded : new ArrayList<>();
        } catch (IOException e) {
            modules = new ArrayList<>();
            System.out.println("ModuleRepository: starting with empty modules (reason: " + e.getMessage() + ")");
        }
    }

    public List<Module> getModules() {
        return modules;
    }
}
