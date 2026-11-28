package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H extends com.google.android.gms.internal.play_billing.AbstractC4839z implements java.util.Set {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f53957c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient com.google.android.gms.internal.play_billing.D f53958b;

    public H() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int s(int r5) {
            r0 = 2
            int r5 = java.lang.Math.max(r5, r0)
            r0 = 751619276(0x2ccccccc, float:5.8207657E-12)
            if (r5 >= r0) goto L1f
            int r0 = r5 + (-1)
            int r0 = java.lang.Integer.highestOneBit(r0)
        L10:
            int r0 = r0 + r0
            double r1 = (double) r0
            r3 = 4604480259023595110(0x3fe6666666666666, double:0.7)
            double r1 = r1 * r3
            double r3 = (double) r5
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L1e
            goto L10
        L1e:
            return r0
        L1f:
            r0 = 1073741824(0x40000000, float:2.0)
            if (r5 >= r0) goto L24
            return r0
        L24:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "collection too large"
            r5.<init>(r0)
            throw r5
    }

    public static com.google.android.gms.internal.play_billing.H y(int r13, java.lang.Object... r14) {
            if (r13 == 0) goto L82
            r0 = 1
            r1 = 0
            if (r13 == r0) goto L77
            int r2 = s(r13)
            java.lang.Object[] r8 = new java.lang.Object[r2]
            int r5 = r2 + (-1)
            r3 = r1
            r4 = r3
            r6 = r4
        L11:
            if (r3 >= r13) goto L46
            r7 = r14[r3]
            if (r7 == 0) goto L3a
            int r9 = r7.hashCode()
            int r10 = D1.c.y(r9)
        L1f:
            r11 = r10 & r5
            r12 = r8[r11]
            if (r12 != 0) goto L2e
            int r10 = r6 + 1
            r14[r6] = r7
            r8[r11] = r7
            int r4 = r4 + r9
            r6 = r10
            goto L37
        L2e:
            boolean r11 = r12.equals(r7)
            if (r11 != 0) goto L37
            int r10 = r10 + 1
            goto L1f
        L37:
            int r3 = r3 + 1
            goto L11
        L3a:
            java.lang.NullPointerException r13 = new java.lang.NullPointerException
            java.lang.String r14 = "at index "
            java.lang.String r14 = F9.c.a(r3, r14)
            r13.<init>(r14)
            throw r13
        L46:
            r3 = 0
            java.util.Arrays.fill(r14, r6, r13, r3)
            if (r6 != r0) goto L57
            r13 = r14[r1]
            java.util.Objects.requireNonNull(r13)
            com.google.android.gms.internal.play_billing.Q r14 = new com.google.android.gms.internal.play_billing.Q
            r14.<init>(r13)
            return r14
        L57:
            int r2 = r2 / 2
            int r13 = s(r6)
            if (r13 >= r2) goto L64
            com.google.android.gms.internal.play_billing.H r13 = y(r6, r14)
            return r13
        L64:
            int r13 = r14.length
            int r0 = r13 >> 1
            int r13 = r13 >> 2
            int r0 = r0 + r13
            if (r6 >= r0) goto L70
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r6)
        L70:
            r7 = r14
            com.google.android.gms.internal.play_billing.P r3 = new com.google.android.gms.internal.play_billing.P
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        L77:
            r13 = r14[r1]
            java.util.Objects.requireNonNull(r13)
            com.google.android.gms.internal.play_billing.Q r14 = new com.google.android.gms.internal.play_billing.Q
            r14.<init>(r13)
            return r14
        L82:
            com.google.android.gms.internal.play_billing.P r13 = com.google.android.gms.internal.play_billing.P.f54002k
            return r13
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.android.gms.internal.play_billing.H
            r2 = 0
            if (r1 == 0) goto L23
            boolean r1 = r4 instanceof com.google.android.gms.internal.play_billing.P
            if (r1 == 0) goto L23
            r1 = r5
            com.google.android.gms.internal.play_billing.H r1 = (com.google.android.gms.internal.play_billing.H) r1
            r1.getClass()
            boolean r1 = r1 instanceof com.google.android.gms.internal.play_billing.P
            if (r1 == 0) goto L23
            int r1 = r4.hashCode()
            int r3 = r5.hashCode()
            if (r1 != r3) goto L22
            goto L23
        L22:
            return r2
        L23:
            if (r5 != r4) goto L26
            return r0
        L26:
            boolean r1 = r5 instanceof java.util.Set
            if (r1 == 0) goto L3e
            java.util.Set r5 = (java.util.Set) r5
            int r1 = r4.size()     // Catch: java.lang.Throwable -> L3e
            int r3 = r5.size()     // Catch: java.lang.Throwable -> L3e
            if (r1 != r3) goto L3e
            boolean r4 = r4.containsAll(r5)     // Catch: java.lang.Throwable -> L3e
            if (r4 != 0) goto L3d
            return r2
        L3d:
            return r0
        L3e:
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z
    public com.google.android.gms.internal.play_billing.D g() {
            r1 = this;
            com.google.android.gms.internal.play_billing.D r0 = r1.f53958b
            if (r0 != 0) goto La
            com.google.android.gms.internal.play_billing.D r0 = r1.u()
            r1.f53958b = r0
        La:
            return r0
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
            r3 = this;
            java.util.Iterator r3 = r3.iterator()
            r0 = 0
            r1 = r0
        L6:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r3.next()
            if (r2 == 0) goto L17
            int r2 = r2.hashCode()
            goto L18
        L17:
            r2 = r0
        L18:
            int r1 = r1 + r2
            goto L6
        L1a:
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4839z, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* bridge */ /* synthetic */ java.util.Iterator iterator() {
            r0 = this;
            com.google.android.gms.internal.play_billing.S r0 = r0.n()
            return r0
    }

    public com.google.android.gms.internal.play_billing.D u() {
            r1 = this;
            java.lang.Object[] r0 = com.google.android.gms.internal.play_billing.AbstractC4839z.f54182a
            java.lang.Object[] r1 = r1.toArray(r0)
            com.google.android.gms.internal.play_billing.A r0 = com.google.android.gms.internal.play_billing.D.f53943b
            int r0 = r1.length
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.D.u(r0, r1)
            return r1
    }
}
