package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends androidx.datastore.preferences.protobuf.l0<androidx.datastore.preferences.protobuf.m0, androidx.datastore.preferences.protobuf.m0> {
    @Override // androidx.datastore.preferences.protobuf.l0
    public final void a(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r3 = (androidx.datastore.preferences.protobuf.m0) r3
            int r0 = r1 << 3
            r0 = r0 | 5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r3.c(r0, r1)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void b(int r1, long r2, java.lang.Object r4) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r4 = (androidx.datastore.preferences.protobuf.m0) r4
            int r0 = r1 << 3
            r0 = r0 | 1
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r4.c(r0, r1)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void c(androidx.datastore.preferences.protobuf.m0 r1, int r2, androidx.datastore.preferences.protobuf.m0 r3) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r1 = (androidx.datastore.preferences.protobuf.m0) r1
            androidx.datastore.preferences.protobuf.m0 r3 = (androidx.datastore.preferences.protobuf.m0) r3
            int r0 = r2 << 3
            r0 = r0 | 3
            r1.c(r0, r3)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void d(androidx.datastore.preferences.protobuf.m0 r1, int r2, androidx.datastore.preferences.protobuf.AbstractC2835h r3) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r1 = (androidx.datastore.preferences.protobuf.m0) r1
            int r0 = r2 << 3
            r0 = r0 | 2
            r1.c(r0, r3)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void e(int r1, long r2, java.lang.Object r4) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r4 = (androidx.datastore.preferences.protobuf.m0) r4
            int r0 = r1 << 3
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r4.c(r0, r1)
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final androidx.datastore.preferences.protobuf.m0 f(java.lang.Object r2) {
            r1 = this;
            androidx.datastore.preferences.protobuf.w r2 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r2
            androidx.datastore.preferences.protobuf.m0 r1 = r2.unknownFields
            androidx.datastore.preferences.protobuf.m0 r0 = androidx.datastore.preferences.protobuf.m0.f30728f
            if (r1 != r0) goto Lf
            androidx.datastore.preferences.protobuf.m0 r1 = new androidx.datastore.preferences.protobuf.m0
            r1.<init>()
            r2.unknownFields = r1
        Lf:
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final androidx.datastore.preferences.protobuf.m0 g(java.lang.Object r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            androidx.datastore.preferences.protobuf.m0 r0 = r1.unknownFields
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final int h(androidx.datastore.preferences.protobuf.m0 r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r1 = (androidx.datastore.preferences.protobuf.m0) r1
            int r0 = r1.b()
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final int i(androidx.datastore.preferences.protobuf.m0 r7) {
            r6 = this;
            androidx.datastore.preferences.protobuf.m0 r7 = (androidx.datastore.preferences.protobuf.m0) r7
            int r6 = r7.f30732d
            r0 = -1
            if (r6 == r0) goto L8
            return r6
        L8:
            r6 = 0
            r0 = r6
        La:
            int r1 = r7.f30729a
            if (r6 >= r1) goto L34
            int[] r1 = r7.f30730b
            r1 = r1[r6]
            r2 = 3
            int r1 = r1 >>> r2
            java.lang.Object[] r3 = r7.f30731c
            r3 = r3[r6]
            androidx.datastore.preferences.protobuf.h r3 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r3
            r4 = 1
            int r4 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r4)
            r5 = 2
            int r4 = r4 * r5
            int r5 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r5)
            int r1 = androidx.datastore.preferences.protobuf.AbstractC2838k.i(r1)
            int r1 = r1 + r5
            int r1 = r1 + r4
            int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.b(r2, r3)
            int r2 = r2 + r1
            int r0 = r0 + r2
            int r6 = r6 + 1
            goto La
        L34:
            r7.f30732d = r0
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void j(java.lang.Object r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            androidx.datastore.preferences.protobuf.m0 r0 = r1.unknownFields
            boolean r1 = r0.f30733e
            if (r1 == 0) goto Lb
            r1 = 0
            r0.f30733e = r1
        Lb:
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final androidx.datastore.preferences.protobuf.m0 k(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            androidx.datastore.preferences.protobuf.m0 r6 = (androidx.datastore.preferences.protobuf.m0) r6
            androidx.datastore.preferences.protobuf.m0 r7 = (androidx.datastore.preferences.protobuf.m0) r7
            androidx.datastore.preferences.protobuf.m0 r5 = androidx.datastore.preferences.protobuf.m0.f30728f
            boolean r0 = r5.equals(r7)
            if (r0 == 0) goto Ld
            return r6
        Ld:
            boolean r0 = r5.equals(r6)
            r1 = 0
            if (r0 == 0) goto L3e
            int r5 = r6.f30729a
            int r0 = r7.f30729a
            int r5 = r5 + r0
            int[] r0 = r6.f30730b
            int[] r0 = java.util.Arrays.copyOf(r0, r5)
            int[] r2 = r7.f30730b
            int r3 = r6.f30729a
            int r4 = r7.f30729a
            java.lang.System.arraycopy(r2, r1, r0, r3, r4)
            java.lang.Object[] r2 = r6.f30731c
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r5)
            java.lang.Object[] r3 = r7.f30731c
            int r6 = r6.f30729a
            int r7 = r7.f30729a
            java.lang.System.arraycopy(r3, r1, r2, r6, r7)
            androidx.datastore.preferences.protobuf.m0 r6 = new androidx.datastore.preferences.protobuf.m0
            r7 = 1
            r6.<init>(r5, r0, r2, r7)
            return r6
        L3e:
            r6.getClass()
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L48
            return r6
        L48:
            boolean r5 = r6.f30733e
            if (r5 == 0) goto L6d
            int r5 = r6.f30729a
            int r0 = r7.f30729a
            int r5 = r5 + r0
            r6.a(r5)
            int[] r0 = r7.f30730b
            int[] r2 = r6.f30730b
            int r3 = r6.f30729a
            int r4 = r7.f30729a
            java.lang.System.arraycopy(r0, r1, r2, r3, r4)
            java.lang.Object[] r0 = r7.f30731c
            java.lang.Object[] r2 = r6.f30731c
            int r3 = r6.f30729a
            int r7 = r7.f30729a
            java.lang.System.arraycopy(r0, r1, r2, r3, r7)
            r6.f30729a = r5
            return r6
        L6d:
            java.lang.UnsupportedOperationException r5 = new java.lang.UnsupportedOperationException
            r5.<init>()
            throw r5
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final androidx.datastore.preferences.protobuf.m0 m() {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r0 = new androidx.datastore.preferences.protobuf.m0
            r0.<init>()
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void n(java.lang.Object r1, androidx.datastore.preferences.protobuf.m0 r2) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r2 = (androidx.datastore.preferences.protobuf.m0) r2
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            r1.unknownFields = r2
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void o(java.lang.Object r1, androidx.datastore.preferences.protobuf.m0 r2) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r2 = (androidx.datastore.preferences.protobuf.m0) r2
            androidx.datastore.preferences.protobuf.w r1 = (androidx.datastore.preferences.protobuf.AbstractC2849w) r1
            r1.unknownFields = r2
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final androidx.datastore.preferences.protobuf.m0 p(java.lang.Object r1) {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r1 = (androidx.datastore.preferences.protobuf.m0) r1
            boolean r0 = r1.f30733e
            if (r0 == 0) goto L9
            r0 = 0
            r1.f30733e = r0
        L9:
            return r1
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void q(androidx.datastore.preferences.protobuf.m0 r3, androidx.datastore.preferences.protobuf.s0 r4) throws java.io.IOException {
            r2 = this;
            androidx.datastore.preferences.protobuf.m0 r3 = (androidx.datastore.preferences.protobuf.m0) r3
            r3.getClass()
            androidx.datastore.preferences.protobuf.l r4 = (androidx.datastore.preferences.protobuf.C2839l) r4
            r4.getClass()
            androidx.datastore.preferences.protobuf.s0$a r2 = androidx.datastore.preferences.protobuf.s0.a.ASCENDING
            androidx.datastore.preferences.protobuf.s0$a r0 = androidx.datastore.preferences.protobuf.s0.a.DESCENDING
            if (r2 != r0) goto L26
            int r2 = r3.f30729a
            int r2 = r2 + (-1)
        L14:
            if (r2 < 0) goto L3b
            int[] r0 = r3.f30730b
            r0 = r0[r2]
            int r0 = r0 >>> 3
            java.lang.Object[] r1 = r3.f30731c
            r1 = r1[r2]
            r4.c(r0, r1)
            int r2 = r2 + (-1)
            goto L14
        L26:
            r2 = 0
        L27:
            int r0 = r3.f30729a
            if (r2 >= r0) goto L3b
            int[] r0 = r3.f30730b
            r0 = r0[r2]
            int r0 = r0 >>> 3
            java.lang.Object[] r1 = r3.f30731c
            r1 = r1[r2]
            r4.c(r0, r1)
            int r2 = r2 + 1
            goto L27
        L3b:
            return
    }

    @Override // androidx.datastore.preferences.protobuf.l0
    public final void r(androidx.datastore.preferences.protobuf.m0 r1, androidx.datastore.preferences.protobuf.s0 r2) throws java.io.IOException {
            r0 = this;
            androidx.datastore.preferences.protobuf.m0 r1 = (androidx.datastore.preferences.protobuf.m0) r1
            r1.d(r2)
            return
    }
}
