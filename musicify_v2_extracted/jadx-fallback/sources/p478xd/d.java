package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p518zd.AbstractC7063d {
    private static final long serialVersionUID = 29;

    @Override // p303od.l
    public final void f(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
            r1 = this;
            yd.j r0 = r1.f87406j
            if (r0 == 0) goto Lc
            r3.h(r2)
            r0 = 1
            r1.p(r2, r3, r4, r0)
            return
        Lc:
            r3.l0(r2)
            java.lang.Object r0 = r1.f87404g
            if (r0 != 0) goto L1a
            r1.t(r2, r3, r4)
            r3.m()
            return
        L1a:
            r1.u(r4)
            r1 = 0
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
            r1 = this;
            yd.j r0 = r1.f87406j
            if (r0 != 0) goto L12
            xd.a r0 = r1.f87403f
            if (r0 != 0) goto L12
            java.lang.Object r0 = r1.f87404g
            if (r0 != 0) goto L12
            yd.b r0 = new yd.b
            r0.<init>(r1)
            return r0
        L12:
            return r1
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.Class<T> r1 = r1.f87388a
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "BeanSerializer for "
            java.lang.String r1 = r0.concat(r1)
            return r1
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d v(java.lang.Object r3) {
            r2 = this;
            xd.d r0 = new xd.d
            yd.j r1 = r2.f87406j
            r0.<init>(r2, r1, r3)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d w(java.util.Set<java.lang.String> r2) {
            r1 = this;
            xd.d r0 = new xd.d
            r0.<init>(r1, r2)
            return r0
    }

    @Override // p518zd.AbstractC7063d
    public final p518zd.AbstractC7063d x(p498yd.j r3) {
            r2 = this;
            xd.d r0 = new xd.d
            java.lang.Object r1 = r2.f87404g
            r0.<init>(r2, r3, r1)
            return r0
    }
}
