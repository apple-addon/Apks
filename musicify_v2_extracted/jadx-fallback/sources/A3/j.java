package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static android.media.AudioManager f196a;

    public static synchronized android.media.AudioManager a(android.content.Context r5) {
            java.lang.Class<A3.j> r0 = A3.j.class
            monitor-enter(r0)
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> Ld
            if (r5 == 0) goto Lf
            r1 = 0
            A3.j.f196a = r1     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r5 = move-exception
            goto L4d
        Lf:
            android.media.AudioManager r1 = A3.j.f196a     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto L15
            monitor-exit(r0)
            return r1
        L15:
            android.os.Looper r1 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto L3e
            android.os.Looper r2 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> Ld
            if (r1 != r2) goto L22
            goto L3e
        L22:
            C3.n r1 = new C3.n     // Catch: java.lang.Throwable -> Ld
            r1.<init>()     // Catch: java.lang.Throwable -> Ld
            java.util.concurrent.Executor r2 = C3.C0984b.e()     // Catch: java.lang.Throwable -> Ld
            A3.i r3 = new A3.i     // Catch: java.lang.Throwable -> Ld
            r4 = 0
            r3.<init>(r5, r4, r1)     // Catch: java.lang.Throwable -> Ld
            r2.execute(r3)     // Catch: java.lang.Throwable -> Ld
            r1.b()     // Catch: java.lang.Throwable -> Ld
            android.media.AudioManager r5 = A3.j.f196a     // Catch: java.lang.Throwable -> Ld
            r5.getClass()     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r5
        L3e:
            java.lang.String r1 = "audio"
            java.lang.Object r5 = r5.getSystemService(r1)     // Catch: java.lang.Throwable -> Ld
            android.media.AudioManager r5 = (android.media.AudioManager) r5     // Catch: java.lang.Throwable -> Ld
            A3.j.f196a = r5     // Catch: java.lang.Throwable -> Ld
            r5.getClass()     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r5
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r5
    }
}
