package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends p518zd.U<java.lang.Object> implements p478xd.h, p478xd.l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bd.h<java.lang.Object, ?> f87380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.g f87381d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f87382e;

    public M(Bd.h<java.lang.Object, ?> r1, p303od.g r2, p303od.l<?> r3) {
            r0 = this;
            r0.<init>(r2)
            r0.f87380c = r1
            r0.f87381d = r2
            r0.f87382e = r3
            return
    }

    public static p303od.l o(java.lang.Object r2, p303od.w r3) throws p303od.i {
            java.lang.Class r2 = r2.getClass()
            yd.m r0 = r3.f67414h
            od.l r0 = r0.a(r2)
            if (r0 != 0) goto L2d
            ge.A r0 = r3.f67409c
            od.l r1 = r0.a(r2)
            if (r1 != 0) goto L2c
            od.u r1 = r3.f67407a
            od.g r1 = r1.b(r2)
            od.l r0 = r0.b(r1)
            if (r0 != 0) goto L2b
            od.l r0 = r3.d(r2)
            if (r0 != 0) goto L2b
            od.l r2 = r3.p(r2)
            return r2
        L2b:
            return r0
        L2c:
            return r1
        L2d:
            return r0
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r7, p303od.c r8) throws p303od.i {
            r6 = this;
            Bd.h<java.lang.Object, ?> r0 = r6.f87380c
            od.l<java.lang.Object> r1 = r6.f87382e
            od.g r2 = r6.f87381d
            if (r1 != 0) goto L38
            if (r2 != 0) goto L12
            r7.o()
            od.g r3 = r0.a()
            goto L13
        L12:
            r3 = r2
        L13:
            boolean r4 = r3.y1()
            if (r4 != 0) goto L36
            yd.m r4 = r7.f67414h
            od.l r4 = r4.b(r3)
            if (r4 != 0) goto L3a
            ge.A r4 = r7.f67409c
            od.l r4 = r4.b(r3)
            if (r4 != 0) goto L3a
            od.l r4 = r7.e(r3)
            if (r4 != 0) goto L3a
            java.lang.Class<?> r4 = r3.f67370b
            od.l r4 = r7.p(r4)
            goto L3a
        L36:
            r4 = r1
            goto L3a
        L38:
            r4 = r1
            r3 = r2
        L3a:
            boolean r5 = r4 instanceof p478xd.h
            if (r5 == 0) goto L42
            od.l r4 = r7.r(r4, r8)
        L42:
            if (r4 != r1) goto L47
            if (r3 != r2) goto L47
            return r6
        L47:
            java.lang.Class<zd.M> r7 = p518zd.M.class
            java.lang.String r8 = "withDelegate"
            Bd.g.r(r7, r6, r8)
            zd.M r6 = new zd.M
            r6.<init>(r0, r3, r4)
            return r6
    }

    @Override // p478xd.l
    public final void b(p303od.w r2) throws p303od.i {
            r1 = this;
            od.l<java.lang.Object> r1 = r1.f87382e
            if (r1 == 0) goto Ld
            boolean r0 = r1 instanceof p478xd.l
            if (r0 == 0) goto Ld
            xd.l r1 = (p478xd.l) r1
            r1.b(r2)
        Ld:
            return
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            Bd.h<java.lang.Object, ?> r1 = r0.f87380c
            java.lang.Object r1 = r1.b()
            if (r1 != 0) goto La
            r0 = 1
            return r0
        La:
            od.l<java.lang.Object> r0 = r0.f87382e
            if (r0 != 0) goto L10
            r0 = 0
            return r0
        L10:
            boolean r0 = r0.d(r1, r2)
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            Bd.h<java.lang.Object, ?> r1 = r0.f87380c
            java.lang.Object r1 = r1.b()
            if (r1 != 0) goto Lc
            r3.h(r2)
            return
        Lc:
            od.l<java.lang.Object> r0 = r0.f87382e
            if (r0 != 0) goto L14
            od.l r0 = o(r1, r3)
        L14:
            r0.f(r1, r2, r3)
            return
    }

    @Override // p303od.l
    public final void g(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            Bd.h<java.lang.Object, ?> r0 = r1.f87380c
            java.lang.Object r0 = r0.b()
            od.l<java.lang.Object> r1 = r1.f87382e
            if (r1 != 0) goto Le
            od.l r1 = o(r2, r4)
        Le:
            r1.g(r0, r3, r4, r5)
            return
    }
}
