package Bg;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p443vg.C6353h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f1435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f1436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f1437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final File f1438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f1439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final File f1440g;

    public g(Context context) {
        String string;
        String strC = p385sg.g.f75698a.c(context).c();
        this.f1434a = strC;
        File filesDir = context.getFilesDir();
        this.f1435b = filesDir;
        if (strC.isEmpty()) {
            string = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb2 = new StringBuilder(".crashlytics.v3");
            sb2.append(File.separator);
            sb2.append(strC.length() > 40 ? C6353h.i(strC) : strC.replaceAll("[^a-zA-Z0-9.]", "_"));
            string = sb2.toString();
        }
        File file = new File(filesDir, string);
        d(file);
        this.f1436c = file;
        File file2 = new File(file, "open-sessions");
        d(file2);
        this.f1437d = file2;
        File file3 = new File(file, "reports");
        d(file3);
        this.f1438e = file3;
        File file4 = new File(file, "priority-reports");
        d(file4);
        this.f1439f = file4;
        File file5 = new File(file, "native-reports");
        d(file5);
        this.f1440g = file5;
    }

    public static synchronized void d(File file) {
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

    public static boolean e(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                e(file2);
            }
        }
        return file.delete();
    }

    public static <T> List<T> f(T[] tArr) {
        return tArr == null ? Collections.EMPTY_LIST : Arrays.asList(tArr);
    }

    public final void a(String str) {
        File file = new File(this.f1435b, str);
        if (file.exists() && e(file)) {
            file.getPath();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    public final File b(String str) {
        File file = new File(this.f1437d, str);
        file.mkdirs();
        File file2 = new File(file, "native");
        file2.mkdirs();
        return file2;
    }

    public final File c(String str, String str2) {
        File file = new File(this.f1437d, str);
        file.mkdirs();
        return new File(file, str2);
    }
}
