package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O0 extends com.google.protobuf.L0<com.google.protobuf.N0, com.google.protobuf.N0> {
    @Override // com.google.protobuf.L0
    public final void a(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            com.google.protobuf.N0 r3 = (com.google.protobuf.N0) r3
            int r0 = r1 << 3
            r0 = r0 | 5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r3.c(r0, r1)
            return
    }

    @Override // com.google.protobuf.L0
    public final void b(int r1, long r2, java.lang.Object r4) {
            r0 = this;
            com.google.protobuf.N0 r4 = (com.google.protobuf.N0) r4
            int r0 = r1 << 3
            r0 = r0 | 1
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r4.c(r0, r1)
            return
    }

    @Override // com.google.protobuf.L0
    public final void c(com.google.protobuf.N0 r1, int r2, com.google.protobuf.N0 r3) {
            r0 = this;
            com.google.protobuf.N0 r1 = (com.google.protobuf.N0) r1
            com.google.protobuf.N0 r3 = (com.google.protobuf.N0) r3
            int r0 = r2 << 3
            r0 = r0 | 3
            r1.c(r0, r3)
            return
    }

    @Override // com.google.protobuf.L0
    public final void d(com.google.protobuf.N0 r1, int r2, com.google.protobuf.AbstractC4890h r3) {
            r0 = this;
            com.google.protobuf.N0 r1 = (com.google.protobuf.N0) r1
            int r0 = r2 << 3
            r0 = r0 | 2
            r1.c(r0, r3)
            return
    }

    @Override // com.google.protobuf.L0
    public final void e(int r1, long r2, java.lang.Object r4) {
            r0 = this;
            com.google.protobuf.N0 r4 = (com.google.protobuf.N0) r4
            int r0 = r1 << 3
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r4.c(r0, r1)
            return
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.N0 f(java.lang.Object r2) {
            r1 = this;
            com.google.protobuf.H r2 = (com.google.protobuf.H) r2
            com.google.protobuf.N0 r1 = r2.f55698b
            com.google.protobuf.N0 r0 = com.google.protobuf.N0.f55791f
            if (r1 != r0) goto Lf
            com.google.protobuf.N0 r1 = new com.google.protobuf.N0
            r1.<init>()
            r2.f55698b = r1
        Lf:
            return r1
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.N0 g(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.H r1 = (com.google.protobuf.H) r1
            com.google.protobuf.N0 r0 = r1.f55698b
            return r0
    }

    @Override // com.google.protobuf.L0
    public final int h(com.google.protobuf.N0 r1) {
            r0 = this;
            com.google.protobuf.N0 r1 = (com.google.protobuf.N0) r1
            int r0 = r1.b()
            return r0
    }

    @Override // com.google.protobuf.L0
    public final int i(com.google.protobuf.N0 r7) {
            r6 = this;
            com.google.protobuf.N0 r7 = (com.google.protobuf.N0) r7
            int r6 = r7.f55795d
            r0 = -1
            if (r6 == r0) goto L8
            return r6
        L8:
            r6 = 0
            r0 = r6
        La:
            int r1 = r7.f55792a
            if (r6 >= r1) goto L2f
            int[] r1 = r7.f55793b
            r1 = r1[r6]
            r2 = 3
            int r1 = r1 >>> r2
            java.lang.Object[] r3 = r7.f55794c
            r3 = r3[r6]
            com.google.protobuf.h r3 = (com.google.protobuf.AbstractC4890h) r3
            r4 = 1
            int r4 = com.google.protobuf.AbstractC4896k.q(r4)
            r5 = 2
            int r4 = r4 * r5
            int r1 = com.google.protobuf.AbstractC4896k.r(r5, r1)
            int r1 = r1 + r4
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r2 = r2 + r1
            int r0 = r0 + r2
            int r6 = r6 + 1
            goto La
        L2f:
            r7.f55795d = r0
            return r0
    }

    @Override // com.google.protobuf.L0
    public final void j(java.lang.Object r1) {
            r0 = this;
            com.google.protobuf.H r1 = (com.google.protobuf.H) r1
            com.google.protobuf.N0 r0 = r1.f55698b
            r1 = 0
            r0.f55796e = r1
            return
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.N0 k(com.google.protobuf.N0 r6, com.google.protobuf.N0 r7) {
            r5 = this;
            com.google.protobuf.N0 r6 = (com.google.protobuf.N0) r6
            com.google.protobuf.N0 r7 = (com.google.protobuf.N0) r7
            com.google.protobuf.N0 r5 = com.google.protobuf.N0.f55791f
            boolean r0 = r5.equals(r7)
            if (r0 == 0) goto Ld
            return r6
        Ld:
            boolean r0 = r5.equals(r6)
            r1 = 0
            if (r0 == 0) goto L3e
            int r5 = r6.f55792a
            int r0 = r7.f55792a
            int r5 = r5 + r0
            int[] r0 = r6.f55793b
            int[] r0 = java.util.Arrays.copyOf(r0, r5)
            int[] r2 = r7.f55793b
            int r3 = r6.f55792a
            int r4 = r7.f55792a
            java.lang.System.arraycopy(r2, r1, r0, r3, r4)
            java.lang.Object[] r2 = r6.f55794c
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r5)
            java.lang.Object[] r3 = r7.f55794c
            int r6 = r6.f55792a
            int r7 = r7.f55792a
            java.lang.System.arraycopy(r3, r1, r2, r6, r7)
            com.google.protobuf.N0 r6 = new com.google.protobuf.N0
            r7 = 1
            r6.<init>(r5, r0, r2, r7)
            return r6
        L3e:
            r6.getClass()
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L48
            return r6
        L48:
            boolean r5 = r6.f55796e
            if (r5 == 0) goto L6d
            int r5 = r6.f55792a
            int r0 = r7.f55792a
            int r5 = r5 + r0
            r6.a(r5)
            int[] r0 = r7.f55793b
            int[] r2 = r6.f55793b
            int r3 = r6.f55792a
            int r4 = r7.f55792a
            java.lang.System.arraycopy(r0, r1, r2, r3, r4)
            java.lang.Object[] r0 = r7.f55794c
            java.lang.Object[] r2 = r6.f55794c
            int r3 = r6.f55792a
            int r7 = r7.f55792a
            java.lang.System.arraycopy(r0, r1, r2, r3, r7)
            r6.f55792a = r5
            return r6
        L6d:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            r5.<init>()
            throw r5
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.N0 m() {
            r0 = this;
            com.google.protobuf.N0 r0 = new com.google.protobuf.N0
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.L0
    public final void n(java.lang.Object r1, com.google.protobuf.N0 r2) {
            r0 = this;
            com.google.protobuf.N0 r2 = (com.google.protobuf.N0) r2
            com.google.protobuf.H r1 = (com.google.protobuf.H) r1
            r1.f55698b = r2
            return
    }

    @Override // com.google.protobuf.L0
    public final void o(java.lang.Object r1, com.google.protobuf.N0 r2) {
            r0 = this;
            com.google.protobuf.N0 r2 = (com.google.protobuf.N0) r2
            com.google.protobuf.H r1 = (com.google.protobuf.H) r1
            r1.f55698b = r2
            return
    }

    @Override // com.google.protobuf.L0
    public final boolean p(com.google.protobuf.y0 r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.protobuf.L0
    public final com.google.protobuf.N0 q(com.google.protobuf.N0 r1) {
            r0 = this;
            com.google.protobuf.N0 r1 = (com.google.protobuf.N0) r1
            r0 = 0
            r1.f55796e = r0
            return r1
    }

    @Override // com.google.protobuf.L0
    public final void r(com.google.protobuf.N0 r3, com.google.protobuf.U0 r4) throws java.io.IOException {
            r2 = this;
            com.google.protobuf.N0 r3 = (com.google.protobuf.N0) r3
            r3.getClass()
            com.google.protobuf.l r4 = (com.google.protobuf.C4898l) r4
            r4.getClass()
            com.google.protobuf.U0$a r2 = com.google.protobuf.U0.a.ASCENDING
            com.google.protobuf.U0$a r0 = com.google.protobuf.U0.a.DESCENDING
            if (r2 != r0) goto L26
            int r2 = r3.f55792a
            int r2 = r2 + (-1)
        L14:
            if (r2 < 0) goto L3b
            int[] r0 = r3.f55793b
            r0 = r0[r2]
            int r0 = r0 >>> 3
            java.lang.Object[] r1 = r3.f55794c
            r1 = r1[r2]
            r4.o(r0, r1)
            int r2 = r2 + (-1)
            goto L14
        L26:
            r2 = 0
        L27:
            int r0 = r3.f55792a
            if (r2 >= r0) goto L3b
            int[] r0 = r3.f55793b
            r0 = r0[r2]
            int r0 = r0 >>> 3
            java.lang.Object[] r1 = r3.f55794c
            r1 = r1[r2]
            r4.o(r0, r1)
            int r2 = r2 + 1
            goto L27
        L3b:
            return
    }

    @Override // com.google.protobuf.L0
    public final void s(com.google.protobuf.N0 r1, com.google.protobuf.U0 r2) throws java.io.IOException {
            r0 = this;
            com.google.protobuf.N0 r1 = (com.google.protobuf.N0) r1
            r1.d(r2)
            return
    }
}
