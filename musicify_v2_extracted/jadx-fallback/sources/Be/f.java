package Be;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static android.content.SharedPreferences f1301a;

    public static android.content.SharedPreferences a(android.content.Context r2) throws java.lang.Exception {
            java.lang.Class<android.content.SharedPreferences> r0 = android.content.SharedPreferences.class
            monitor-enter(r0)
            android.content.SharedPreferences r1 = Be.f.f1301a     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            Be.e r1 = new Be.e     // Catch: java.lang.Throwable -> L15
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L15
            java.lang.Object r2 = Ke.c.a(r1)     // Catch: java.lang.Throwable -> L15
            android.content.SharedPreferences r2 = (android.content.SharedPreferences) r2     // Catch: java.lang.Throwable -> L15
            Be.f.f1301a = r2     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r2 = move-exception
            goto L1b
        L17:
            android.content.SharedPreferences r2 = Be.f.f1301a     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return r2
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
    }
}
