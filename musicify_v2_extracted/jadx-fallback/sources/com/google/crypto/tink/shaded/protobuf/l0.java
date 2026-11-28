package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l0<T, B> {
    public l0() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void a(int r1, int r2, java.lang.Object r3);

    public abstract void b(int r1, long r2, java.lang.Object r4);

    public abstract void c(B r1, int r2, T r3);

    public abstract void d(B r1, int r2, com.google.crypto.tink.shaded.protobuf.AbstractC4857h r3);

    public abstract void e(int r1, long r2, java.lang.Object r4);

    public abstract com.google.crypto.tink.shaded.protobuf.m0 f(java.lang.Object r1);

    public abstract com.google.crypto.tink.shaded.protobuf.m0 g(java.lang.Object r1);

    public abstract int h(T r1);

    public abstract int i(T r1);

    public abstract void j(java.lang.Object r1);

    public abstract com.google.crypto.tink.shaded.protobuf.m0 k(java.lang.Object r1, java.lang.Object r2);

    public final boolean l(B r7, com.google.crypto.tink.shaded.protobuf.e0 r8) throws java.io.IOException {
            r6 = this;
            int r0 = r8.getTag()
            int r1 = r0 >>> 3
            r0 = r0 & 7
            r2 = 1
            if (r0 == 0) goto L64
            if (r0 == r2) goto L5c
            r3 = 2
            if (r0 == r3) goto L54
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
            com.google.crypto.tink.shaded.protobuf.z$a r6 = com.google.crypto.tink.shaded.protobuf.C4874z.b()
            throw r6
        L26:
            r6 = 0
            return r6
        L28:
            com.google.crypto.tink.shaded.protobuf.m0 r0 = r6.m()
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
            com.google.crypto.tink.shaded.protobuf.m0 r8 = r6.p(r0)
            r6.c(r7, r1, r8)
            return r2
        L4c:
            com.google.crypto.tink.shaded.protobuf.z r6 = new com.google.crypto.tink.shaded.protobuf.z
            java.lang.String r7 = "Protocol message end-group tag did not match expected tag."
            r6.<init>(r7)
            throw r6
        L54:
            com.google.crypto.tink.shaded.protobuf.h r8 = r8.o()
            r6.d(r7, r1, r8)
            return r2
        L5c:
            long r3 = r8.a()
            r6.b(r1, r3, r7)
            return r2
        L64:
            long r3 = r8.H()
            r6.e(r1, r3, r7)
            return r2
    }

    public abstract com.google.crypto.tink.shaded.protobuf.m0 m();

    public abstract void n(java.lang.Object r1, B r2);

    public abstract void o(com.google.crypto.tink.shaded.protobuf.AbstractC4871w r1, java.lang.Object r2);

    public abstract com.google.crypto.tink.shaded.protobuf.m0 p(java.lang.Object r1);

    public abstract void q(T r1, com.google.crypto.tink.shaded.protobuf.t0 r2) throws java.io.IOException;

    public abstract void r(T r1, com.google.crypto.tink.shaded.protobuf.t0 r2) throws java.io.IOException;
}
