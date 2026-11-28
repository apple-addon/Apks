package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements p311p0.InterfaceC5634q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F7.C1124c f66382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p311p0.Z f66383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f66384c;

    public l(F7.C1124c r1, p311p0.Z r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f66382a = r1
            r0.f66383b = r2
            r0.f66384c = r3
            return
    }

    @Override // p311p0.InterfaceC5634q
    public final void a() {
            r0 = this;
            p0.Z r0 = r0.f66383b
            r0.i()
            return
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean b(long r3) {
            r2 = this;
            F7.c r3 = r2.f66382a
            java.lang.Object r3 = r3.invoke()
            m1.A r3 = (p252m1.A) r3
            if (r3 == 0) goto L20
            boolean r3 = r3.b()
            if (r3 != 0) goto L11
            goto L1b
        L11:
            p0.Z r3 = r2.f66383b
            long r0 = r2.f66384c
            boolean r2 = p311p0.C5617a0.a(r3, r0)
            if (r2 != 0) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r3.h()
        L20:
            r2 = 1
            return r2
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean c(long r1, p311p0.E r3, int r4) {
            r0 = this;
            F7.c r1 = r0.f66382a
            java.lang.Object r1 = r1.invoke()
            m1.A r1 = (p252m1.A) r1
            if (r1 == 0) goto L1d
            boolean r1 = r1.b()
            if (r1 != 0) goto L11
            goto L1d
        L11:
            p0.Z r1 = r0.f66383b
            r1.b()
            long r2 = r0.f66384c
            boolean r0 = p311p0.C5617a0.a(r1, r2)
            return r0
        L1d:
            r0 = 0
            return r0
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean d(long r1, p311p0.E r3) {
            r0 = this;
            F7.c r1 = r0.f66382a
            java.lang.Object r1 = r1.invoke()
            m1.A r1 = (p252m1.A) r1
            if (r1 == 0) goto L20
            boolean r1 = r1.b()
            if (r1 != 0) goto L11
            goto L1b
        L11:
            p0.Z r1 = r0.f66383b
            long r2 = r0.f66384c
            boolean r0 = p311p0.C5617a0.a(r1, r2)
            if (r0 != 0) goto L1d
        L1b:
            r0 = 0
            return r0
        L1d:
            r1.h()
        L20:
            r0 = 1
            return r0
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean e(long r3) {
            r2 = this;
            F7.c r3 = r2.f66382a
            java.lang.Object r3 = r3.invoke()
            m1.A r3 = (p252m1.A) r3
            if (r3 == 0) goto L1d
            boolean r3 = r3.b()
            if (r3 != 0) goto L11
            goto L1d
        L11:
            p0.Z r3 = r2.f66383b
            r3.h()
            long r0 = r2.f66384c
            boolean r2 = p311p0.C5617a0.a(r3, r0)
            return r2
        L1d:
            r2 = 0
            return r2
    }
}
