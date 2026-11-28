package p603dc;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.text.SimpleDateFormat;
import java.util.Date;
import p871s9.InterfaceC23130a;

/* JADX INFO: renamed from: dc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18088c implements InterfaceC23130a {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f58236a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.z");

    /* JADX INFO: renamed from: b */
    public static void m24075b(String str) {
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(new Throwable(str));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m24076c(Throwable th2) {
        th2.toString();
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m24077d(String str, String str2, boolean z10) {
        String str3;
        Date date = new Date(System.currentTimeMillis());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f58236a.format(date));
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

    /* JADX INFO: renamed from: e */
    public static void m24078e(String str) {
        if (FirebaseCrashlytics.getInstance() != null) {
            FirebaseCrashlytics.getInstance().recordException(new Throwable(str));
        }
    }

    @Override // p871s9.InterfaceC23130a
    /* JADX INFO: renamed from: a */
    public final void mo24079a(String str) {
        m24075b(str);
    }
}
