package org.example.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.example.model.Upgrade;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class UpgradeService {

    private static final String UPGRADE_PATH = "/upgrades.json";

    public List<Upgrade> loadUpgrades(){
        try {
            Gson gson = new Gson();

            InputStream inputStream = getClass().getResourceAsStream(UPGRADE_PATH);

            if (inputStream == null) {
                System.err.println("Não foi possível localizar o upgrades.json");
                return Collections.emptyList();
            }

            Reader reader = new InputStreamReader(inputStream);

            Type upgradeListType = new TypeToken<List<Upgrade>>(){}.getType();

            return gson.fromJson(reader, upgradeListType);

        } catch (Exception exception) {
            exception.printStackTrace();
            return Collections.emptyList();
        }
    }
}
