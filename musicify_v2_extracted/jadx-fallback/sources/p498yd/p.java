package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends p303od.l<java.lang.Object> implements p478xd.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p440vd.d f85253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f85254b;

    public p(p440vd.d r1, p303od.l<?> r2) {
            r0 = this;
            r0.<init>()
            r0.f85253a = r1
            r0.f85254b = r2
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r3, p303od.c r4) throws p303od.i {
            r2 = this;
            od.l<java.lang.Object> r0 = r2.f85254b
            boolean r1 = r0 instanceof p478xd.h
            if (r1 == 0) goto Lb
            od.l r3 = r3.r(r0, r4)
            goto Lc
        Lb:
            r3 = r0
        Lc:
            if (r3 != r0) goto Lf
            return r2
        Lf:
            yd.p r4 = new yd.p
            vd.d r2 = r2.f85253a
            r4.<init>(r2, r3)
            return r4
    }

    @Override // p303od.l
    public final java.lang.Class<java.lang.Object> c() {
            r0 = this;
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
            r1 = this;
            od.l<java.lang.Object> r0 = r1.f85254b
            vd.d r1 = r1.f85253a
            r0.g(r2, r3, r4, r1)
            return
    }

    @Override // p303od.l
    public final void g(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3, p440vd.d r4) throws java.io.IOException {
            r0 = this;
            od.l<java.lang.Object> r0 = r0.f85254b
            r0.g(r1, r2, r3, r4)
            return
    }
}
