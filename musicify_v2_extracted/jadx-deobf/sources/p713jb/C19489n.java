package p713jb;

import ai.C8535l;
import ai.C8543t;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1709B;
import p449Vb.C7110O;

/* JADX INFO: renamed from: jb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19489n {

    /* JADX INFO: renamed from: a */
    public static final C19489n f62662a = new C19489n();

    /* JADX INFO: renamed from: b */
    public static final C8543t f62663b = C8535l.m11031b(new C7110O(5));

    /* JADX INFO: renamed from: a */
    public static void m25843a(File file, File file2) throws IOException {
        Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    /* JADX INFO: renamed from: b */
    public static void m25844b(File file, File file2) throws IOException {
        Files.copy(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    /* JADX INFO: renamed from: c */
    public static Gson m25845c() {
        return (Gson) f62663b.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static void m25846d(String str, Exception exc, File file, boolean z10, String str2) {
        try {
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            C19981l.m26524f(firebaseCrashlytics, "getInstance(...)");
            firebaseCrashlytics.setCustomKey("json_prefs_operation", str);
            firebaseCrashlytics.setCustomKey("json_prefs_file", file.getName());
            firebaseCrashlytics.setCustomKey("json_prefs_file_exists", file.exists());
            firebaseCrashlytics.setCustomKey("json_prefs_file_size", file.exists() ? file.length() : -1L);
            if (str2 != null) {
                if (str2.length() > 1024) {
                    str2 = C1709B.m2886q0(1021, str2).concat("...");
                }
                firebaseCrashlytics.setCustomKey("json_prefs_content", str2);
            }
            firebaseCrashlytics.recordException(new RuntimeException("JsonPreferences: ".concat(str), exc));
            if (z10) {
                firebaseCrashlytics.sendUnsentReports();
            }
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m25847e(C19489n c19489n, String str, Exception exc, File file, int i10) {
        boolean z10 = (i10 & 8) == 0;
        c19489n.getClass();
        m25846d(str, exc, file, z10, null);
    }
}
