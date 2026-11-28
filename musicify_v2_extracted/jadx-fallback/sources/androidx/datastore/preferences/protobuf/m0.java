package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.datastore.preferences.protobuf.m0 f30728f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f30730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object[] f30731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f30733e;

    static {
            androidx.datastore.preferences.protobuf.m0 r0 = new androidx.datastore.preferences.protobuf.m0
            r1 = 0
            int[] r2 = new int[r1]
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.<init>(r1, r2, r3, r1)
            androidx.datastore.preferences.protobuf.m0.f30728f = r0
            return
    }

    public m0() {
            r4 = this;
            r0 = 8
            int[] r1 = new int[r0]
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 1
            r3 = 0
            r4.<init>(r3, r1, r0, r2)
            return
    }

    public m0(int r2, int[] r3, java.lang.Object[] r4, boolean r5) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f30732d = r0
            r1.f30729a = r2
            r1.f30730b = r3
            r1.f30731c = r4
            r1.f30733e = r5
            return
    }

    public final void a(int r4) {
            r3 = this;
            int[] r0 = r3.f30730b
            int r1 = r0.length
            if (r4 <= r1) goto L21
            int r1 = r3.f30729a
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
            r3.f30730b = r0
            java.lang.Object[] r0 = r3.f30731c
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.f30731c = r4
        L21:
            return
    }

    public final int b() {
            r6 = this;
            int r0 = r6.f30732d
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            r0 = 0
            r1 = r0
        L8:
            int r2 = r6.f30729a
            if (r0 >= r2) goto L82
            int[] r2 = r6.f30730b
            r2 = r2[r0]
            int r3 = r2 >>> 3
            r2 = r2 & 7
            if (r2 == 0) goto L6c
            r4 = 1
            if (r2 == r4) goto L5c
            r4 = 2
            if (r2 == r4) goto L51
            r5 = 3
            if (r2 == r5) goto L3e
            r4 = 5
            if (r2 != r4) goto L34
            java.lang.Object[] r2 = r6.f30731c
            r2 = r2[r0]
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r3)
            int r2 = r2 + 4
        L31:
            int r2 = r2 + r1
            r1 = r2
            goto L7f
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            androidx.datastore.preferences.protobuf.z$a r0 = androidx.datastore.preferences.protobuf.C2852z.b()
            r6.<init>(r0)
            throw r6
        L3e:
            int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r3)
            int r2 = r2 * r4
            java.lang.Object[] r3 = r6.f30731c
            r3 = r3[r0]
            androidx.datastore.preferences.protobuf.m0 r3 = (androidx.datastore.preferences.protobuf.m0) r3
            int r3 = r3.b()
        L4d:
            int r3 = r3 + r2
            int r3 = r3 + r1
            r1 = r3
            goto L7f
        L51:
            java.lang.Object[] r2 = r6.f30731c
            r2 = r2[r0]
            androidx.datastore.preferences.protobuf.h r2 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r2
            int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.b(r3, r2)
            goto L31
        L5c:
            java.lang.Object[] r2 = r6.f30731c
            r2 = r2[r0]
            java.lang.Long r2 = (java.lang.Long) r2
            r2.getClass()
            int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r3)
            int r2 = r2 + 8
            goto L31
        L6c:
            java.lang.Object[] r2 = r6.f30731c
            r2 = r2[r0]
            java.lang.Long r2 = (java.lang.Long) r2
            long r4 = r2.longValue()
            int r2 = androidx.datastore.preferences.protobuf.AbstractC2838k.h(r3)
            int r3 = androidx.datastore.preferences.protobuf.AbstractC2838k.j(r4)
            goto L4d
        L7f:
            int r0 = r0 + 1
            goto L8
        L82:
            r6.f30732d = r1
            return r1
    }

    public final void c(int r3, java.lang.Object r4) {
            r2 = this;
            boolean r0 = r2.f30733e
            if (r0 == 0) goto L1a
            int r0 = r2.f30729a
            int r0 = r0 + 1
            r2.a(r0)
            int[] r0 = r2.f30730b
            int r1 = r2.f30729a
            r0[r1] = r3
            java.lang.Object[] r3 = r2.f30731c
            r3[r1] = r4
            int r1 = r1 + 1
            r2.f30729a = r1
            return
        L1a:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
    }

    public final void d(androidx.datastore.preferences.protobuf.s0 r7) throws java.io.IOException {
            r6 = this;
            int r0 = r6.f30729a
            if (r0 != 0) goto L6
            goto L73
        L6:
            r0 = r7
            androidx.datastore.preferences.protobuf.l r0 = (androidx.datastore.preferences.protobuf.C2839l) r0
            r0.getClass()
            r1 = 0
        Ld:
            int r2 = r6.f30729a
            if (r1 >= r2) goto L73
            int[] r2 = r6.f30730b
            r2 = r2[r1]
            java.lang.Object[] r3 = r6.f30731c
            r3 = r3[r1]
            int r4 = r2 >>> 3
            r2 = r2 & 7
            if (r2 == 0) goto L65
            r5 = 1
            if (r2 == r5) goto L59
            r5 = 2
            if (r2 == r5) goto L53
            r5 = 3
            if (r2 == r5) goto L41
            r5 = 5
            if (r2 != r5) goto L37
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            androidx.datastore.preferences.protobuf.k r3 = r0.f30725a
            r3.q(r4, r2)
            goto L70
        L37:
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            androidx.datastore.preferences.protobuf.z$a r7 = androidx.datastore.preferences.protobuf.C2852z.b()
            r6.<init>(r7)
            throw r6
        L41:
            r0.getClass()
            androidx.datastore.preferences.protobuf.k r2 = r0.f30725a
            r2.C(r4, r5)
            androidx.datastore.preferences.protobuf.m0 r3 = (androidx.datastore.preferences.protobuf.m0) r3
            r3.d(r7)
            r3 = 4
            r2.C(r4, r3)
            goto L70
        L53:
            androidx.datastore.preferences.protobuf.h r3 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r3
            r0.a(r4, r3)
            goto L70
        L59:
            java.lang.Long r3 = (java.lang.Long) r3
            long r2 = r3.longValue()
            androidx.datastore.preferences.protobuf.k r5 = r0.f30725a
            r5.s(r4, r2)
            goto L70
        L65:
            java.lang.Long r3 = (java.lang.Long) r3
            long r2 = r3.longValue()
            androidx.datastore.preferences.protobuf.k r5 = r0.f30725a
            r5.F(r4, r2)
        L70:
            int r1 = r1 + 1
            goto Ld
        L73:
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
            boolean r2 = r9 instanceof androidx.datastore.preferences.protobuf.m0
            if (r2 != 0) goto Ld
            return r1
        Ld:
            androidx.datastore.preferences.protobuf.m0 r9 = (androidx.datastore.preferences.protobuf.m0) r9
            int r2 = r8.f30729a
            int r3 = r9.f30729a
            if (r2 != r3) goto L3e
            int[] r3 = r8.f30730b
            int[] r4 = r9.f30730b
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
            java.lang.Object[] r2 = r8.f30731c
            java.lang.Object[] r9 = r9.f30731c
            int r8 = r8.f30729a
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
            int r0 = r8.f30729a
            r1 = 527(0x20f, float:7.38E-43)
            int r1 = r1 + r0
            int r1 = r1 * 31
            int[] r2 = r8.f30730b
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
            java.lang.Object[] r0 = r8.f30731c
            int r8 = r8.f30729a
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
