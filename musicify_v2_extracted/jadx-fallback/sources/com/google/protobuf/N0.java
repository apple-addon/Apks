package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.protobuf.N0 f55791f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f55793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object[] f55794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f55795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f55796e;

    static {
            com.google.protobuf.N0 r0 = new com.google.protobuf.N0
            r1 = 0
            int[] r2 = new int[r1]
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.<init>(r1, r2, r3, r1)
            com.google.protobuf.N0.f55791f = r0
            return
    }

    public N0() {
            r4 = this;
            r0 = 8
            int[] r1 = new int[r0]
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 1
            r3 = 0
            r4.<init>(r3, r1, r0, r2)
            return
    }

    public N0(int r2, int[] r3, java.lang.Object[] r4, boolean r5) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f55795d = r0
            r1.f55792a = r2
            r1.f55793b = r3
            r1.f55794c = r4
            r1.f55796e = r5
            return
    }

    public final void a(int r4) {
            r3 = this;
            int[] r0 = r3.f55793b
            int r1 = r0.length
            if (r4 <= r1) goto L21
            int r1 = r3.f55792a
            int r2 = r1 / 2
            int r2 = r2 + r1
            if (r2 >= r4) goto Ld
            goto Le
        Ld:
            r4 = r2
        Le:
            r1 = 8
            if (r4 >= r1) goto L13
            r4 = r1
        L13:
            int[] r0 = java.util.Arrays.copyOf(r0, r4)
            r3.f55793b = r0
            java.lang.Object[] r0 = r3.f55794c
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.f55794c = r4
        L21:
            return
    }

    public final int b() {
            r6 = this;
            int r0 = r6.f55795d
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            r0 = 0
            r1 = r0
        L8:
            int r2 = r6.f55792a
            if (r0 >= r2) goto L7a
            int[] r2 = r6.f55793b
            r2 = r2[r0]
            int r3 = r2 >>> 3
            r2 = r2 & 7
            if (r2 == 0) goto L68
            r4 = 1
            if (r2 == r4) goto L5a
            r4 = 2
            if (r2 == r4) goto L4f
            r5 = 3
            if (r2 == r5) goto L3c
            r4 = 5
            if (r2 != r4) goto L32
            java.lang.Object[] r2 = r6.f55794c
            r2 = r2[r0]
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            int r2 = com.google.protobuf.AbstractC4896k.g(r3)
        L2f:
            int r2 = r2 + r1
            r1 = r2
            goto L77
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            com.google.protobuf.L$a r0 = com.google.protobuf.L.d()
            r6.<init>(r0)
            throw r6
        L3c:
            int r2 = com.google.protobuf.AbstractC4896k.q(r3)
            int r2 = r2 * r4
            java.lang.Object[] r3 = r6.f55794c
            r3 = r3[r0]
            com.google.protobuf.N0 r3 = (com.google.protobuf.N0) r3
            int r3 = r3.b()
            int r3 = r3 + r2
            int r3 = r3 + r1
            r1 = r3
            goto L77
        L4f:
            java.lang.Object[] r2 = r6.f55794c
            r2 = r2[r0]
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            int r2 = com.google.protobuf.AbstractC4896k.c(r3, r2)
            goto L2f
        L5a:
            java.lang.Object[] r2 = r6.f55794c
            r2 = r2[r0]
            java.lang.Long r2 = (java.lang.Long) r2
            r2.getClass()
            int r2 = com.google.protobuf.AbstractC4896k.h(r3)
            goto L2f
        L68:
            java.lang.Object[] r2 = r6.f55794c
            r2 = r2[r0]
            java.lang.Long r2 = (java.lang.Long) r2
            long r4 = r2.longValue()
            int r2 = com.google.protobuf.AbstractC4896k.t(r3, r4)
            goto L2f
        L77:
            int r0 = r0 + 1
            goto L8
        L7a:
            r6.f55795d = r1
            return r1
    }

    public final void c(int r3, java.lang.Object r4) {
            r2 = this;
            boolean r0 = r2.f55796e
            if (r0 == 0) goto L1a
            int r0 = r2.f55792a
            int r0 = r0 + 1
            r2.a(r0)
            int[] r0 = r2.f55793b
            int r1 = r2.f55792a
            r0[r1] = r3
            java.lang.Object[] r3 = r2.f55794c
            r3[r1] = r4
            int r1 = r1 + 1
            r2.f55792a = r1
            return
        L1a:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
    }

    public final void d(com.google.protobuf.U0 r7) throws java.io.IOException {
            r6 = this;
            int r0 = r6.f55792a
            if (r0 != 0) goto L5
            goto L6c
        L5:
            r0 = r7
            com.google.protobuf.l r0 = (com.google.protobuf.C4898l) r0
            r0.getClass()
            r1 = 0
        Lc:
            int r2 = r6.f55792a
            if (r1 >= r2) goto L6c
            int[] r2 = r6.f55793b
            r2 = r2[r1]
            java.lang.Object[] r3 = r6.f55794c
            r3 = r3[r1]
            int r4 = r2 >>> 3
            r2 = r2 & 7
            if (r2 == 0) goto L60
            r5 = 1
            if (r2 == r5) goto L56
            r5 = 2
            if (r2 == r5) goto L50
            r5 = 3
            if (r2 == r5) goto L3e
            r5 = 5
            if (r2 != r5) goto L34
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            r0.e(r4, r2)
            goto L69
        L34:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            com.google.protobuf.L$a r7 = com.google.protobuf.L.d()
            r6.<init>(r7)
            throw r6
        L3e:
            r0.getClass()
            com.google.protobuf.k r2 = r0.f55908a
            r2.Q(r4, r5)
            com.google.protobuf.N0 r3 = (com.google.protobuf.N0) r3
            r3.d(r7)
            r3 = 4
            r2.Q(r4, r3)
            goto L69
        L50:
            com.google.protobuf.h r3 = (com.google.protobuf.AbstractC4890h) r3
            r0.b(r4, r3)
            goto L69
        L56:
            java.lang.Long r3 = (java.lang.Long) r3
            long r2 = r3.longValue()
            r0.g(r4, r2)
            goto L69
        L60:
            java.lang.Long r3 = (java.lang.Long) r3
            long r2 = r3.longValue()
            r0.l(r4, r2)
        L69:
            int r1 = r1 + 1
            goto Lc
        L6c:
            return
    }

    public final boolean equals(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L4
            return r0
        L4:
            r1 = 0
            if (r9 != 0) goto L8
            return r1
        L8:
            boolean r2 = r9 instanceof com.google.protobuf.N0
            if (r2 != 0) goto Ld
            return r1
        Ld:
            com.google.protobuf.N0 r9 = (com.google.protobuf.N0) r9
            int r2 = r8.f55792a
            int r3 = r9.f55792a
            if (r2 != r3) goto L3e
            int[] r3 = r8.f55793b
            int[] r4 = r9.f55793b
            r5 = r1
        L1a:
            if (r5 >= r2) goto L26
            r6 = r3[r5]
            r7 = r4[r5]
            if (r6 == r7) goto L23
            goto L3e
        L23:
            int r5 = r5 + 1
            goto L1a
        L26:
            java.lang.Object[] r2 = r8.f55794c
            java.lang.Object[] r9 = r9.f55794c
            int r8 = r8.f55792a
            r3 = r1
        L2d:
            if (r3 >= r8) goto L3d
            r4 = r2[r3]
            r5 = r9[r3]
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3a
            goto L3e
        L3a:
            int r3 = r3 + 1
            goto L2d
        L3d:
            return r0
        L3e:
            return r1
    }

    public final int hashCode() {
            r8 = this;
            int r0 = r8.f55792a
            r1 = 527(0x20f, float:7.38E-43)
            int r1 = r1 + r0
            int r1 = r1 * 31
            int[] r2 = r8.f55793b
            r3 = 0
            r4 = 17
            r5 = r3
            r6 = r4
        Le:
            if (r5 >= r0) goto L18
            int r6 = r6 * 31
            r7 = r2[r5]
            int r6 = r6 + r7
            int r5 = r5 + 1
            goto Le
        L18:
            int r1 = r1 + r6
            int r1 = r1 * 31
            java.lang.Object[] r0 = r8.f55794c
            int r8 = r8.f55792a
        L1f:
            if (r3 >= r8) goto L2d
            int r4 = r4 * 31
            r2 = r0[r3]
            int r2 = r2.hashCode()
            int r4 = r4 + r2
            int r3 = r3 + 1
            goto L1f
        L2d:
            int r1 = r1 + r4
            return r1
    }
}
