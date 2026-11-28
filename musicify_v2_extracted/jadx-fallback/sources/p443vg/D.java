package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements java.lang.Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p443vg.C6359n f77752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dg.h f77753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Thread.UncaughtExceptionHandler f77754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p385sg.c f77755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f77756e;

    public D(p443vg.C6359n r1, Dg.h r2, java.lang.Thread.UncaughtExceptionHandler r3, p385sg.c r4) {
            r0 = this;
            r0.<init>()
            r0.f77752a = r1
            r0.f77753b = r2
            r0.f77754c = r3
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r2 = 0
            r1.<init>(r2)
            r0.f77756e = r1
            r0.f77755d = r4
            return
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(java.lang.Thread r8, java.lang.Throwable r9) {
            r7 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.f77756e
            r1 = 1
            r0.set(r1)
            java.lang.Thread$UncaughtExceptionHandler r2 = r7.f77754c
            r3 = 3
            java.lang.String r4 = "FirebaseCrashlytics"
            r5 = 0
            if (r8 != 0) goto Lf
            goto L1d
        Lf:
            if (r9 != 0) goto L12
            goto L1d
        L12:
            sg.c r6 = r7.f77755d     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L4f
            boolean r6 = r6.b()     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L4f
            if (r6 == 0) goto L21
            android.util.Log.isLoggable(r4, r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L4f
        L1d:
            android.util.Log.isLoggable(r4, r3)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L4f
            goto L28
        L21:
            vg.n r6 = r7.f77752a     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L4f
            Dg.h r7 = r7.f77753b     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L4f
            r6.a(r7, r8, r9)     // Catch: java.lang.Throwable -> L3b java.lang.Exception -> L4f
        L28:
            if (r2 == 0) goto L31
            android.util.Log.isLoggable(r4, r3)
            r2.uncaughtException(r8, r9)
            goto L37
        L31:
            android.util.Log.isLoggable(r4, r3)
            java.lang.System.exit(r1)
        L37:
            r0.set(r5)
            return
        L3b:
            r7 = move-exception
            if (r2 == 0) goto L45
            android.util.Log.isLoggable(r4, r3)
            r2.uncaughtException(r8, r9)
            goto L4b
        L45:
            android.util.Log.isLoggable(r4, r3)
            java.lang.System.exit(r1)
        L4b:
            r0.set(r5)
            throw r7
        L4f:
            if (r2 == 0) goto L58
            android.util.Log.isLoggable(r4, r3)
            r2.uncaughtException(r8, r9)
            goto L5e
        L58:
            android.util.Log.isLoggable(r4, r3)
            java.lang.System.exit(r1)
        L5e:
            r0.set(r5)
            return
    }
}
