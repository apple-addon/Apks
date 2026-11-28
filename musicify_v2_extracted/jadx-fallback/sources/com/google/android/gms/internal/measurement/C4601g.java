package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4601g implements com.google.android.gms.internal.measurement.InterfaceC4636l, com.google.android.gms.internal.measurement.InterfaceC4671q, java.lang.Iterable<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.TreeMap f53747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.TreeMap f53748b;

    public C4601g() {
            r1 = this;
            r1.<init>()
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f53747a = r0
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r1.f53748b = r0
            return
    }

    public C4601g(java.util.List<com.google.android.gms.internal.measurement.InterfaceC4671q> r3) {
            r2 = this;
            r2.<init>()
            if (r3 == 0) goto L18
            r0 = 0
        L6:
            int r1 = r3.size()
            if (r0 >= r1) goto L18
            java.lang.Object r1 = r3.get(r0)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            r2.E(r0, r1)
            int r0 = r0 + 1
            goto L6
        L18:
            return
    }

    public C4601g(com.google.android.gms.internal.measurement.InterfaceC4671q... r1) {
            r0 = this;
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            return
    }

    public final int A() {
            r1 = this;
            java.util.TreeMap r1 = r1.f53747a
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto La
            r1 = 0
            return r1
        La:
            java.lang.Object r1 = r1.lastKey()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            int r1 = r1 + 1
            return r1
    }

    public final java.lang.String B(java.lang.String r6) {
            r5 = this;
            if (r6 != 0) goto L4
            java.lang.String r6 = ""
        L4:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.TreeMap r1 = r5.f53747a
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L39
            r1 = 0
            r2 = r1
        L13:
            int r3 = r5.A()
            if (r2 >= r3) goto L32
            com.google.android.gms.internal.measurement.q r3 = r5.u(r2)
            r0.append(r6)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r4 != 0) goto L2f
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C4657o
            if (r4 != 0) goto L2f
            java.lang.String r3 = r3.e()
            r0.append(r3)
        L2f:
            int r2 = r2 + 1
            goto L13
        L32:
            int r5 = r6.length()
            r0.delete(r1, r5)
        L39:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public final void D(int r3) {
            r2 = this;
            java.util.TreeMap r2 = r2.f53747a
            java.lang.Object r0 = r2.lastKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r3 > r0) goto L5d
            if (r3 >= 0) goto L11
            goto L5d
        L11:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r2.remove(r1)
            if (r3 != r0) goto L32
            int r3 = r3 + (-1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = r2.containsKey(r0)
            if (r0 != 0) goto L5d
            if (r3 < 0) goto L5d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            r2.put(r3, r0)
            return
        L32:
            int r3 = r3 + 1
            java.lang.Object r0 = r2.lastKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r3 > r0) goto L5d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r2.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            if (r0 == 0) goto L5c
            int r1 = r3 + (-1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.put(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.remove(r0)
        L5c:
            goto L32
        L5d:
            return
    }

    public final void E(int r2, com.google.android.gms.internal.measurement.InterfaceC4671q r3) {
            r1 = this;
            r0 = 32468(0x7ed4, float:4.5497E-41)
            if (r2 > r0) goto L26
            if (r2 < 0) goto L1a
            java.util.TreeMap r1 = r1.f53747a
            if (r3 != 0) goto L12
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.remove(r2)
            return
        L12:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.put(r2, r3)
            return
        L1a:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r3 = "Out of bounds index: "
            java.lang.String r2 = F9.c.a(r2, r3)
            r1.<init>(r2)
            throw r1
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Array too large"
            r1.<init>(r2)
            throw r1
    }

    public final boolean F(int r2) {
            r1 = this;
            if (r2 < 0) goto L19
            java.util.TreeMap r1 = r1.f53747a
            java.lang.Object r0 = r1.lastKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r2 > r0) goto L19
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r1 = r1.containsKey(r2)
            return r1
        L19:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r0 = "Out of bounds index: "
            java.lang.String r2 = F9.c.a(r2, r0)
            r1.<init>(r2)
            throw r1
    }

    public final java.util.Iterator<java.lang.Integer> H() {
            r0 = this;
            java.util.TreeMap r0 = r0.f53747a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public final java.util.ArrayList I() {
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r3.A()
            r0.<init>(r1)
            r1 = 0
        La:
            int r2 = r3.A()
            if (r1 >= r2) goto L1a
            com.google.android.gms.internal.measurement.q r2 = r3.u(r1)
            r0.add(r2)
            int r1 = r1 + 1
            goto La
        L1a:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r4 = this;
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            java.util.TreeMap r4 = r4.f53747a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L49
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            boolean r2 = r2 instanceof com.google.android.gms.internal.measurement.InterfaceC4636l
            java.util.TreeMap r3 = r0.f53747a
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r1 = r1.getValue()
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            r3.put(r2, r1)
            goto Lf
        L35:
            java.lang.Object r2 = r1.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r1 = r1.getValue()
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.q r1 = r1.c()
            r3.put(r2, r1)
            goto Lf
        L49:
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r3 = this;
            java.util.TreeMap r0 = r3.f53747a
            int r1 = r0.size()
            r2 = 1
            if (r1 != r2) goto L13
            r0 = 0
            com.google.android.gms.internal.measurement.q r3 = r3.u(r0)
            java.lang.Double r3 = r3.d()
            return r3
        L13:
            int r3 = r0.size()
            if (r3 > 0) goto L20
            r0 = 0
            java.lang.Double r3 = java.lang.Double.valueOf(r0)
            return r3
        L20:
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.lang.Double r3 = java.lang.Double.valueOf(r0)
            return r3
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r1 = this;
            java.lang.String r0 = ","
            java.lang.String r1 = r1.B(r0)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L4d
        L3:
            boolean r0 = r5 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r0 != 0) goto L8
            goto L48
        L8:
            com.google.android.gms.internal.measurement.g r5 = (com.google.android.gms.internal.measurement.C4601g) r5
            int r0 = r4.A()
            int r1 = r5.A()
            if (r0 == r1) goto L15
            goto L48
        L15:
            java.util.TreeMap r0 = r4.f53747a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L24
            java.util.TreeMap r4 = r5.f53747a
            boolean r4 = r4.isEmpty()
            return r4
        L24:
            java.lang.Object r1 = r0.firstKey()
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
        L2e:
            java.lang.Object r2 = r0.lastKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            if (r1 > r2) goto L4d
            com.google.android.gms.internal.measurement.q r2 = r4.u(r1)
            com.google.android.gms.internal.measurement.q r3 = r5.u(r1)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L4a
        L48:
            r4 = 0
            return r4
        L4a:
            int r1 = r1 + 1
            goto L2e
        L4d:
            r4 = 1
            return r4
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r2 = this;
            java.util.TreeMap r0 = r2.f53747a
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
            java.util.TreeMap r2 = r2.f53748b
            java.util.Set r2 = r2.keySet()
            java.util.Iterator r2 = r2.iterator()
            com.google.android.gms.internal.measurement.f r1 = new com.google.android.gms.internal.measurement.f
            r1.<init>(r0, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.util.TreeMap r0 = r0.f53747a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> iterator() {
            r1 = this;
            com.google.android.gms.internal.measurement.i r0 = new com.google.android.gms.internal.measurement.i
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final com.google.android.gms.internal.measurement.InterfaceC4671q n(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "length"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L17
            com.google.android.gms.internal.measurement.j r3 = new com.google.android.gms.internal.measurement.j
            int r2 = r2.A()
            double r0 = (double) r2
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            r3.<init>(r2)
            return r3
        L17:
            boolean r0 = r2.q(r3)
            if (r0 == 0) goto L28
            java.util.TreeMap r2 = r2.f53748b
            java.lang.Object r2 = r2.get(r3)
            com.google.android.gms.internal.measurement.q r2 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r2
            if (r2 == 0) goto L28
            return r2
        L28:
            com.google.android.gms.internal.measurement.x r2 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final boolean q(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "length"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L13
            java.util.TreeMap r1 = r1.f53748b
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r34, com.google.android.gms.internal.measurement.C4646m2 r35, java.util.ArrayList r36) {
            r33 = this;
            r1 = r34
            java.lang.String r4 = "reduceRight"
            java.lang.String r5 = "reduce"
            java.lang.String r6 = "push"
            java.lang.String r11 = "concat"
            boolean r12 = r11.equals(r1)
            java.lang.String r13 = "toString"
            java.lang.String r14 = "sort"
            java.lang.String r15 = "some"
            r16 = -1
            java.lang.String r7 = "slice"
            java.lang.String r10 = "shift"
            java.lang.String r8 = "reverse"
            java.lang.String r9 = "pop"
            r20 = r12
            java.lang.String r12 = "map"
            r21 = r11
            java.lang.String r11 = "lastIndexOf"
            java.lang.String r0 = "join"
            java.lang.String r2 = "indexOf"
            java.lang.String r3 = "forEach"
            r22 = r13
            java.lang.String r13 = "filter"
            r23 = r14
            java.lang.String r14 = "every"
            if (r20 != 0) goto Lcf
            boolean r20 = r14.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r13.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r3.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r2.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r0.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r11.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r12.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r9.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r6.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r5.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r4.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r8.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r10.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r7.equals(r1)
            if (r20 != 0) goto Lcf
            boolean r20 = r15.equals(r1)
            if (r20 != 0) goto Lcf
            r20 = r13
            r13 = r23
            boolean r23 = r13.equals(r1)
            if (r23 != 0) goto Lcc
            r23 = r5
            java.lang.String r5 = "splice"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto Lb6
            r5 = r22
            boolean r22 = r5.equals(r1)
            if (r22 != 0) goto Lc9
            r22 = r5
            java.lang.String r5 = "unshift"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto Lb9
        Lb6:
            r5 = r33
            goto Ld4
        Lb9:
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            r0.<init>(r1)
            r5 = r33
            r1 = r35
            r2 = r36
            com.google.android.gms.internal.measurement.q r0 = B3.h.r(r5, r0, r1, r2)
            return r0
        Lc9:
            r22 = r5
            goto Lb6
        Lcc:
            r23 = r5
            goto Lb6
        Lcf:
            r20 = r13
            r13 = r23
            goto Lcc
        Ld4:
            r24 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r26 = r3
            java.lang.Double r3 = java.lang.Double.valueOf(r24)
            com.google.android.gms.internal.measurement.x r24 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            r25 = r3
            java.util.TreeMap r3 = r5.f53747a
            r27 = r3
            java.lang.String r3 = ","
            r28 = r3
            java.lang.String r3 = "Callback should be a method"
            r29 = r3
            r30 = r4
            int r31 = r1.hashCode()
            switch(r31) {
                case -1776922004: goto L1f1;
                case -1354795244: goto L1da;
                case -1274492040: goto L1c9;
                case -934873754: goto L1b6;
                case -895859076: goto L1a7;
                case -678635926: goto L195;
                case -467511597: goto L18a;
                case -277637751: goto L17d;
                case 107868: goto L171;
                case 111185: goto L167;
                case 3267882: goto L15d;
                case 3452698: goto L153;
                case 3536116: goto L149;
                case 3536286: goto L13f;
                case 96891675: goto L135;
                case 109407362: goto L12b;
                case 109526418: goto L121;
                case 965561430: goto L115;
                case 1099846370: goto L10b;
                case 1943291465: goto L101;
                default: goto Lf5;
            }
        Lf5:
            r1 = r16
        Lf7:
            r3 = r20
            r4 = r22
            r6 = r26
        Lfd:
            r31 = 0
            goto L203
        L101:
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L108
            goto Lf5
        L108:
            r1 = 19
            goto Lf7
        L10b:
            boolean r1 = r1.equals(r8)
            if (r1 != 0) goto L112
            goto Lf5
        L112:
            r1 = 18
            goto Lf7
        L115:
            r6 = r30
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L11e
            goto Lf5
        L11e:
            r1 = 17
            goto Lf7
        L121:
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L128
            goto Lf5
        L128:
            r1 = 16
            goto Lf7
        L12b:
            boolean r1 = r1.equals(r10)
            if (r1 != 0) goto L132
            goto Lf5
        L132:
            r1 = 15
            goto Lf7
        L135:
            boolean r1 = r1.equals(r14)
            if (r1 != 0) goto L13c
            goto Lf5
        L13c:
            r1 = 14
            goto Lf7
        L13f:
            boolean r1 = r1.equals(r13)
            if (r1 != 0) goto L146
            goto Lf5
        L146:
            r1 = 13
            goto Lf7
        L149:
            boolean r1 = r1.equals(r15)
            if (r1 != 0) goto L150
            goto Lf5
        L150:
            r1 = 12
            goto Lf7
        L153:
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L15a
            goto Lf5
        L15a:
            r1 = 11
            goto Lf7
        L15d:
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L164
            goto Lf5
        L164:
            r1 = 10
            goto Lf7
        L167:
            boolean r1 = r1.equals(r9)
            if (r1 != 0) goto L16e
            goto Lf5
        L16e:
            r1 = 9
            goto Lf7
        L171:
            boolean r1 = r1.equals(r12)
            if (r1 != 0) goto L179
            goto Lf5
        L179:
            r1 = 8
            goto Lf7
        L17d:
            java.lang.String r6 = "unshift"
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L187
            goto Lf5
        L187:
            r1 = 7
            goto Lf7
        L18a:
            boolean r1 = r1.equals(r11)
            if (r1 != 0) goto L192
            goto Lf5
        L192:
            r1 = 6
            goto Lf7
        L195:
            r6 = r26
            boolean r1 = r1.equals(r6)
            if (r1 != 0) goto L1a0
            r1 = r16
            goto L1a1
        L1a0:
            r1 = 5
        L1a1:
            r3 = r20
            r4 = r22
            goto Lfd
        L1a7:
            r6 = r26
            r31 = 0
            java.lang.String r3 = "splice"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b4
            goto L1c2
        L1b4:
            r1 = 4
            goto L1c6
        L1b6:
            r3 = r23
            r6 = r26
            r31 = 0
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1c5
        L1c2:
            r1 = r16
            goto L1c6
        L1c5:
            r1 = 3
        L1c6:
            r3 = r20
            goto L1ea
        L1c9:
            r3 = r20
            r6 = r26
            r31 = 0
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1d6
            goto L1e8
        L1d6:
            r4 = r22
            r1 = 2
            goto L203
        L1da:
            r3 = r20
            r4 = r21
            r6 = r26
            r31 = 0
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L1ed
        L1e8:
            r1 = r16
        L1ea:
            r4 = r22
            goto L203
        L1ed:
            r4 = r22
            r1 = 1
            goto L203
        L1f1:
            r3 = r20
            r4 = r22
            r6 = r26
            r31 = 0
            boolean r1 = r1.equals(r4)
            if (r1 != 0) goto L202
            r1 = r16
            goto L203
        L202:
            r1 = 0
        L203:
            switch(r1) {
                case 0: goto L89f;
                case 1: goto L83d;
                case 2: goto L7dd;
                case 3: goto L7d3;
                case 4: goto L6b7;
                case 5: goto L688;
                case 6: goto L5e4;
                case 7: goto L558;
                case 8: goto L523;
                case 9: goto L50b;
                case 10: goto L4ca;
                case 11: goto L497;
                case 12: goto L41f;
                case 13: goto L3c3;
                case 14: goto L386;
                case 15: goto L370;
                case 16: goto L2e9;
                case 17: goto L2df;
                case 18: goto L2a3;
                case 19: goto L20e;
                default: goto L206;
            }
        L206:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Command not supported"
            r0.<init>(r1)
            throw r0
        L20e:
            r1 = r36
            r0 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r2, r1)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L22c
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            r2 = r35
            com.google.android.gms.internal.measurement.C r3 = r2.f53817b
            com.google.android.gms.internal.measurement.q r24 = r3.a(r2, r0)
        L229:
            r0 = r24
            goto L22f
        L22c:
            r2 = r35
            goto L229
        L22f:
            int r3 = r1.size()
            r4 = 1
            if (r3 <= r4) goto L26c
            java.lang.Object r1 = r1.get(r4)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r3 = r2.f53817b
            com.google.android.gms.internal.measurement.q r1 = r3.a(r2, r1)
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
            double r1 = com.google.android.gms.internal.measurement.C4735z1.a(r1)
            int r3 = r5.A()
            double r3 = (double) r3
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L25f
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            r3 = r25
            r0.<init>(r3)
            return r0
        L25f:
            r3 = r25
            int r4 = (r1 > r31 ? 1 : (r1 == r31 ? 0 : -1))
            if (r4 >= 0) goto L270
            int r4 = r5.A()
            double r6 = (double) r4
            double r1 = r1 + r6
            goto L270
        L26c:
            r3 = r25
            r1 = r31
        L270:
            java.util.Iterator r4 = r5.H()
        L274:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L29d
            java.lang.Object r6 = r4.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            double r7 = (double) r6
            int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r9 < 0) goto L274
            com.google.android.gms.internal.measurement.q r6 = r5.u(r6)
            boolean r6 = com.google.android.gms.internal.measurement.C4735z1.h(r6, r0)
            if (r6 == 0) goto L274
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            java.lang.Double r1 = java.lang.Double.valueOf(r7)
            r0.<init>(r1)
            return r0
        L29d:
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            r0.<init>(r3)
            return r0
        L2a3:
            r1 = r36
            r0 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r0, r8, r1)
            int r0 = r5.A()
            if (r0 == 0) goto L41e
            r8 = 0
        L2b0:
            r19 = 2
            int r1 = r0 / 2
            if (r8 >= r1) goto L41e
            boolean r1 = r5.F(r8)
            if (r1 == 0) goto L2da
            com.google.android.gms.internal.measurement.q r1 = r5.u(r8)
            r2 = 0
            r5.E(r8, r2)
            r17 = 1
            int r2 = r0 + (-1)
            int r2 = r2 - r8
            boolean r3 = r5.F(r2)
            if (r3 == 0) goto L2d6
            com.google.android.gms.internal.measurement.q r3 = r5.u(r2)
            r5.E(r8, r3)
        L2d6:
            r5.E(r2, r1)
            goto L2dc
        L2da:
            r17 = 1
        L2dc:
            int r8 = r8 + 1
            goto L2b0
        L2df:
            r2 = r35
            r1 = r36
            r0 = 0
            com.google.android.gms.internal.measurement.q r0 = p423ue.a.n(r5, r2, r1, r0)
            return r0
        L2e9:
            r2 = r35
            r1 = r36
            r0 = 0
            r3 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r3, r7, r1)
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L2fd
            com.google.android.gms.internal.measurement.q r0 = r5.c()
            return r0
        L2fd:
            int r3 = r5.A()
            double r3 = (double) r3
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r6 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r6.a(r2, r0)
            java.lang.Double r0 = r0.d()
            double r6 = r0.doubleValue()
            double r6 = com.google.android.gms.internal.measurement.C4735z1.a(r6)
            int r0 = (r6 > r31 ? 1 : (r6 == r31 ? 0 : -1))
            if (r0 >= 0) goto L326
            double r6 = r6 + r3
            r8 = r31
            double r6 = java.lang.Math.max(r6, r8)
            goto L32a
        L326:
            double r6 = java.lang.Math.min(r6, r3)
        L32a:
            int r0 = r1.size()
            r8 = 2
            if (r0 != r8) goto L35a
            r0 = 1
            java.lang.Object r1 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r0 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r0.a(r2, r1)
            java.lang.Double r0 = r0.d()
            double r0 = r0.doubleValue()
            double r0 = com.google.android.gms.internal.measurement.C4735z1.a(r0)
            r8 = 0
            int r2 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r2 >= 0) goto L356
            double r3 = r3 + r0
            double r3 = java.lang.Math.max(r3, r8)
            goto L35a
        L356:
            double r3 = java.lang.Math.min(r3, r0)
        L35a:
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            int r1 = (int) r6
        L360:
            double r6 = (double) r1
            int r2 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r2 >= 0) goto L36f
            com.google.android.gms.internal.measurement.q r2 = r5.u(r1)
            r0.y(r2)
            r6 = 1
            int r1 = r1 + r6
            goto L360
        L36f:
            return r0
        L370:
            r1 = r36
            r0 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r0, r10, r1)
            int r1 = r5.A()
            if (r1 != 0) goto L37e
            goto L6a9
        L37e:
            com.google.android.gms.internal.measurement.q r1 = r5.u(r0)
            r5.D(r0)
            return r1
        L386:
            r2 = r35
            r1 = r36
            r0 = 0
            r6 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r6, r14, r1)
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r2, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.r
            if (r1 == 0) goto L3bb
            int r1 = r5.A()
            if (r1 == 0) goto L48b
            com.google.android.gms.internal.measurement.r r0 = (com.google.android.gms.internal.measurement.r) r0
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            com.google.android.gms.internal.measurement.g r0 = p423ue.a.m(r5, r2, r0, r1, r3)
            int r0 = r0.A()
            int r1 = r5.A()
            if (r0 == r1) goto L48b
            goto L48e
        L3bb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r4 = r29
            r0.<init>(r4)
            throw r0
        L3c3:
            r2 = r35
            r1 = r36
            r0 = 1
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r13, r1)
            int r0 = r5.A()
            r3 = 2
            if (r0 < r3) goto L41e
            java.util.ArrayList r0 = r5.I()
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L3f9
            r3 = 0
            java.lang.Object r1 = r1.get(r3)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r3 = r2.f53817b
            com.google.android.gms.internal.measurement.q r1 = r3.a(r2, r1)
            boolean r3 = r1 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            if (r3 == 0) goto L3f1
            r3 = r1
            com.google.android.gms.internal.measurement.m r3 = (com.google.android.gms.internal.measurement.AbstractC4643m) r3
            goto L3fa
        L3f1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Comparator should be a method"
            r0.<init>(r1)
            throw r0
        L3f9:
            r3 = 0
        L3fa:
            com.google.android.gms.internal.measurement.H r1 = new com.google.android.gms.internal.measurement.H
            r1.<init>(r3, r2)
            java.util.Collections.sort(r0, r1)
            r27.clear()
            java.util.Iterator r0 = r0.iterator()
            r8 = 0
        L40a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L41e
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            r6 = 1
            int r2 = r8 + 1
            r5.E(r8, r1)
            r8 = r2
            goto L40a
        L41e:
            return r5
        L41f:
            r2 = r35
            r1 = r36
            r4 = r29
            r6 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r6, r15, r1)
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r0 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r0.a(r2, r1)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            if (r1 == 0) goto L491
            int r1 = r5.A()
            if (r1 == 0) goto L48e
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.AbstractC4643m) r0
            java.util.Iterator r1 = r5.H()
        L446:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L48e
            java.lang.Object r3 = r1.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            boolean r4 = r5.F(r3)
            if (r4 == 0) goto L446
            com.google.android.gms.internal.measurement.q r4 = r5.u(r3)
            com.google.android.gms.internal.measurement.j r6 = new com.google.android.gms.internal.measurement.j
            double r7 = (double) r3
            java.lang.Double r3 = java.lang.Double.valueOf(r7)
            r6.<init>(r3)
            r3 = 3
            com.google.android.gms.internal.measurement.q[] r3 = new com.google.android.gms.internal.measurement.InterfaceC4671q[r3]
            r18 = 0
            r3[r18] = r4
            r17 = 1
            r3[r17] = r6
            r19 = 2
            r3[r19] = r5
            java.util.List r3 = java.util.Arrays.asList(r3)
            com.google.android.gms.internal.measurement.q r3 = r0.a(r2, r3)
            java.lang.Boolean r3 = r3.f()
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L446
        L48b:
            com.google.android.gms.internal.measurement.h r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53845C
            return r0
        L48e:
            com.google.android.gms.internal.measurement.h r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53846D
            return r0
        L491:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        L497:
            r2 = r35
            r1 = r36
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L4bb
            java.util.Iterator r0 = r1.iterator()
        L4a5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4bb
            java.lang.Object r1 = r0.next()
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r3 = r2.f53817b
            com.google.android.gms.internal.measurement.q r1 = r3.a(r2, r1)
            r5.y(r1)
            goto L4a5
        L4bb:
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            int r1 = r5.A()
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.<init>(r1)
            return r0
        L4ca:
            r2 = r35
            r1 = r36
            r6 = 1
            com.google.android.gms.internal.measurement.C4735z1.m(r6, r0, r1)
            int r0 = r5.A()
            if (r0 != 0) goto L4db
            com.google.android.gms.internal.measurement.s r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53847E
            return r0
        L4db:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L4ff
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r2, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4657o
            if (r1 != 0) goto L4fc
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4719x
            if (r1 == 0) goto L4f7
            goto L4fc
        L4f7:
            java.lang.String r3 = r0.e()
            goto L501
        L4fc:
            java.lang.String r3 = ""
            goto L501
        L4ff:
            r3 = r28
        L501:
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r5.B(r3)
            r0.<init>(r1)
            return r0
        L50b:
            r1 = r36
            r0 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r0, r9, r1)
            int r0 = r5.A()
            if (r0 != 0) goto L519
            goto L6a9
        L519:
            r6 = 1
            int r0 = r0 - r6
            com.google.android.gms.internal.measurement.q r1 = r5.u(r0)
            r5.D(r0)
            return r1
        L523:
            r2 = r35
            r1 = r36
            r4 = r29
            r0 = 0
            r6 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r6, r12, r1)
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r2, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.r
            if (r1 == 0) goto L552
            int r1 = r5.A()
            if (r1 != 0) goto L54a
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            return r0
        L54a:
            com.google.android.gms.internal.measurement.r r0 = (com.google.android.gms.internal.measurement.r) r0
            r1 = 0
            com.google.android.gms.internal.measurement.g r0 = p423ue.a.m(r5, r2, r0, r1, r1)
            return r0
        L552:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        L558:
            r2 = r35
            r1 = r36
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L5d5
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L56b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L58d
            java.lang.Object r3 = r1.next()
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r4 = r2.f53817b
            com.google.android.gms.internal.measurement.q r3 = r4.a(r2, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r4 != 0) goto L585
            r0.y(r3)
            goto L56b
        L585:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Argument evaluation failed"
            r0.<init>(r1)
            throw r0
        L58d:
            int r1 = r0.A()
            java.util.Iterator r2 = r5.H()
        L595:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L5b2
            java.lang.Object r3 = r2.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r4 = r3.intValue()
            int r4 = r4 + r1
            int r3 = r3.intValue()
            com.google.android.gms.internal.measurement.q r3 = r5.u(r3)
            r0.E(r4, r3)
            goto L595
        L5b2:
            r27.clear()
            java.util.Iterator r1 = r0.H()
        L5b9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L5d5
            java.lang.Object r2 = r1.next()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r3 = r2.intValue()
            int r2 = r2.intValue()
            com.google.android.gms.internal.measurement.q r2 = r0.u(r2)
            r5.E(r3, r2)
            goto L5b9
        L5d5:
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            int r1 = r5.A()
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.<init>(r1)
            return r0
        L5e4:
            r2 = r35
            r1 = r36
            r3 = r25
            r0 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r11, r1)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L601
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r4 = r2.f53817b
            com.google.android.gms.internal.measurement.q r24 = r4.a(r2, r0)
        L601:
            r0 = r24
            int r4 = r5.A()
            r6 = 1
            int r4 = r4 - r6
            double r7 = (double) r4
            int r4 = r1.size()
            if (r4 <= r6) goto L64c
            java.lang.Object r1 = r1.get(r6)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r4 = r2.f53817b
            com.google.android.gms.internal.measurement.q r1 = r4.a(r2, r1)
            java.lang.Double r2 = r1.d()
            double r7 = r2.doubleValue()
            boolean r2 = java.lang.Double.isNaN(r7)
            if (r2 == 0) goto L634
            int r1 = r5.A()
            int r1 = r1 - r6
            double r1 = (double) r1
        L630:
            r7 = r1
            r31 = 0
            goto L641
        L634:
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
            double r1 = com.google.android.gms.internal.measurement.C4735z1.a(r1)
            goto L630
        L641:
            int r1 = (r7 > r31 ? 1 : (r7 == r31 ? 0 : -1))
            if (r1 >= 0) goto L64e
            int r1 = r5.A()
            double r1 = (double) r1
            double r7 = r7 + r1
            goto L64e
        L64c:
            r31 = 0
        L64e:
            int r1 = (r7 > r31 ? 1 : (r7 == r31 ? 0 : -1))
            if (r1 >= 0) goto L658
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            r0.<init>(r3)
            return r0
        L658:
            int r1 = r5.A()
            double r1 = (double) r1
            double r1 = java.lang.Math.min(r1, r7)
            int r1 = (int) r1
        L662:
            if (r1 < 0) goto L682
            boolean r2 = r5.F(r1)
            if (r2 == 0) goto L67f
            com.google.android.gms.internal.measurement.q r2 = r5.u(r1)
            boolean r2 = com.google.android.gms.internal.measurement.C4735z1.h(r2, r0)
            if (r2 == 0) goto L67f
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            double r1 = (double) r1
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.<init>(r1)
            return r0
        L67f:
            int r1 = r1 + (-1)
            goto L662
        L682:
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            r0.<init>(r3)
            return r0
        L688:
            r2 = r35
            r1 = r36
            r4 = r29
            r0 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r0, r6, r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r2, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.r
            if (r1 == 0) goto L6b1
            int r1 = r27.size()
            if (r1 != 0) goto L6aa
        L6a9:
            return r24
        L6aa:
            com.google.android.gms.internal.measurement.r r0 = (com.google.android.gms.internal.measurement.r) r0
            r1 = 0
            p423ue.a.m(r5, r2, r0, r1, r1)
            return r24
        L6b1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        L6b7:
            r2 = r35
            r1 = r36
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L6c7
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            return r0
        L6c7:
            r0 = 0
            java.lang.Object r3 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r0 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r0.a(r2, r3)
            java.lang.Double r0 = r0.d()
            double r3 = r0.doubleValue()
            double r3 = com.google.android.gms.internal.measurement.C4735z1.a(r3)
            int r0 = (int) r3
            if (r0 >= 0) goto L6ef
            int r3 = r5.A()
            int r3 = r3 + r0
            r0 = 0
            int r3 = java.lang.Math.max(r0, r3)
            r0 = r3
            goto L6f9
        L6ef:
            int r3 = r5.A()
            if (r0 <= r3) goto L6f9
            int r0 = r5.A()
        L6f9:
            int r3 = r5.A()
            com.google.android.gms.internal.measurement.g r4 = new com.google.android.gms.internal.measurement.g
            r4.<init>()
            int r6 = r1.size()
            r7 = 1
            if (r6 <= r7) goto L7c2
            java.lang.Object r6 = r1.get(r7)
            com.google.android.gms.internal.measurement.q r6 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r6
            com.google.android.gms.internal.measurement.C r7 = r2.f53817b
            com.google.android.gms.internal.measurement.q r6 = r7.a(r2, r6)
            java.lang.Double r6 = r6.d()
            double r6 = r6.doubleValue()
            double r6 = com.google.android.gms.internal.measurement.C4735z1.a(r6)
            int r6 = (int) r6
            r7 = 0
            int r6 = java.lang.Math.max(r7, r6)
            if (r6 <= 0) goto L741
            r7 = r0
        L72a:
            int r8 = r0 + r6
            int r8 = java.lang.Math.min(r3, r8)
            if (r7 >= r8) goto L741
            com.google.android.gms.internal.measurement.q r8 = r5.u(r0)
            r4.y(r8)
            r5.D(r0)
            r17 = 1
            int r7 = r7 + 1
            goto L72a
        L741:
            int r3 = r1.size()
            r8 = 2
            if (r3 <= r8) goto L7d2
            r3 = 2
        L749:
            int r6 = r1.size()
            if (r3 >= r6) goto L7d2
            java.lang.Object r6 = r1.get(r3)
            com.google.android.gms.internal.measurement.q r6 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r6
            com.google.android.gms.internal.measurement.C r7 = r2.f53817b
            com.google.android.gms.internal.measurement.q r6 = r7.a(r2, r6)
            boolean r7 = r6 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r7 != 0) goto L7ba
            int r7 = r0 + r3
            r19 = 2
            int r7 = r7 + (-2)
            if (r7 < 0) goto L7ae
            int r8 = r5.A()
            if (r7 < r8) goto L775
            r5.E(r7, r6)
            r10 = r27
            r17 = 1
            goto L7a9
        L775:
            java.lang.Object r8 = r27.lastKey()
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
        L77f:
            if (r8 < r7) goto L7a2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r10 = r27
            java.lang.Object r9 = r10.get(r9)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            r17 = 1
            if (r9 == 0) goto L79d
            int r11 = r8 + 1
            r5.E(r11, r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r10.remove(r9)
        L79d:
            int r8 = r8 + (-1)
            r27 = r10
            goto L77f
        L7a2:
            r10 = r27
            r17 = 1
            r5.E(r7, r6)
        L7a9:
            int r3 = r3 + 1
            r27 = r10
            goto L749
        L7ae:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid value index: "
            java.lang.String r1 = F9.c.a(r7, r1)
            r0.<init>(r1)
            throw r0
        L7ba:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed to parse elements to add"
            r0.<init>(r1)
            throw r0
        L7c2:
            if (r0 >= r3) goto L7d2
            com.google.android.gms.internal.measurement.q r1 = r5.u(r0)
            r4.y(r1)
            r1 = 0
            r5.E(r0, r1)
            r6 = 1
            int r0 = r0 + r6
            goto L7c2
        L7d2:
            return r4
        L7d3:
            r2 = r35
            r1 = r36
            r6 = 1
            com.google.android.gms.internal.measurement.q r0 = p423ue.a.n(r5, r2, r1, r6)
            return r0
        L7dd:
            r2 = r35
            r1 = r36
            r10 = r27
            r4 = r29
            r6 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r6, r3, r1)
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r2.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r2, r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.r
            if (r1 == 0) goto L837
            int r1 = r10.size()
            if (r1 != 0) goto L806
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            return r0
        L806:
            com.google.android.gms.internal.measurement.q r1 = r5.c()
            com.google.android.gms.internal.measurement.g r1 = (com.google.android.gms.internal.measurement.C4601g) r1
            com.google.android.gms.internal.measurement.r r0 = (com.google.android.gms.internal.measurement.r) r0
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r4 = 0
            com.google.android.gms.internal.measurement.g r0 = p423ue.a.m(r5, r2, r0, r4, r3)
            com.google.android.gms.internal.measurement.g r2 = new com.google.android.gms.internal.measurement.g
            r2.<init>()
            java.util.Iterator r0 = r0.H()
        L81e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L836
            java.lang.Object r3 = r0.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            com.google.android.gms.internal.measurement.q r3 = r1.u(r3)
            r2.y(r3)
            goto L81e
        L836:
            return r2
        L837:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4)
            throw r0
        L83d:
            r2 = r35
            r1 = r36
            com.google.android.gms.internal.measurement.q r0 = r5.c()
            com.google.android.gms.internal.measurement.g r0 = (com.google.android.gms.internal.measurement.C4601g) r0
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L89e
            java.util.Iterator r1 = r1.iterator()
        L851:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L89e
            java.lang.Object r3 = r1.next()
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r4 = r2.f53817b
            com.google.android.gms.internal.measurement.q r3 = r4.a(r2, r3)
            boolean r4 = r3 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r4 != 0) goto L896
            int r4 = r0.A()
            boolean r5 = r3 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r5 == 0) goto L892
            com.google.android.gms.internal.measurement.g r3 = (com.google.android.gms.internal.measurement.C4601g) r3
            java.util.Iterator r5 = r3.H()
        L875:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L851
            java.lang.Object r6 = r5.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r7 = r6.intValue()
            int r7 = r7 + r4
            int r6 = r6.intValue()
            com.google.android.gms.internal.measurement.q r6 = r3.u(r6)
            r0.E(r7, r6)
            goto L875
        L892:
            r0.E(r4, r3)
            goto L851
        L896:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Failed evaluation of arguments"
            r0.<init>(r1)
            throw r0
        L89e:
            return r0
        L89f:
            r1 = r36
            r0 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r0, r4, r1)
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            r1 = r28
            java.lang.String r1 = r5.B(r1)
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4636l
    public final void s(java.lang.String r1, com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r0 = this;
            java.util.TreeMap r0 = r0.f53748b
            if (r2 != 0) goto L8
            r0.remove(r1)
            return
        L8:
            r0.put(r1, r2)
            return
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = ","
            java.lang.String r1 = r1.B(r0)
            return r1
    }

    public final com.google.android.gms.internal.measurement.InterfaceC4671q u(int r2) {
            r1 = this;
            int r0 = r1.A()
            if (r2 >= r0) goto L1e
            boolean r0 = r1.F(r2)
            if (r0 == 0) goto L1b
            java.util.TreeMap r1 = r1.f53747a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            if (r1 == 0) goto L1b
            return r1
        L1b:
            com.google.android.gms.internal.measurement.x r1 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r1
        L1e:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "Attempting to get element outside of current array"
            r1.<init>(r2)
            throw r1
    }

    public final void y(com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r1 = this;
            int r0 = r1.A()
            r1.E(r0, r2)
            return
    }
}
