package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Zf.v f1711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J4.A2 f1712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J4.v4 f1713c;

    public /* synthetic */ b0(Zf.v r1, J4.A2 r2, J4.v4 r3) {
            r0 = this;
            r0.<init>()
            r0.f1711a = r1
            r0.f1712b = r2
            r0.f1713c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            Zf.v r0 = r3.f1711a
            J4.A2 r1 = r3.f1712b
            J4.v4 r3 = r3.f1713c
            java.lang.Object r2 = r0.f28391a     // Catch: java.lang.Throwable -> L14
            boolean r2 = r2 instanceof Zf.b.C0323b     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto Ld
            goto L18
        Ld:
            r1.run()     // Catch: java.lang.Throwable -> L14
            r0.l(r3)     // Catch: java.lang.Throwable -> L14
            return
        L14:
            r3 = move-exception
            r0.m(r3)
        L18:
            return
    }
}
