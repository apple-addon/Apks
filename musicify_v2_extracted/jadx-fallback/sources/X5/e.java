package X5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements p308oi.a<p008a6.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X5.g.a f25801a;

    public e(X5.g.a r1) {
            r0 = this;
            r0.f25801a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final p008a6.a invoke() {
            r3 = this;
            n6.k r0 = p276n6.k.f65754a
            X5.g$a r3 = r3.f25801a
            android.content.Context r3 = r3.f25803a
            monitor-enter(r0)
            a6.f r1 = p276n6.k.f65755b     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L38
            a6.a$a r1 = new a6.a$a     // Catch: java.lang.Throwable -> L2e
            r1.<init>()     // Catch: java.lang.Throwable -> L2e
            android.graphics.Bitmap$Config[] r2 = p276n6.g.f65741a     // Catch: java.lang.Throwable -> L2e
            java.io.File r3 = r3.getCacheDir()     // Catch: java.lang.Throwable -> L2e
            if (r3 == 0) goto L30
            r3.mkdirs()     // Catch: java.lang.Throwable -> L2e
            java.io.File r3 = li.d.k(r3)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = wk.z.f82455b     // Catch: java.lang.Throwable -> L2e
            wk.z r3 = wk.z.a.b(r3)     // Catch: java.lang.Throwable -> L2e
            r1.f28774a = r3     // Catch: java.lang.Throwable -> L2e
            a6.f r1 = r1.a()     // Catch: java.lang.Throwable -> L2e
            p276n6.k.f65755b = r1     // Catch: java.lang.Throwable -> L2e
            goto L38
        L2e:
            r3 = move-exception
            goto L3a
        L30:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            java.lang.String r1 = "cacheDir == null"
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            throw r3     // Catch: java.lang.Throwable -> L2e
        L38:
            monitor-exit(r0)
            return r1
        L3a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2e
            throw r3
    }
}
