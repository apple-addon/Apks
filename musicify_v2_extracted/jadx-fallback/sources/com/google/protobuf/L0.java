package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class L0<T, B> {
    public L0() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void a(int r1, int r2, java.lang.Object r3);

    public abstract void b(int r1, long r2, java.lang.Object r4);

    public abstract void c(B r1, int r2, T r3);

    public abstract void d(B r1, int r2, com.google.protobuf.AbstractC4890h r3);

    public abstract void e(int r1, long r2, java.lang.Object r4);

    public abstract B f(java.lang.Object r1);

    public abstract T g(java.lang.Object r1);

    public abstract int h(T r1);

    public abstract int i(T r1);

    public abstract void j(java.lang.Object r1);

    public abstract T k(T r1, T r2);

    public final boolean l(B r7, com.google.protobuf.y0 r8) throws java.io.IOException {
            r6 = this;
            int r0 = r8.getTag()
            int r1 = r0 >>> 3
            r0 = r0 & 7
            r2 = 1
            if (r0 == 0) goto L61
            if (r0 == r2) goto L59
            r3 = 2
            if (r0 == r3) goto L51
            r3 = 3
            r4 = 4
            if (r0 == r3) goto L28
            if (r0 == r4) goto L26
            r3 = 5
            if (r0 != r3) goto L21
            int r8 = r8.u()
            r6.a(r1, r8, r7)
            return r2
        L21:
            com.google.protobuf.L$a r6 = com.google.protobuf.L.d()
            throw r6
        L26:
            r6 = 0
            return r6
        L28:
            java.lang.Object r0 = r6.m()
            int r3 = r1 << 3
            r3 = r3 | r4
        L2f:
            int r4 = r8.A()
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L3e
            boolean r4 = r6.l(r0, r8)
            if (r4 != 0) goto L2f
        L3e:
            int r8 = r8.getTag()
            if (r3 != r8) goto L4c
            java.lang.Object r8 = r6.q(r0)
            r6.c(r7, r1, r8)
            return r2
        L4c:
            com.google.protobuf.L r6 = com.google.protobuf.L.a()
            throw r6
        L51:
            com.google.protobuf.h r8 = r8.o()
            r6.d(r7, r1, r8)
            return r2
        L59:
            long r3 = r8.a()
            r6.b(r1, r3, r7)
            return r2
        L61:
            long r3 = r8.H()
            r6.e(r1, r3, r7)
            return r2
    }

    public abstract B m();

    public abstract void n(java.lang.Object r1, B r2);

    public abstract void o(java.lang.Object r1, T r2);

    public abstract boolean p(com.google.protobuf.y0 r1);

    public abstract T q(B r1);

    public abstract void r(T r1, com.google.protobuf.U0 r2) throws java.io.IOException;

    public abstract void s(T r1, com.google.protobuf.U0 r2) throws java.io.IOException;
}
