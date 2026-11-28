package N5;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {
    public static final void a(Context context) {
        kotlin.jvm.internal.l.g(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        kotlin.jvm.internal.l.f(databasePath, "getDatabasePath(...)");
        if (databasePath.exists()) {
            M5.r rVarA = M5.r.a();
            String[] strArr = F.f12986a;
            rVarA.getClass();
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            kotlin.jvm.internal.l.f(databasePath2, "getDatabasePath(...)");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            kotlin.jvm.internal.l.f(noBackupFilesDir, "getNoBackupFilesDir(...)");
            String[] strArr2 = F.f12986a;
            int iN = p042bi.G.n(strArr2.length);
            if (iN < 16) {
                iN = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
            for (String str : strArr2) {
                Pair pair = new Pair(new File(databasePath2.getPath() + str), new File(noBackupFilesDir.getPath() + str));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            for (Map.Entry entry : p042bi.H.w(linkedHashMap, new Pair(databasePath2, noBackupFilesDir)).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        M5.r rVarA2 = M5.r.a();
                        String[] strArr3 = F.f12986a;
                        file2.toString();
                        rVarA2.getClass();
                    }
                    if (file.renameTo(file2)) {
                        file.toString();
                        file2.toString();
                    } else {
                        file.toString();
                        file2.toString();
                    }
                    M5.r rVarA3 = M5.r.a();
                    String[] strArr4 = F.f12986a;
                    rVarA3.getClass();
                }
            }
        }
    }
}
