package p443vg;

/* JADX INFO: renamed from: vg.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6359n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p443vg.u f77825a;

    public C6359n(p443vg.u r1) {
            r0 = this;
            r0.<init>()
            r0.f77825a = r1
            return
    }

    public final void a(Dg.h r8, java.lang.Thread r9, java.lang.Throwable r10) {
            r7 = this;
            vg.u r1 = r7.f77825a
            monitor-enter(r1)
            java.util.Objects.toString(r10)     // Catch: java.lang.Throwable -> L36
            r9.getName()     // Catch: java.lang.Throwable -> L36
            java.lang.String r7 = "FirebaseCrashlytics"
            r0 = 3
            android.util.Log.isLoggable(r7, r0)     // Catch: java.lang.Throwable -> L36
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L36
            wg.i r7 = r1.f77842e     // Catch: java.lang.Throwable -> L36
            wg.b r7 = r7.f82338a     // Catch: java.lang.Throwable -> L36
            vg.p r0 = new vg.p     // Catch: java.lang.Throwable -> L36
            r6 = r8
            r5 = r9
            r4 = r10
            r0.<init>(r1, r2, r4, r5, r6)     // Catch: java.lang.Throwable -> L36
            java.lang.Object r8 = r7.f82332b     // Catch: java.lang.Throwable -> L36
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L36
            Ve.k<?> r9 = r7.f82333c     // Catch: java.lang.Throwable -> L3b
            java.util.concurrent.ExecutorService r10 = r7.f82331a     // Catch: java.lang.Throwable -> L3b
            J4.P2 r2 = new J4.P2     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            Ve.k r9 = r9.i(r10, r2)     // Catch: java.lang.Throwable -> L3b
            r7.f82333c = r9     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3b
            p443vg.T.a(r9)     // Catch: java.lang.Throwable -> L36 java.lang.Throwable -> L39
            goto L39
        L36:
            r0 = move-exception
            r7 = r0
            goto L3f
        L39:
            monitor-exit(r1)
            return
        L3b:
            r0 = move-exception
            r7 = r0
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3b
            throw r7     // Catch: java.lang.Throwable -> L36
        L3f:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L36
            throw r7
    }
}
