package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.i4 f17667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17668d;

    public W2(Re.K2 r1, Re.k4 r2, boolean r3, Re.i4 r4) {
            r0 = this;
            r0.<init>()
            r0.f17665a = r2
            r0.f17666b = r3
            r0.f17667c = r4
            r0.f17668d = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            Re.K2 r0 = r4.f17668d
            Re.U r1 = r0.f17447d
            if (r1 != 0) goto L12
            Re.m0 r4 = r0.j()
            java.lang.String r0 = "Discarding data. Failed to set user property"
            Re.o0 r4 = r4.f17991f
            r4.b(r0)
            return
        L12:
            Re.k4 r2 = r4.f17665a
            boolean r3 = r4.f17666b
            if (r3 == 0) goto L1a
            r4 = 0
            goto L1c
        L1a:
            Re.i4 r4 = r4.f17667c
        L1c:
            r0.q(r1, r4, r2)
            r0.A()
            return
    }
}
