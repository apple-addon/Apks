package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends p478xd.c {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Bd.n f85255V;

    public r(p478xd.c r2, Bd.n r3) {
            r1 = this;
            jd.e r0 = r2.f83792c
            r1.<init>(r2, r0)
            r1.f85255V = r3
            return
    }

    public r(p498yd.r r1, Bd.n.a r2, p205jd.e r3) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.f85255V = r2
            return
    }

    @Override // p478xd.c
    public final p303od.l<java.lang.Object> d(p498yd.l r3, java.lang.Class<?> r4, p303od.w r5) throws p303od.i {
            r2 = this;
            od.g r3 = r2.f83796g
            if (r3 == 0) goto Ld
            od.g r3 = r5.a(r4, r3)
            od.l r3 = r5.n(r3, r2)
            goto L11
        Ld:
            od.l r3 = r5.m(r4, r2)
        L11:
            boolean r5 = r3.e()
            Bd.n r0 = r2.f85255V
            if (r5 == 0) goto L28
            boolean r5 = r3 instanceof p498yd.s
            if (r5 == 0) goto L28
            r5 = r3
            yd.s r5 = (p498yd.s) r5
            Bd.n$a r1 = new Bd.n$a
            Bd.n r5 = r5.f85256x
            r1.<init>(r0, r5)
            r0 = r1
        L28:
            od.l r3 = r3.h(r0)
            yd.l r5 = r2.f83787H
            yd.l r4 = r5.b(r4, r3)
            r2.f83787H = r4
            return r3
    }

    @Override // p478xd.c
    public final void g(p303od.l<java.lang.Object> r4) {
            r3 = this;
            if (r4 == 0) goto L1d
            boolean r0 = r4.e()
            Bd.n r1 = r3.f85255V
            if (r0 == 0) goto L19
            boolean r0 = r4 instanceof p498yd.s
            if (r0 == 0) goto L19
            r0 = r4
            yd.s r0 = (p498yd.s) r0
            Bd.n$a r2 = new Bd.n$a
            Bd.n r0 = r0.f85256x
            r2.<init>(r1, r0)
            r1 = r2
        L19:
            od.l r4 = r4.h(r1)
        L1d:
            super.g(r4)
            return
    }

    @Override // p478xd.c
    public final p478xd.c h(Bd.n r4) {
            r3 = this;
            jd.e r0 = r3.f83792c
            java.lang.String r0 = r0.f61106a
            java.lang.String r0 = r4.a(r0)
            Bd.n$a r1 = new Bd.n$a
            Bd.n r2 = r3.f85255V
            r1.<init>(r4, r2)
            jd.e r4 = new jd.e
            r4.<init>(r0)
            yd.r r0 = new yd.r
            r0.<init>(r3, r1, r4)
            return r0
    }

    @Override // p478xd.c
    public final void j(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.lang.Exception {
            r4 = this;
            java.lang.reflect.Method r0 = r4.f83798j
            if (r0 != 0) goto Lb
            java.lang.reflect.Field r0 = r4.f83799k
            java.lang.Object r0 = r0.get(r5)
            goto L10
        Lb:
            r1 = 0
            java.lang.Object r0 = r0.invoke(r5, r1)
        L10:
            if (r0 != 0) goto L13
            goto L3e
        L13:
            od.l<java.lang.Object> r1 = r4.l
            if (r1 != 0) goto L29
            java.lang.Class r1 = r0.getClass()
            yd.l r2 = r4.f83787H
            od.l r3 = r2.c(r1)
            if (r3 != 0) goto L28
            od.l r1 = r4.d(r2, r1, r7)
            goto L29
        L28:
            r1 = r3
        L29:
            java.lang.Object r2 = r4.f83789M
            if (r2 == 0) goto L3f
            hd.p$a r3 = p478xd.c.f83786U
            if (r3 != r2) goto L38
            boolean r2 = r1.d(r0, r7)
            if (r2 == 0) goto L3f
            goto L3e
        L38:
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L3f
        L3e:
            return
        L3f:
            if (r0 != r5) goto L44
            r4.e(r7, r1)
        L44:
            boolean r5 = r1.e()
            if (r5 != 0) goto L4f
            jd.e r5 = r4.f83792c
            r6.o(r5)
        L4f:
            vd.d r4 = r4.f83801y
            if (r4 != 0) goto L57
            r1.f(r0, r6, r7)
            return
        L57:
            r1.g(r0, r6, r7, r4)
            return
    }
}
