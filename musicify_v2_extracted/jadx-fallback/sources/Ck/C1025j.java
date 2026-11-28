package Ck;

/* JADX INFO: renamed from: Ck.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1025j implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f2357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f2358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f2359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Nj.G f2360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q.k f2361e;

    public C1025j(Nj.G r1, Q.k r2, p308oi.a r3, p506z0.InterfaceC7000t0 r4, p506z0.InterfaceC7000t0 r5) {
            r0 = this;
            r0.<init>()
            r0.f2357a = r3
            r0.f2358b = r4
            r0.f2359c = r5
            r0.f2360d = r1
            r0.f2361e = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r5 = this;
            z0.t0 r0 = r5.f2358b
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L3c
            z0.t0 r1 = r5.f2359c
            java.lang.Object r1 = r1.getValue()
            Q.b r1 = (Q.b) r1
            if (r1 == 0) goto L26
            Ck.e r2 = new Ck.e
            Q.k r3 = r5.f2361e
            r4 = 0
            r2.<init>(r3, r1, r4)
            r1 = 3
            Nj.G r3 = r5.f2360d
            Nj.C1699g.c(r3, r4, r4, r2, r1)
        L26:
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L37
            oi.a r5 = r5.f2357a
            r5.invoke()
        L37:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r0.setValue(r5)
        L3c:
            return
    }
}
