package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends p303od.l<java.lang.Object> {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.Class<T> c() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean e() {
            r0 = this;
            boolean r0 = r0 instanceof p498yd.s
            return r0
    }

    public abstract void f(T r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException;

    public void g(T r3, com.fasterxml.jackson.core.f r4, p303od.w r5, p440vd.d r6) throws java.io.IOException {
            r2 = this;
            java.lang.Class r4 = r2.c()
            if (r4 != 0) goto La
            java.lang.Class r4 = r3.getClass()
        La:
            java.lang.String r3 = r4.getName()
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.String r6 = "Type id handling not implemented for type "
            java.lang.String r0 = " (by serializer of type "
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1344j.e(r6, r3, r0, r2, r1)
            Ad.n r3 = r5.o()
            Ad.m r6 = Ad.n.f464d
            r0 = 0
            r3.b(r0, r4, r6)
            r5.u(r2)
            throw r0
    }

    public p303od.l<T> h(Bd.n r1) {
            r0 = this;
            return r0
    }

    public boolean i() {
            r0 = this;
            r0 = 0
            return r0
    }
}
