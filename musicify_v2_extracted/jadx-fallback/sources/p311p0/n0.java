package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements p024b0.InterfaceC3024m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f67644b;

    public n0(p311p0.p0 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f67643a = r1
            r0.f67644b = r2
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void a() {
            r2 = this;
            p0.p0 r2 = r2.f67643a
            z0.C0 r0 = r2.f67675s
            r1 = 0
            r0.setValue(r1)
            z0.C0 r0 = r2.f67676t
            r0.setValue(r1)
            r0 = 1
            r2.t(r0)
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void b() {
            r3 = this;
            boolean r0 = r3.f67644b
            if (r0 == 0) goto L7
            b0.F0 r1 = p024b0.F0.SelectionStart
            goto L9
        L7:
            b0.F0 r1 = p024b0.F0.SelectionEnd
        L9:
            p0.p0 r3 = r3.f67643a
            z0.C0 r2 = r3.f67675s
            r2.setValue(r1)
            long r0 = r3.l(r0)
            long r0 = p311p0.S.a(r0)
            b0.U0 r2 = r3.f67661d
            if (r2 == 0) goto L49
            b0.O1 r2 = r2.d()
            if (r2 != 0) goto L23
            goto L49
        L23:
            long r0 = r2.e(r0)
            r3.f67672p = r0
            U0.c r2 = new U0.c
            r2.<init>(r0)
            z0.C0 r0 = r3.f67676t
            r0.setValue(r2)
            r0 = 0
            r3.f67674r = r0
            r0 = -1
            r3.f67677u = r0
            b0.U0 r0 = r3.f67661d
            if (r0 == 0) goto L45
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            z0.C0 r0 = r0.f34405q
            r0.setValue(r1)
        L45:
            r0 = 0
            r3.t(r0)
        L49:
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void c(long r1, p311p0.E r3) {
            r0 = this;
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void d() {
            r2 = this;
            p0.p0 r2 = r2.f67643a
            z0.C0 r0 = r2.f67675s
            r1 = 0
            r0.setValue(r1)
            z0.C0 r0 = r2.f67676t
            r0.setValue(r1)
            r0 = 1
            r2.t(r0)
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void e(long r9) {
            r8 = this;
            p0.p0 r0 = r8.f67643a
            long r1 = r0.f67674r
            long r9 = U0.c.f(r1, r9)
            r0.f67674r = r9
            long r1 = r0.f67672p
            long r9 = U0.c.f(r1, r9)
            U0.c r1 = new U0.c
            r1.<init>(r9)
            z0.C0 r9 = r0.f67676t
            r9.setValue(r1)
            E1.L r1 = r0.n()
            U0.c r9 = r0.i()
            kotlin.jvm.internal.l.d(r9)
            I3.d r6 = p0.E.a.f67507e
            r4 = 0
            boolean r5 = r8.f67644b
            long r2 = r9.f21743a
            r7 = 1
            p311p0.p0.c(r0, r1, r2, r4, r5, r6, r7)
            r8 = 0
            r0.t(r8)
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void onCancel() {
            r0 = this;
            return
    }
}
