package com.apple.android.music.playback.player.mediasource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class IniParser {
    private static final String TAG = "IniParser";
    private InputStream mInputStream;
    private HashMap<String, HashMap<String, String>> mModel = new HashMap<>();

    public IniParser(InputStream inputStream) {
        this.mInputStream = inputStream;
        parse();
    }

    private void parse() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.mInputStream));
            HashMap<String, String> map = null;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return;
                }
                if (!line.startsWith(";") && !line.startsWith("#") && line.trim().length() != 0) {
                    if (line.startsWith("[") && line.endsWith("]")) {
                        String lowerCase = line.replace("[", "").replace("]", "").toLowerCase();
                        HashMap<String, String> map2 = new HashMap<>();
                        this.mModel.put(lowerCase, map2);
                        map = map2;
                    } else if (line.contains("=")) {
                        String[] strArrSplit = line.split("=", 2);
                        String str = strArrSplit[0];
                        map.put(str.toLowerCase(), strArrSplit[1]);
                    }
                }
            }
        } catch (IOException e10) {
            throw new RuntimeException("INI file parsing failed. ", e10);
        }
    }

    public String getSectionKeyValue(String str, String str2) {
        return this.mModel.get(str).get(str2);
    }

    public String[] getSectionKeys(String str) {
        Set<String> setKeySet = this.mModel.get(str).keySet();
        return (String[]) setKeySet.toArray(new String[setKeySet.size()]);
    }
}
