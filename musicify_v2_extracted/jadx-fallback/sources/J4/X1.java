package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X1 implements J4.G2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J4.C1377b2 f8338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f8339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J4.A1.a f8341d;

    public /* synthetic */ X1(J4.C1377b2 r1, java.lang.String r2, int r3, J4.A1.a r4) {
            r0 = this;
            r0.<init>()
            r0.f8338a = r1
            r0.f8339b = r2
            r0.f8340c = r3
            r0.f8341d = r4
            return
    }

    @Override // J4.G2.e
    public final void c(J4.C1452q2.d r5, int r6) {
            r4 = this;
            J4.b2 r0 = r4.f8338a
            java.lang.String r1 = r4.f8339b
            int r2 = r4.f8340c
            J4.A1$a r4 = r4.f8341d
            monitor-enter(r0)
            Uf.A<J4.q2$d, java.lang.String> r3 = r0.f8442J     // Catch: java.lang.Throwable -> L17
            boolean r3 = r3.c(r5, r1)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            if (r3 != 0) goto L13
            return
        L13:
            r5.g(r6, r2, r4, r1)
            return
        L17:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r4
    }
}
