package p153h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p153h0.o f59005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p153h0.p f59006b;

    public q() {
            r1 = this;
            r1.<init>()
            h0.p r0 = p153h0.p.Uninitialized
            r1.f59006b = r0
            return
    }

    public final void a() {
            r2 = this;
            h0.o r2 = r2.f59005a
            if (r2 == 0) goto Lf
            Nj.J0 r0 = r2.f59002W
            if (r0 != 0) goto L9
            goto Lf
        L9:
            r1 = 0
            r0.a(r1)
            r2.f59002W = r1
        Lf:
            return
    }

    public final void b() {
            r6 = this;
            h0.p r0 = r6.f59006b
            h0.p r1 = p153h0.p.Uninitialized
            if (r0 == r1) goto L7
            goto Lc
        L7:
            java.lang.String r0 = "ToolbarRequester is not initialized."
            R.d.c(r0)
        Lc:
            h0.o r6 = r6.f59005a
            if (r6 == 0) goto L3d
            boolean r0 = r6.f14366H
            if (r0 == 0) goto L3d
            Nj.J0 r0 = r6.f59002W
            r1 = 1
            if (r0 == 0) goto L20
            boolean r0 = r0.isActive()
            if (r0 != r1) goto L20
            goto L3d
        L20:
            z0.T r0 = p172i0.j.f59407b
            java.lang.Object r0 = p291o1.C5567i.a(r6, r0)
            i0.i r0 = (p172i0.i) r0
            if (r0 != 0) goto L2b
            goto L3d
        L2b:
            Nj.G r2 = r6.f2()
            Nj.I r3 = Nj.I.UNDISPATCHED
            h0.n r4 = new h0.n
            r5 = 0
            r4.<init>(r6, r0, r5)
            Nj.J0 r0 = Nj.C1699g.c(r2, r5, r3, r4, r1)
            r6.f59002W = r0
        L3d:
            return
    }
}
