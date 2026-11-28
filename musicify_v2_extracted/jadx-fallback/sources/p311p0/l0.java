package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements p024b0.InterfaceC3024m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p311p0.p0 f67637a;

    public l0(p311p0.p0 r1) {
            r0 = this;
            r0.<init>()
            r0.f67637a = r1
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void a() {
            r2 = this;
            p0.p0 r2 = r2.f67637a
            z0.C0 r0 = r2.f67675s
            r1 = 0
            r0.setValue(r1)
            z0.C0 r2 = r2.f67676t
            r2.setValue(r1)
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void b() {
            r0 = this;
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void c(long r1, p311p0.E r3) {
            r0 = this;
            p0.p0 r0 = r0.f67637a
            r1 = 1
            long r1 = r0.l(r1)
            long r1 = p311p0.S.a(r1)
            b0.U0 r3 = r0.f67661d
            if (r3 == 0) goto L35
            b0.O1 r3 = r3.d()
            if (r3 != 0) goto L16
            goto L35
        L16:
            long r1 = r3.e(r1)
            r0.f67672p = r1
            U0.c r3 = new U0.c
            r3.<init>(r1)
            z0.C0 r1 = r0.f67676t
            r1.setValue(r3)
            r1 = 0
            r0.f67674r = r1
            b0.F0 r1 = p024b0.F0.Cursor
            z0.C0 r2 = r0.f67675s
            r2.setValue(r1)
            r1 = 0
            r0.t(r1)
        L35:
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void d() {
            r2 = this;
            p0.p0 r2 = r2.f67637a
            z0.C0 r0 = r2.f67675s
            r1 = 0
            r0.setValue(r1)
            z0.C0 r2 = r2.f67676t
            r2.setValue(r1)
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void e(long r5) {
            r4 = this;
            p0.p0 r4 = r4.f67637a
            long r0 = r4.f67674r
            long r5 = U0.c.f(r0, r5)
            r4.f67674r = r5
            b0.U0 r5 = r4.f67661d
            if (r5 == 0) goto L7d
            b0.O1 r5 = r5.d()
            if (r5 == 0) goto L7d
            long r0 = r4.f67672p
            long r2 = r4.f67674r
            long r0 = U0.c.f(r0, r2)
            U0.c r6 = new U0.c
            r6.<init>(r0)
            z0.C0 r0 = r4.f67676t
            r0.setValue(r6)
            E1.B r6 = r4.f67659b
            U0.c r0 = r4.i()
            kotlin.jvm.internal.l.d(r0)
            r1 = 1
            long r2 = r0.f21743a
            int r5 = r5.b(r2, r1)
            int r5 = r6.a(r5)
            long r5 = Nj.C1727u0.d(r5, r5)
            E1.L r0 = r4.n()
            long r0 = r0.f3072b
            boolean r0 = p507z1.W.c(r5, r0)
            if (r0 == 0) goto L4b
            goto L7d
        L4b:
            b0.U0 r0 = r4.f67661d
            if (r0 == 0) goto L5e
            z0.C0 r0 = r0.f34405q
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L5e
            goto L67
        L5e:
            d1.a r0 = r4.l
            if (r0 == 0) goto L67
            r1 = 9
            r0.a(r1)
        L67:
            oi.l<? super E1.L, kotlin.Unit> r0 = r4.f67660c
            E1.L r1 = r4.n()
            z1.c r1 = r1.f3071a
            E1.L r1 = p311p0.p0.e(r1, r5)
            r0.invoke(r1)
            z1.W r0 = new z1.W
            r0.<init>(r5)
            r4.f67679x = r0
        L7d:
            return
    }

    @Override // p024b0.InterfaceC3024m1
    public final void onCancel() {
            r0 = this;
            return
    }
}
