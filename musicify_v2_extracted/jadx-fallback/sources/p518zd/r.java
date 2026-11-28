package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class r extends p518zd.AbstractC7061b<java.lang.Iterable<?>> {
    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r0 = r1.iterator()
            boolean r0 = r0.hasNext()
            r0 = r0 ^ 1
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.Boolean r0 = r3.f87396f
            if (r0 != 0) goto L10
            od.v r1 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r2 = r6.f67407a
            boolean r1 = r2.j(r1)
            if (r1 != 0) goto L14
        L10:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            if (r0 != r1) goto L2d
        L14:
            if (r4 == 0) goto L2d
            java.util.Iterator r0 = r4.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d
            r0.next()
            boolean r0 = r0.hasNext()
            if (r0 != 0) goto L2d
            r3.s(r4, r5, r6)
            return
        L2d:
            r5.e0()
            r3.s(r4, r5, r6)
            r5.l()
            return
    }

    @Override // p478xd.g
    public final p478xd.g<?> o(p440vd.d r7) {
            r6 = this;
            zd.r r0 = new zd.r
            od.c r2 = r6.f87394d
            od.l<java.lang.Object> r4 = r6.f87398h
            java.lang.Boolean r5 = r6.f87396f
            r1 = r6
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p518zd.AbstractC7061b
    public final /* bridge */ /* synthetic */ void q(java.lang.Iterable<?> r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r0.s(r1, r2, r3)
            return
    }

    @Override // p518zd.AbstractC7061b
    public final p518zd.AbstractC7061b<java.lang.Iterable<?>> r(p303od.c r7, p440vd.d r8, p303od.l r9, java.lang.Boolean r10) {
            r6 = this;
            zd.r r0 = new zd.r
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public final void s(java.lang.Iterable<?> r7, com.fasterxml.jackson.core.f r8, p303od.w r9) throws java.io.IOException {
            r6 = this;
            java.util.Iterator r7 = r7.iterator()
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L3f
            r0 = 0
            r1 = r0
        Lc:
            java.lang.Object r2 = r7.next()
            if (r2 != 0) goto L16
            r9.h(r8)
            goto L39
        L16:
            od.l<java.lang.Object> r3 = r6.f87398h
            if (r3 != 0) goto L2a
            java.lang.Class r3 = r2.getClass()
            if (r3 != r0) goto L22
        L20:
            r3 = r1
            goto L2d
        L22:
            od.c r0 = r6.f87394d
            od.l r1 = r9.m(r3, r0)
            r0 = r3
            goto L20
        L2a:
            r5 = r3
            r3 = r1
            r1 = r5
        L2d:
            vd.d r4 = r6.f87397g
            if (r4 != 0) goto L35
            r1.f(r2, r8, r9)
            goto L38
        L35:
            r1.g(r2, r8, r9, r4)
        L38:
            r1 = r3
        L39:
            boolean r2 = r7.hasNext()
            if (r2 != 0) goto Lc
        L3f:
            return
    }
}
