package p080dc;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.text.SimpleDateFormat;
import java.util.Date;
import p380s9.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f56730a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.z");

    public static void b(String str) {
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(new Throwable(str));
        }
    }

    public static void c(Throwable th2) {
        th2.toString();
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(th2);
        }
    }

    public static void d(String str, String str2, boolean z10) {
        String str3;
        Date date = new Date(System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f56730a.format(date));
        sb2.append(": ");
        sb2.append(str2);
        if (z10) {
            str3 = " : " + Thread.currentThread().getName();
        } else {
            str3 = "";
        }
        sb2.append(str3);
        String string = sb2.toString();
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().setCustomKey(str, string);
        }
    }

    public static void e(String str) {
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(new Throwable(str));
        }
    }

    @Override // p380s9.a
    public final void a(String str) {
        b(str);
    }
}
