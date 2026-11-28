package p038Bg;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import sg.C23203g;
import vg.C23789h;

/* JADX INFO: renamed from: Bg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0402g {

    /* JADX INFO: renamed from: a */
    public final String f1422a;

    /* JADX INFO: renamed from: b */
    public final File f1423b;

    /* JADX INFO: renamed from: c */
    public final File f1424c;

    /* JADX INFO: renamed from: d */
    public final File f1425d;

    /* JADX INFO: renamed from: e */
    public final File f1426e;

    /* JADX INFO: renamed from: f */
    public final File f1427f;

    /* JADX INFO: renamed from: g */
    public final File f1428g;

    public C0402g(Context context) {
        String string;
        String strMo31539c = C23203g.f77432a.m29498c(context).mo31539c();
        this.f1422a = strMo31539c;
        File filesDir = context.getFilesDir();
        this.f1423b = filesDir;
        if (strMo31539c.isEmpty()) {
            string = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb2 = new StringBuilder(".crashlytics.v3");
            sb2.append(File.separator);
            sb2.append(strMo31539c.length() > 40 ? C23789h.m30155i(strMo31539c) : strMo31539c.replaceAll("[^a-zA-Z0-9.]", "_"));
            string = sb2.toString();
        }
        File file = new File(filesDir, string);
        m712d(file);
        this.f1424c = file;
        File file2 = new File(file, "open-sessions");
        m712d(file2);
        this.f1425d = file2;
        File file3 = new File(file, "reports");
        m712d(file3);
        this.f1426e = file3;
        File file4 = new File(file, "priority-reports");
        m712d(file4);
        this.f1427f = file4;
        File file5 = new File(file, "native-reports");
        m712d(file5);
        this.f1428g = file5;
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m712d(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return;
                }
                file.toString();
                Log.isLoggable("FirebaseCrashlytics", 3);
                file.delete();
            }
            if (!file.mkdirs()) {
                file.toString();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m713e(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                m713e(file2);
            }
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: f */
    public static <T> List<T> m714f(T[] tArr) {
        return tArr == null ? Collections.EMPTY_LIST : Arrays.asList(tArr);
    }

    /* JADX INFO: renamed from: a */
    public final void m715a(String str) {
        File file = new File(this.f1423b, str);
        if (file.exists() && m713e(file)) {
            file.getPath();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final File m716b(String str) {
        File file = new File(this.f1425d, str);
        file.mkdirs();
        File file2 = new File(file, "native");
        file2.mkdirs();
        return file2;
    }

    /* JADX INFO: renamed from: c */
    public final File m717c(String str, String str2) {
        File file = new File(this.f1425d, str);
        file.mkdirs();
        return new File(file, str2);
    }
}
