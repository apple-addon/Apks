package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.bytedeco.javacpp.Loader;
import p000A.C0002c;
import p133G3.C1491f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CommandExecutor {
    final Logger logger;

    public CommandExecutor(Logger logger) {
        this.logger = logger;
    }

    public int executeCommand(List<String> list, File file, Map<String, String> map) throws InterruptedException, IOException {
        String strM10d;
        boolean zStartsWith = Loader.getPlatform().startsWith("windows");
        int i10 = 0;
        while (true) {
            strM10d = "";
            if (i10 >= list.size()) {
                break;
            }
            String str = list.get(i10);
            strM10d = str != null ? str : "";
            if (strM10d.trim().isEmpty() && zStartsWith) {
                strM10d = "\"\"";
            }
            list.set(i10, strM10d);
            i10++;
        }
        for (String str2 : list) {
            boolean z10 = str2.indexOf(" ") > 0 || str2.isEmpty();
            if (z10) {
                StringBuilder sbM2562c = C1491f.m2562c(strM10d);
                sbM2562c.append(zStartsWith ? "\"" : "'");
                strM10d = sbM2562c.toString();
            }
            String strM10d2 = C0002c.m10d(strM10d, str2);
            if (z10) {
                StringBuilder sbM2562c2 = C1491f.m2562c(strM10d2);
                sbM2562c2.append(zStartsWith ? "\"" : "'");
                strM10d2 = sbM2562c2.toString();
            }
            strM10d = C0002c.m10d(strM10d2, " ");
        }
        this.logger.info(strM10d);
        ProcessBuilder processBuilder = new ProcessBuilder(list);
        if (file != null) {
            processBuilder.directory(file);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    processBuilder.environment().put(entry.getKey(), entry.getValue());
                }
            }
        }
        return processBuilder.inheritIO().start().waitFor();
    }
}
