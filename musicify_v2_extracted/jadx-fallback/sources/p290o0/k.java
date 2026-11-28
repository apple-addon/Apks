package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements p024b0.InterfaceC3024m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f66377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f66378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.C1124c f66379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p311p0.Z f66380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f66381e;

    public k(F7.C1124c r1, p311p0.Z r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f66379c = r1
            r0.f66380d = r2
            r0.f66381e = r3
            r1 = 0
            r0.f66377a = r1
            r0.f66378b = r1
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void a() {
            r2 = this;
            long r0 = r2.f66381e
            p0.Z r2 = r2.f66380d
            boolean r0 = p311p0.C5617a0.a(r2, r0)
            if (r0 == 0) goto Ld
            r2.i()
        Ld:
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void b() {
            r0 = this;
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void c(long r2, p311p0.E r4) {
            r1 = this;
            F7.c r4 = r1.f66379c
            java.lang.Object r4 = r4.invoke()
            m1.A r4 = (p252m1.A) r4
            p0.Z r0 = r1.f66380d
            if (r4 == 0) goto L18
            boolean r4 = r4.b()
            if (r4 != 0) goto L13
            goto L20
        L13:
            r0.b()
            r1.f66377a = r2
        L18:
            long r2 = r1.f66381e
            boolean r2 = p311p0.C5617a0.a(r0, r2)
            if (r2 != 0) goto L21
        L20:
            return
        L21:
            r2 = 0
            r1.f66378b = r2
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void d() {
            r0 = this;
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void e(long r4) {
            r3 = this;
            F7.c r0 = r3.f66379c
            java.lang.Object r0 = r0.invoke()
            m1.A r0 = (p252m1.A) r0
            if (r0 == 0) goto L36
            boolean r0 = r0.b()
            if (r0 != 0) goto L11
            goto L36
        L11:
            p0.Z r0 = r3.f66380d
            long r1 = r3.f66381e
            boolean r1 = p311p0.C5617a0.a(r0, r1)
            if (r1 != 0) goto L1c
            goto L36
        L1c:
            long r1 = r3.f66378b
            long r4 = U0.c.f(r1, r4)
            r3.f66378b = r4
            long r1 = r3.f66377a
            long r4 = U0.c.f(r1, r4)
            boolean r0 = r0.h()
            if (r0 == 0) goto L36
            r3.f66377a = r4
            r4 = 0
            r3.f66378b = r4
        L36:
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void onCancel() {
            r2 = this;
            long r0 = r2.f66381e
            p0.Z r2 = r2.f66380d
            boolean r0 = p311p0.C5617a0.a(r2, r0)
            if (r0 == 0) goto Ld
            r2.i()
        Ld:
            return
    }
}
