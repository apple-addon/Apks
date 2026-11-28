package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends com.google.android.gms.internal.play_billing.G {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.O f53986g = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.Object f53987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.lang.Object[] f53988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f53989f;

    static {
            com.google.android.gms.internal.play_billing.O r0 = new com.google.android.gms.internal.play_billing.O
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r0.<init>(r1, r3, r2)
            com.google.android.gms.internal.play_billing.O.f53986g = r0
            return
    }

    public O(int r1, java.lang.Object r2, java.lang.Object[] r3) {
            r0 = this;
            r0.<init>()
            r0.f53987d = r2
            r0.f53988e = r3
            r0.f53989f = r1
            return
    }

    public static com.google.android.gms.internal.play_billing.O a(int r19, java.lang.Object[] r20, com.google.android.gms.internal.play_billing.F r21) {
            r0 = r19
            r1 = r20
            r2 = r21
            if (r0 != 0) goto Lb
            com.google.android.gms.internal.play_billing.O r0 = com.google.android.gms.internal.play_billing.O.f53986g
            return r0
        Lb:
            r3 = 1
            r4 = 0
            r5 = 0
            if (r0 != r3) goto L20
            r0 = r1[r5]
            java.util.Objects.requireNonNull(r0)
            r0 = r1[r3]
            java.util.Objects.requireNonNull(r0)
            com.google.android.gms.internal.play_billing.O r0 = new com.google.android.gms.internal.play_billing.O
            r0.<init>(r3, r4, r1)
            return r0
        L20:
            int r6 = r1.length
            int r6 = r6 >> r3
            com.google.android.gms.internal.play_billing.r.b(r0, r6)
            int r6 = com.google.android.gms.internal.play_billing.H.s(r0)
            r7 = 2
            if (r0 != r3) goto L3f
            r0 = r1[r5]
            java.util.Objects.requireNonNull(r0)
            r0 = r1[r3]
            java.util.Objects.requireNonNull(r0)
            r0 = r3
            r16 = r0
            r17 = r5
        L3b:
            r18 = r7
            goto L198
        L3f:
            int r8 = r6 + (-1)
            r9 = -1
            r10 = 128(0x80, float:1.8E-43)
            r11 = 3
            if (r6 > r10) goto Lbb
            byte[] r6 = new byte[r6]
            java.util.Arrays.fill(r6, r9)
            r9 = r5
            r10 = r9
        L4e:
            if (r9 >= r0) goto La5
            int r12 = r10 + r10
            int r13 = r9 + r9
            r14 = r1[r13]
            java.util.Objects.requireNonNull(r14)
            r13 = r13 ^ r3
            r13 = r1[r13]
            java.util.Objects.requireNonNull(r13)
            int r15 = r14.hashCode()
            int r15 = D1.c.y(r15)
        L67:
            r15 = r15 & r8
            r16 = r3
            r3 = r6[r15]
            r17 = r5
            r5 = 255(0xff, float:3.57E-43)
            r3 = r3 & r5
            if (r3 != r5) goto L81
            byte r3 = (byte) r12
            r6[r15] = r3
            if (r10 >= r9) goto L7e
            r1[r12] = r14
            r3 = r12 ^ 1
            r1[r3] = r13
        L7e:
            int r10 = r10 + 1
            goto L97
        L81:
            r5 = r1[r3]
            boolean r5 = r14.equals(r5)
            if (r5 == 0) goto L9e
            r3 = r3 ^ 1
            com.google.android.gms.internal.play_billing.E r4 = new com.google.android.gms.internal.play_billing.E
            r5 = r1[r3]
            java.util.Objects.requireNonNull(r5)
            r4.<init>(r14, r13, r5)
            r1[r3] = r13
        L97:
            int r9 = r9 + 1
            r3 = r16
            r5 = r17
            goto L4e
        L9e:
            int r15 = r15 + 1
            r3 = r16
            r5 = r17
            goto L67
        La5:
            r16 = r3
            r17 = r5
            if (r10 != r0) goto Lad
            r4 = r6
            goto L3b
        Lad:
            java.lang.Object[] r3 = new java.lang.Object[r11]
            r3[r17] = r6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)
            r3[r16] = r5
            r3[r7] = r4
        Lb9:
            r4 = r3
            goto L3b
        Lbb:
            r16 = r3
            r17 = r5
            r3 = 32768(0x8000, float:4.5918E-41)
            if (r6 > r3) goto L12c
            short[] r3 = new short[r6]
            java.util.Arrays.fill(r3, r9)
            r5 = r17
            r6 = r5
        Lcc:
            if (r5 >= r0) goto L11a
            int r9 = r6 + r6
            int r10 = r5 + r5
            r12 = r1[r10]
            java.util.Objects.requireNonNull(r12)
            r10 = r10 ^ 1
            r10 = r1[r10]
            java.util.Objects.requireNonNull(r10)
            int r13 = r12.hashCode()
            int r13 = D1.c.y(r13)
        Le6:
            r13 = r13 & r8
            short r14 = r3[r13]
            char r14 = (char) r14
            r15 = 65535(0xffff, float:9.1834E-41)
            if (r14 != r15) goto Lfd
            short r14 = (short) r9
            r3[r13] = r14
            if (r6 >= r5) goto Lfa
            r1[r9] = r12
            r9 = r9 ^ 1
            r1[r9] = r10
        Lfa:
            int r6 = r6 + 1
            goto L114
        Lfd:
            r15 = r1[r14]
            boolean r15 = r12.equals(r15)
            if (r15 == 0) goto L117
            r4 = r14 ^ 1
            com.google.android.gms.internal.play_billing.E r9 = new com.google.android.gms.internal.play_billing.E
            r13 = r1[r4]
            java.util.Objects.requireNonNull(r13)
            r9.<init>(r12, r10, r13)
            r1[r4] = r10
            r4 = r9
        L114:
            int r5 = r5 + 1
            goto Lcc
        L117:
            int r13 = r13 + 1
            goto Le6
        L11a:
            if (r6 != r0) goto L11d
            goto Lb9
        L11d:
            java.lang.Object[] r5 = new java.lang.Object[r11]
            r5[r17] = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r5[r16] = r3
            r5[r7] = r4
            r4 = r5
            goto L3b
        L12c:
            int[] r3 = new int[r6]
            java.util.Arrays.fill(r3, r9)
            r5 = r17
            r6 = r5
        L134:
            if (r5 >= r0) goto L185
            int r10 = r6 + r6
            int r12 = r5 + r5
            r13 = r1[r12]
            java.util.Objects.requireNonNull(r13)
            r12 = r12 ^ 1
            r12 = r1[r12]
            java.util.Objects.requireNonNull(r12)
            int r14 = r13.hashCode()
            int r14 = D1.c.y(r14)
        L14e:
            r14 = r14 & r8
            r15 = r3[r14]
            if (r15 != r9) goto L162
            r3[r14] = r10
            if (r6 >= r5) goto L15d
            r1[r10] = r13
            r10 = r10 ^ 1
            r1[r10] = r12
        L15d:
            int r6 = r6 + 1
            r18 = r7
            goto L17b
        L162:
            r18 = r7
            r7 = r1[r15]
            boolean r7 = r13.equals(r7)
            if (r7 == 0) goto L180
            r4 = r15 ^ 1
            com.google.android.gms.internal.play_billing.E r7 = new com.google.android.gms.internal.play_billing.E
            r10 = r1[r4]
            java.util.Objects.requireNonNull(r10)
            r7.<init>(r13, r12, r10)
            r1[r4] = r12
            r4 = r7
        L17b:
            int r5 = r5 + 1
            r7 = r18
            goto L134
        L180:
            int r14 = r14 + 1
            r7 = r18
            goto L14e
        L185:
            r18 = r7
            if (r6 != r0) goto L18b
            r4 = r3
            goto L198
        L18b:
            java.lang.Object[] r5 = new java.lang.Object[r11]
            r5[r17] = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r5[r16] = r3
            r5[r18] = r4
            r4 = r5
        L198:
            boolean r3 = r4 instanceof java.lang.Object[]
            if (r3 == 0) goto L1be
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r0 = r4[r18]
            com.google.android.gms.internal.play_billing.E r0 = (com.google.android.gms.internal.play_billing.E) r0
            if (r2 == 0) goto L1b9
            r2.f53950c = r0
            r0 = r4[r17]
            r2 = r4[r16]
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r3 = r2 + r2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r3)
            r4 = r0
            r0 = r2
            goto L1be
        L1b9:
            java.lang.IllegalArgumentException r0 = r0.a()
            throw r0
        L1be:
            com.google.android.gms.internal.play_billing.O r2 = new com.google.android.gms.internal.play_billing.O
            r2.<init>(r0, r4, r1)
            return r2
    }

    @Override // com.google.android.gms.internal.play_billing.G, java.util.Map
    public final java.lang.Object get(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L6
        L3:
            r8 = r0
            goto L9c
        L6:
            r1 = 1
            int r2 = r8.f53989f
            java.lang.Object[] r3 = r8.f53988e
            if (r2 != r1) goto L20
            r8 = 0
            r8 = r3[r8]
            java.util.Objects.requireNonNull(r8)
            boolean r8 = r8.equals(r9)
            if (r8 == 0) goto L3
            r8 = r3[r1]
            java.util.Objects.requireNonNull(r8)
            goto L9c
        L20:
            java.lang.Object r8 = r8.f53987d
            if (r8 != 0) goto L25
            goto L3
        L25:
            boolean r2 = r8 instanceof byte[]
            r4 = -1
            if (r2 == 0) goto L51
            r2 = r8
            byte[] r2 = (byte[]) r2
            int r8 = r2.length
            int r5 = r8 + (-1)
            int r8 = r9.hashCode()
            int r8 = D1.c.y(r8)
        L38:
            r8 = r8 & r5
            r4 = r2[r8]
            r6 = 255(0xff, float:3.57E-43)
            r4 = r4 & r6
            if (r4 != r6) goto L41
            goto L3
        L41:
            r6 = r3[r4]
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L4e
            r8 = r4 ^ 1
            r8 = r3[r8]
            goto L9c
        L4e:
            int r8 = r8 + 1
            goto L38
        L51:
            boolean r2 = r8 instanceof short[]
            if (r2 == 0) goto L7d
            r2 = r8
            short[] r2 = (short[]) r2
            int r8 = r2.length
            int r5 = r8 + (-1)
            int r8 = r9.hashCode()
            int r8 = D1.c.y(r8)
        L63:
            r8 = r8 & r5
            short r4 = r2[r8]
            char r4 = (char) r4
            r6 = 65535(0xffff, float:9.1834E-41)
            if (r4 != r6) goto L6d
            goto L3
        L6d:
            r6 = r3[r4]
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L7a
            r8 = r4 ^ 1
            r8 = r3[r8]
            goto L9c
        L7a:
            int r8 = r8 + 1
            goto L63
        L7d:
            int[] r8 = (int[]) r8
            int r2 = r8.length
            int r2 = r2 + r4
            int r5 = r9.hashCode()
            int r5 = D1.c.y(r5)
        L89:
            r5 = r5 & r2
            r6 = r8[r5]
            if (r6 != r4) goto L90
            goto L3
        L90:
            r7 = r3[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto La0
            r8 = r6 ^ 1
            r8 = r3[r8]
        L9c:
            if (r8 != 0) goto L9f
            return r0
        L9f:
            return r8
        La0:
            int r5 = r5 + 1
            goto L89
    }

    @Override // java.util.Map
    public final int size() {
            r0 = this;
            int r0 = r0.f53989f
            return r0
    }
}
