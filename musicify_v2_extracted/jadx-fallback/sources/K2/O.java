package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9939b;

    public /* synthetic */ O(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9938a = r2
            r0.f9939b = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f9938a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f9939b
            T0.J r2 = (T0.J) r2
            r2.t2()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lf:
            java.lang.Object r0 = K2.P.f9941e
            java.lang.Object r2 = r2.f9939b
            java.io.File r2 = (java.io.File) r2
            monitor-enter(r0)
            java.util.LinkedHashSet r1 = K2.P.f9940d     // Catch: java.lang.Throwable -> L23
            java.lang.String r2 = r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L23
            r1.remove(r2)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L23:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
