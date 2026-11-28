package p203jb;

import Gj.B;
import Vb.O;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import p020ai.l;
import p020ai.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f61073a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f61074b = l.b(new O(5));

    public static void a(File file, File file2) throws IOException {
        Files.move(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
    }

    public static void b(File file, File file2) throws IOException {
        Files.copy(file.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    public static Gson c() {
        return (Gson) f61074b.getValue();
    }

    public static void d(String str, Exception exc, File file, boolean z10, String str2) {
        try {
            FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
            kotlin.jvm.internal.l.f(firebaseCrashlytics, "getInstance(...)");
            firebaseCrashlytics.setCustomKey("json_prefs_operation", str);
            firebaseCrashlytics.setCustomKey("json_prefs_file", file.getName());
            firebaseCrashlytics.setCustomKey("json_prefs_file_exists", file.exists());
            firebaseCrashlytics.setCustomKey("json_prefs_file_size", file.exists() ? file.length() : -1L);
            if (str2 != null) {
                if (str2.length() > 1024) {
                    str2 = B.q0(1021, str2).concat("...");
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

    public static /* synthetic */ void e(n nVar, String str, Exception exc, File file, int i10) {
        boolean z10 = (i10 & 8) == 0;
        nVar.getClass();
        d(str, exc, file, z10, null);
    }
}
