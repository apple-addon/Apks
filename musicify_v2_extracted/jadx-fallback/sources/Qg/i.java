package Qg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Qg.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qg.n f15849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ve.l<Qg.k> f15850b;

    public i(Qg.n r1, Ve.l<Qg.k> r2) {
            r0 = this;
            r0.<init>()
            r0.f15849a = r1
            r0.f15850b = r2
            return
    }

    @Override // Qg.m
    public final boolean a(java.lang.Exception r1) {
            r0 = this;
            Ve.l<Qg.k> r0 = r0.f15850b
            r0.c(r1)
            r0 = 1
            return r0
    }

    @Override // Qg.m
    public final boolean b(Sg.a r8) {
            r7 = this;
            Sg.c$a r0 = r8.f()
            Sg.c$a r1 = Sg.c.a.REGISTERED
            if (r0 != r1) goto L2c
            Qg.n r0 = r7.f15849a
            boolean r0 = r0.a(r8)
            if (r0 != 0) goto L2c
            java.lang.String r2 = r8.f20628d
            if (r2 == 0) goto L24
            Qg.a r1 = new Qg.a
            long r3 = r8.f20630f
            long r5 = r8.f20631g
            r1.<init>(r2, r3, r5)
            Ve.l<Qg.k> r7 = r7.f15850b
            r7.b(r1)
            r7 = 1
            return r7
        L24:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r8 = "Null token"
            r7.<init>(r8)
            throw r7
        L2c:
            r7 = 0
            return r7
    }
}
