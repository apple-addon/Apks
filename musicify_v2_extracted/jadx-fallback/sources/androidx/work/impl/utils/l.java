package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    static {
            java.lang.String r0 = "ProcessUtils"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public static final boolean a(android.content.Context r1, androidx.work.a r2) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = android.app.Application.getProcessName()
            java.lang.String r0 = "getProcessName(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            java.lang.String r1 = r1.processName
            boolean r1 = r2.equals(r1)
            return r1
    }
}
