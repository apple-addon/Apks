package p279N5;

import android.content.Context;
import bi.C10055G;
import bi.C10056H;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: N5.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3850E {
    /* JADX INFO: renamed from: a */
    public static final void m5944a(Context context) {
        C19981l.m26525g(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        C19981l.m26524f(databasePath, "getDatabasePath(...)");
        if (databasePath.exists()) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            String[] strArr = C3851F.f13149a;
            abstractC3639rM5643a.getClass();
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            C19981l.m26524f(databasePath2, "getDatabasePath(...)");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            C19981l.m26524f(noBackupFilesDir, "getNoBackupFilesDir(...)");
            String[] strArr2 = C3851F.f13149a;
            int iM14317n = C10055G.m14317n(strArr2.length);
            if (iM14317n < 16) {
                iM14317n = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
            for (String str : strArr2) {
                Pair pair = new Pair(new File(databasePath2.getPath() + str), new File(noBackupFilesDir.getPath() + str));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            for (Map.Entry entry : C10056H.m14328w(linkedHashMap, new Pair(databasePath2, noBackupFilesDir)).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
                        String[] strArr3 = C3851F.f13149a;
                        file2.toString();
                        abstractC3639rM5643a2.getClass();
                    }
                    if (file.renameTo(file2)) {
                        file.toString();
                        file2.toString();
                    } else {
                        file.toString();
                        file2.toString();
                    }
                    AbstractC3639r abstractC3639rM5643a3 = AbstractC3639r.m5643a();
                    String[] strArr4 = C3851F.f13149a;
                    abstractC3639rM5643a3.getClass();
                }
            }
        }
    }
}
