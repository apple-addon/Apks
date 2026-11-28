package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends p518zd.AbstractC7063d {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Bd.n f85256x;

    public s(p498yd.s r1, java.util.Set<java.lang.String> r2) {
            r0 = this;
            r0.<init>(r1, r2)
            Bd.n r1 = r1.f85256x
            r0.f85256x = r1
            return
    }

    public s(p498yd.s r2, p498yd.j r3) {
            r1 = this;
            java.lang.Object r0 = r2.f87404g
            r1.<init>(r2, r3, r0)
            Bd.n r2 = r2.f85256x
            r1.f85256x = r2
            return
    }

    public s(p498yd.s r1, p498yd.j r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            Bd.n r1 = r1.f85256x
            r0.f85256x = r1
            return
    }

    public s(p518zd.AbstractC7063d r1, Bd.n r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f85256x = r2
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
            r1 = this;
            r3.h(r2)
            yd.j r0 = r1.f87406j
            if (r0 == 0) goto Lc
            r0 = 0
            r1.p(r2, r3, r4, r0)
            return
        Lc:
            java.lang.Object r0 = r1.f87404g
            if (r0 != 0) goto L14
            r1.t(r2, r3, r4)
            return
        L14:
            r1.u(r4)
            r1 = 0
            throw r1
    }

    @Override // p518zd.AbstractC7063d, p303od.l
    public final void g(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5, p440vd.d r6) throws java.io.IOException {
            r2 = this;
            od.v r0 = p303od.v.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS
            od.u r1 = r5.f67407a
            boolean r0 = r1.j(r0)
            r1 = 0
            if (r0 == 0) goto L1f
            java.lang.Class<T> r2 = r2.f87388a
            if (r2 != 0) goto L10
            goto L19
        L10:
            Ad.n r3 = r5.o()
            Ad.m r4 = Ad.n.f464d
            r3.b(r1, r2, r4)
        L19:
            java.lang.String r2 = "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`"
            r5.u(r2)
            throw r1
        L1f:
            r4.h(r3)
            yd.j r0 = r2.f87406j
            if (r0 == 0) goto L2a
            r2.o(r3, r4, r5, r6)
            return
        L2a:
            java.lang.Object r6 = r2.f87404g
            if (r6 != 0) goto L32
            r2.t(r3, r4, r5)
            return
        L32:
            r2.u(r5)
            throw r1
    }

    @Override // p303od.l
    public final p303od.l<java.lang.Object> h(Bd.n r2) {
            r1 = this;
            yd.s r0 = new yd.s
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d r() {
            r0 = this;
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.Class<T> r1 = r1.f87388a
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "UnwrappingBeanSerializer for "
            java.lang.String r1 = r0.concat(r1)
            return r1
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d v(java.lang.Object r3) {
            r2 = this;
            yd.s r0 = new yd.s
            yd.j r1 = r2.f87406j
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d w(java.util.Set<java.lang.String> r2) {
            r1 = this;
            yd.s r0 = new yd.s
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d x(p498yd.j r2) {
            r1 = this;
            yd.s r0 = new yd.s
            r0.<init>(r1, r2)
            return r0
    }
}
