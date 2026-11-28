package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4410h1 implements java.util.Map, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient com.google.android.gms.internal.cast.C4466o1 f53145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient com.google.android.gms.internal.cast.C4474p1 f53146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient com.google.android.gms.internal.cast.C4482q1 f53147c;

    public static void a(java.util.Set r18) {
            r0 = r18
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto Le
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            goto Lf
        Le:
            r2 = 4
        Lf:
            int r2 = r2 + r2
            java.lang.Object[] r3 = new java.lang.Object[r2]
            if (r1 == 0) goto L26
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            int r1 = r1 + r1
            if (r1 <= r2) goto L26
            int r1 = com.google.android.gms.internal.cast.E2.a(r2, r1)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r1)
        L26:
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L2c:
            boolean r4 = r0.hasNext()
            r5 = 1
            if (r4 == 0) goto L89
            java.lang.Object r4 = r0.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r6 = r4.getKey()
            java.lang.Object r4 = r4.getValue()
            int r7 = r2 + 1
            int r8 = r3.length
            int r9 = r7 + r7
            if (r9 <= r8) goto L50
            int r8 = com.google.android.gms.internal.cast.E2.a(r8, r9)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r8)
        L50:
            if (r6 == 0) goto L79
            if (r4 == 0) goto L5c
            int r2 = r2 + r2
            r3[r2] = r6
            int r2 = r2 + r5
            r3[r2] = r4
            r2 = r7
            goto L2c
        L5c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = r6.toString()
            int r2 = r1.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 26
            r3.<init>(r2)
            java.lang.String r2 = "null value in entry: "
            java.lang.String r4 = "=null"
            java.lang.String r1 = F9.k.c(r3, r2, r1, r4)
            r0.<init>(r1)
            throw r0
        L79:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r2 = "null key in entry: null="
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L89:
            if (r2 != 0) goto L90
        L8b:
            r17 = r5
        L8d:
            r0 = 0
            goto L220
        L90:
            if (r2 != r5) goto L9d
            r1 = r3[r1]
            java.util.Objects.requireNonNull(r1)
            r1 = r3[r5]
            java.util.Objects.requireNonNull(r1)
            goto L8b
        L9d:
            int r4 = r3.length
            int r4 = r4 >> r5
            com.google.android.gms.internal.cast.W0.c(r2, r4)
            int r4 = com.google.android.gms.internal.cast.AbstractC4418i1.q(r2)
            r6 = 2
            if (r2 != r5) goto Lba
            r2 = r3[r1]
            java.util.Objects.requireNonNull(r2)
            r2 = r3[r5]
            java.util.Objects.requireNonNull(r2)
            r16 = r1
            r17 = r5
            r4 = 0
            goto L208
        Lba:
            int r7 = r4 + (-1)
            r8 = -1
            r9 = 128(0x80, float:1.8E-43)
            r10 = 3
            if (r4 > r9) goto L131
            byte[] r4 = new byte[r4]
            java.util.Arrays.fill(r4, r8)
            r8 = r1
            r9 = r8
            r11 = 0
        Lca:
            if (r8 >= r2) goto L11b
            int r12 = r9 + r9
            int r13 = r8 + r8
            r14 = r3[r13]
            java.util.Objects.requireNonNull(r14)
            r13 = r13 ^ r5
            r13 = r3[r13]
            java.util.Objects.requireNonNull(r13)
            int r15 = r14.hashCode()
            int r15 = com.google.android.gms.internal.cast.D2.a(r15)
        Le3:
            r15 = r15 & r7
            r0 = r4[r15]
            r16 = r1
            r1 = 255(0xff, float:3.57E-43)
            r0 = r0 & r1
            if (r0 != r1) goto Lfb
            byte r0 = (byte) r12
            r4[r15] = r0
            if (r9 >= r8) goto Lf8
            r3[r12] = r14
            r0 = r12 ^ 1
            r3[r0] = r13
        Lf8:
            int r9 = r9 + 1
            goto L111
        Lfb:
            r1 = r3[r0]
            boolean r1 = r14.equals(r1)
            if (r1 == 0) goto L116
            r0 = r0 ^ 1
            com.google.android.gms.internal.cast.g1 r11 = new com.google.android.gms.internal.cast.g1
            r1 = r3[r0]
            java.util.Objects.requireNonNull(r1)
            r11.<init>(r14, r13, r1)
            r3[r0] = r13
        L111:
            int r8 = r8 + 1
            r1 = r16
            goto Lca
        L116:
            int r15 = r15 + 1
            r1 = r16
            goto Le3
        L11b:
            r16 = r1
            if (r9 != r2) goto L123
        L11f:
            r17 = r5
            goto L208
        L123:
            java.lang.Object[] r0 = new java.lang.Object[r10]
            r0[r16] = r4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r9)
            r0[r5] = r1
            r0[r6] = r11
        L12f:
            r4 = r0
            goto L11f
        L131:
            r16 = r1
            r0 = 32768(0x8000, float:4.5918E-41)
            if (r4 > r0) goto L19e
            short[] r4 = new short[r4]
            java.util.Arrays.fill(r4, r8)
            r0 = r16
            r1 = r0
            r8 = 0
        L141:
            if (r0 >= r2) goto L18e
            int r9 = r1 + r1
            int r11 = r0 + r0
            r12 = r3[r11]
            java.util.Objects.requireNonNull(r12)
            r11 = r11 ^ r5
            r11 = r3[r11]
            java.util.Objects.requireNonNull(r11)
            int r13 = r12.hashCode()
            int r13 = com.google.android.gms.internal.cast.D2.a(r13)
        L15a:
            r13 = r13 & r7
            short r14 = r4[r13]
            char r14 = (char) r14
            r15 = 65535(0xffff, float:9.1834E-41)
            if (r14 != r15) goto L171
            short r14 = (short) r9
            r4[r13] = r14
            if (r1 >= r0) goto L16e
            r3[r9] = r12
            r9 = r9 ^ 1
            r3[r9] = r11
        L16e:
            int r1 = r1 + 1
            goto L188
        L171:
            r15 = r3[r14]
            boolean r15 = r12.equals(r15)
            if (r15 == 0) goto L18b
            r8 = r14 ^ 1
            com.google.android.gms.internal.cast.g1 r9 = new com.google.android.gms.internal.cast.g1
            r13 = r3[r8]
            java.util.Objects.requireNonNull(r13)
            r9.<init>(r12, r11, r13)
            r3[r8] = r11
            r8 = r9
        L188:
            int r0 = r0 + 1
            goto L141
        L18b:
            int r13 = r13 + 1
            goto L15a
        L18e:
            if (r1 != r2) goto L191
            goto L11f
        L191:
            java.lang.Object[] r0 = new java.lang.Object[r10]
            r0[r16] = r4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r5] = r1
            r0[r6] = r8
            goto L12f
        L19e:
            int[] r4 = new int[r4]
            java.util.Arrays.fill(r4, r8)
            r0 = r16
            r1 = r0
            r9 = 0
        L1a7:
            if (r0 >= r2) goto L1f6
            int r11 = r1 + r1
            int r12 = r0 + r0
            r13 = r3[r12]
            java.util.Objects.requireNonNull(r13)
            r12 = r12 ^ r5
            r12 = r3[r12]
            java.util.Objects.requireNonNull(r12)
            int r14 = r13.hashCode()
            int r14 = com.google.android.gms.internal.cast.D2.a(r14)
        L1c0:
            r14 = r14 & r7
            r15 = r4[r14]
            if (r15 != r8) goto L1d4
            r4[r14] = r11
            if (r1 >= r0) goto L1cf
            r3[r11] = r13
            r11 = r11 ^ 1
            r3[r11] = r12
        L1cf:
            int r1 = r1 + 1
            r17 = r5
            goto L1ec
        L1d4:
            r17 = r5
            r5 = r3[r15]
            boolean r5 = r13.equals(r5)
            if (r5 == 0) goto L1f1
            r5 = r15 ^ 1
            com.google.android.gms.internal.cast.g1 r9 = new com.google.android.gms.internal.cast.g1
            r11 = r3[r5]
            java.util.Objects.requireNonNull(r11)
            r9.<init>(r13, r12, r11)
            r3[r5] = r12
        L1ec:
            int r0 = r0 + 1
            r5 = r17
            goto L1a7
        L1f1:
            int r14 = r14 + 1
            r5 = r17
            goto L1c0
        L1f6:
            r17 = r5
            if (r1 != r2) goto L1fb
            goto L208
        L1fb:
            java.lang.Object[] r0 = new java.lang.Object[r10]
            r0[r16] = r4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r17] = r1
            r0[r6] = r9
            r4 = r0
        L208:
            boolean r0 = r4 instanceof java.lang.Object[]
            if (r0 == 0) goto L8d
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            r0 = r4[r6]
            com.google.android.gms.internal.cast.g1 r0 = (com.google.android.gms.internal.cast.C4402g1) r0
            r1 = r4[r16]
            r1 = r4[r17]
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = r1 + r1
            java.util.Arrays.copyOf(r3, r1)
        L220:
            if (r0 != 0) goto L223
            return
        L223:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.Object r2 = r0.f53137a
            java.lang.String r3 = java.lang.String.valueOf(r2)
            java.lang.Object r4 = r0.f53138b
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.Object r0 = r0.f53139c
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r5 = r3.length()
            int r6 = r4.length()
            int r7 = r2.length()
            int r8 = r0.length()
            int r5 = r5 + 33
            int r5 = r5 + r6
            int r5 = r5 + 5
            int r5 = r5 + r7
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            int r5 = r5 + 1
            int r5 = r5 + r8
            r6.<init>(r5)
            java.lang.String r5 = "Multiple entries with same key: "
            java.lang.String r7 = "="
            G4.A.c(r6, r5, r3, r7, r4)
            java.lang.String r3 = " and "
            java.lang.String r0 = I3.C1283d.e(r6, r3, r2, r7, r0)
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void clear() {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    public final boolean containsKey(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final boolean containsValue(java.lang.Object r5) {
            r4 = this;
            com.google.android.gms.internal.cast.q1 r0 = r4.f53147c
            if (r0 != 0) goto L14
            r0 = r4
            com.google.android.gms.internal.cast.r1 r0 = (com.google.android.gms.internal.cast.C4489r1) r0
            com.google.android.gms.internal.cast.q1 r1 = new com.google.android.gms.internal.cast.q1
            java.lang.Object[] r2 = r0.f53271e
            r3 = 1
            int r0 = r0.f53272f
            r1.<init>(r2, r3, r0)
            r4.f53147c = r1
            r0 = r1
        L14:
            boolean r4 = r0.contains(r5)
            return r4
    }

    @Override // java.util.Map
    public final java.util.Set entrySet() {
            r4 = this;
            com.google.android.gms.internal.cast.o1 r0 = r4.f53145a
            if (r0 != 0) goto L13
            r0 = r4
            com.google.android.gms.internal.cast.r1 r0 = (com.google.android.gms.internal.cast.C4489r1) r0
            com.google.android.gms.internal.cast.o1 r1 = new com.google.android.gms.internal.cast.o1
            java.lang.Object[] r2 = r0.f53271e
            int r3 = r0.f53272f
            r1.<init>(r0, r2, r3)
            r4.f53145a = r1
            return r1
        L13:
            return r0
    }

    @Override // java.util.Map
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof java.util.Map
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            java.util.Map r2 = (java.util.Map) r2
            java.util.Set r1 = r1.entrySet()
            java.util.Set r2 = r2.entrySet()
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // java.util.Map
    public abstract java.lang.Object get(java.lang.Object r1);

    @Override // java.util.Map
    public final java.lang.Object getOrDefault(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L7
            return r0
        L7:
            return r2
    }

    @Override // java.util.Map
    public final int hashCode() {
            r4 = this;
            com.google.android.gms.internal.cast.o1 r0 = r4.f53145a
            if (r0 != 0) goto L13
            r0 = r4
            com.google.android.gms.internal.cast.r1 r0 = (com.google.android.gms.internal.cast.C4489r1) r0
            com.google.android.gms.internal.cast.o1 r1 = new com.google.android.gms.internal.cast.o1
            java.lang.Object[] r2 = r0.f53271e
            int r3 = r0.f53272f
            r1.<init>(r0, r2, r3)
            r4.f53145a = r1
            r0 = r1
        L13:
            java.util.Iterator r4 = r0.iterator()
            r0 = 0
            r1 = r0
        L19:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r4.next()
            if (r2 == 0) goto L2a
            int r2 = r2.hashCode()
            goto L2b
        L2a:
            r2 = r0
        L2b:
            int r1 = r1 + r2
            goto L19
        L2d:
            return r1
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
            r0 = this;
            com.google.android.gms.internal.cast.r1 r0 = (com.google.android.gms.internal.cast.C4489r1) r0
            int r0 = r0.size()
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // java.util.Map
    public final java.util.Set keySet() {
            r5 = this;
            com.google.android.gms.internal.cast.p1 r0 = r5.f53146b
            if (r0 != 0) goto L19
            r0 = r5
            com.google.android.gms.internal.cast.r1 r0 = (com.google.android.gms.internal.cast.C4489r1) r0
            com.google.android.gms.internal.cast.q1 r1 = new com.google.android.gms.internal.cast.q1
            int r2 = r0.f53272f
            java.lang.Object[] r3 = r0.f53271e
            r4 = 0
            r1.<init>(r3, r4, r2)
            com.google.android.gms.internal.cast.p1 r2 = new com.google.android.gms.internal.cast.p1
            r2.<init>(r0, r1)
            r5.f53146b = r2
            return r2
        L19:
            return r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final java.lang.Object put(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final void putAll(java.util.Map r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map
    @java.lang.Deprecated
    public final java.lang.Object remove(java.lang.Object r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            r0.<init>()
            throw r0
    }

    public final java.lang.String toString() {
            r5 = this;
            r0 = r5
            com.google.android.gms.internal.cast.r1 r0 = (com.google.android.gms.internal.cast.C4489r1) r0
            int r0 = r0.f53272f
            if (r0 < 0) goto L5a
            long r0 = (long) r0
            r2 = 8
            long r0 = r0 * r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r3 = 1073741824(0x40000000, double:5.304989477E-315)
            long r0 = java.lang.Math.min(r0, r3)
            int r0 = (int) r0
            r2.<init>(r0)
            r0 = 123(0x7b, float:1.72E-43)
            r2.append(r0)
            java.util.Set r5 = r5.entrySet()
            com.google.android.gms.internal.cast.o1 r5 = (com.google.android.gms.internal.cast.C4466o1) r5
            java.util.Iterator r5 = r5.iterator()
            r0 = 1
        L28:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L50
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            if (r0 != 0) goto L3b
            java.lang.String r0 = ", "
            r2.append(r0)
        L3b:
            java.lang.Object r0 = r1.getKey()
            r2.append(r0)
            r0 = 61
            r2.append(r0)
            java.lang.Object r0 = r1.getValue()
            r2.append(r0)
            r0 = 0
            goto L28
        L50:
            r5 = 125(0x7d, float:1.75E-43)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            return r5
        L5a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r0)
            int r1 = r1.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 33
            r2.<init>(r1)
            java.lang.String r1 = "size cannot be negative but was: "
            java.lang.String r0 = C3.c0.a(r0, r1, r2)
            r5.<init>(r0)
            throw r5
    }

    @Override // java.util.Map
    public final java.util.Collection values() {
            r4 = this;
            com.google.android.gms.internal.cast.q1 r0 = r4.f53147c
            if (r0 != 0) goto L14
            r0 = r4
            com.google.android.gms.internal.cast.r1 r0 = (com.google.android.gms.internal.cast.C4489r1) r0
            com.google.android.gms.internal.cast.q1 r1 = new com.google.android.gms.internal.cast.q1
            java.lang.Object[] r2 = r0.f53271e
            r3 = 1
            int r0 = r0.f53272f
            r1.<init>(r2, r3, r0)
            r4.f53147c = r1
            return r1
        L14:
            return r0
    }
}
