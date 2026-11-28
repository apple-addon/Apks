package org.bytedeco.javacpp.tools;

import A.c;
import G3.f;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.bytedeco.javacpp.Loader;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class CommandExecutor {
    final Logger logger;

    public CommandExecutor(Logger logger) {
        this.logger = logger;
    }

    public int executeCommand(List<String> list, File file, Map<String, String> map) throws InterruptedException, IOException {
        String strD;
        boolean zStartsWith = Loader.getPlatform().startsWith("windows");
        int i10 = 0;
        while (true) {
            strD = "";
            if (i10 >= list.size()) {
                break;
            }
            String str = list.get(i10);
            strD = str != null ? str : "";
            if (strD.trim().isEmpty() && zStartsWith) {
                strD = "\"\"";
            }
            list.set(i10, strD);
            i10++;
        }
        for (String str2 : list) {
            boolean z10 = str2.indexOf(" ") > 0 || str2.isEmpty();
            if (z10) {
                StringBuilder sbC = f.c(strD);
                sbC.append(zStartsWith ? "\"" : "'");
                strD = sbC.toString();
            }
            String strD2 = c.d(strD, str2);
            if (z10) {
                StringBuilder sbC2 = f.c(strD2);
                sbC2.append(zStartsWith ? "\"" : "'");
                strD2 = sbC2.toString();
            }
            strD = c.d(strD2, " ");
        }
        this.logger.info(strD);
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
