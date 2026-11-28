package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements L0.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<java.lang.Object, java.lang.Boolean> f11344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.K<java.lang.String, java.util.List<java.lang.Object>> f11345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F.K<java.lang.String, java.util.List<p308oi.a<java.lang.Object>>> f11346c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements L0.n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ F.K<java.lang.String, java.util.List<p308oi.a<java.lang.Object>>> f11347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f11348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<java.lang.Object> f11349c;

        public a(F.K<java.lang.String, java.util.List<p308oi.a<java.lang.Object>>> r1, java.lang.String r2, p308oi.a<? extends java.lang.Object> r3) {
                r0 = this;
                r0.<init>()
                r0.f11347a = r1
                r0.f11348b = r2
                r0.f11349c = r3
                return
        }

        @Override // L0.n.a
        public final void a() {
                r3 = this;
                F.K<java.lang.String, java.util.List<oi.a<java.lang.Object>>> r0 = r3.f11347a
                java.lang.String r1 = r3.f11348b
                java.lang.Object r2 = r0.k(r1)
                java.util.List r2 = (java.util.List) r2
                if (r2 == 0) goto L11
                oi.a<java.lang.Object> r3 = r3.f11349c
                r2.remove(r3)
            L11:
                r3 = r2
                java.util.Collection r3 = (java.util.Collection) r3
                if (r3 == 0) goto L20
                boolean r3 = r3.isEmpty()
                if (r3 == 0) goto L1d
                goto L20
            L1d:
                r0.m(r1, r2)
            L20:
                return
        }
    }

    public o(java.util.Map<java.lang.String, ? extends java.util.List<? extends java.lang.Object>> r3, p308oi.l<java.lang.Object, java.lang.Boolean> r4) {
            r2 = this;
            r2.<init>()
            r2.f11344a = r4
            if (r3 == 0) goto L37
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto Le
            goto L37
        Le:
            F.K r4 = new F.K
            int r0 = r3.size()
            r4.<init>(r0)
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L1f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r4.m(r1, r0)
            goto L1f
        L37:
            r4 = 0
        L38:
            r2.f11345b = r4
            return
    }

    @Override // L0.n
    public final boolean a(java.lang.Object r1) {
            r0 = this;
            oi.l<java.lang.Object, java.lang.Boolean> r0 = r0.f11344a
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // L0.n
    public final L0.n.a b(java.lang.String r4, p308oi.a<? extends java.lang.Object> r5) {
            r3 = this;
            int r0 = r4.length()
            r1 = 0
        L5:
            if (r1 >= r0) goto L37
            char r2 = r4.charAt(r1)
            boolean r2 = Gj.C1149a.q(r2)
            if (r2 != 0) goto L34
            F.K<java.lang.String, java.util.List<oi.a<java.lang.Object>>> r0 = r3.f11346c
            if (r0 != 0) goto L1b
            F.K r0 = F.W.b()
            r3.f11346c = r0
        L1b:
            java.lang.Object r3 = r0.d(r4)
            if (r3 != 0) goto L29
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0.m(r4, r3)
        L29:
            java.util.List r3 = (java.util.List) r3
            r3.add(r5)
            L0.o$a r3 = new L0.o$a
            r3.<init>(r0, r4, r5)
            return r3
        L34:
            int r1 = r1 + 1
            goto L5
        L37:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Registered key is empty or blank"
            r3.<init>(r4)
            throw r3
    }

    @Override // L0.n
    public final java.util.Map<java.lang.String, java.util.List<java.lang.Object>> c() {
            r27 = this;
            r0 = r27
            F.K<java.lang.String, java.util.List<java.lang.Object>> r1 = r0.f11345b
            if (r1 != 0) goto Ld
            F.K<java.lang.String, java.util.List<oi.a<java.lang.Object>>> r2 = r0.f11346c
            if (r2 != 0) goto Ld
            bi.y r0 = p042bi.y.f36259a
            return r0
        Ld:
            r2 = 0
            if (r1 == 0) goto L13
            int r3 = r1.f3551e
            goto L14
        L13:
            r3 = r2
        L14:
            F.K<java.lang.String, java.util.List<oi.a<java.lang.Object>>> r4 = r0.f11346c
            if (r4 == 0) goto L1b
            int r4 = r4.f3551e
            goto L1c
        L1b:
            r4 = r2
        L1c:
            int r3 = r3 + r4
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>(r3)
            r3 = 7
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r11 = 8
            if (r1 == 0) goto L8e
            java.lang.Object[] r12 = r1.f3548b
            java.lang.Object[] r13 = r1.f3549c
            long[] r1 = r1.f3547a
            int r14 = r1.length
            int r14 = r14 + (-2)
            if (r14 < 0) goto L8e
            r15 = r2
            r16 = 128(0x80, double:6.3E-322)
        L3a:
            r5 = r1[r15]
            r18 = 255(0xff, double:1.26E-321)
            long r7 = ~r5
            long r7 = r7 << r3
            long r7 = r7 & r5
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L81
            int r7 = r15 - r14
            int r7 = ~r7
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = r2
        L4e:
            if (r8 >= r7) goto L7a
            long r20 = r5 & r18
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 >= 0) goto L6e
            int r20 = r15 << 3
            int r20 = r20 + r8
            r21 = r12[r20]
            r20 = r13[r20]
            r22 = r3
            r3 = r20
            java.util.List r3 = (java.util.List) r3
            r23 = r9
            r9 = r21
            java.lang.String r9 = (java.lang.String) r9
            r4.put(r9, r3)
            goto L72
        L6e:
            r22 = r3
            r23 = r9
        L72:
            long r5 = r5 >> r11
            int r8 = r8 + 1
            r3 = r22
            r9 = r23
            goto L4e
        L7a:
            r22 = r3
            r23 = r9
            if (r7 != r11) goto L96
            goto L85
        L81:
            r22 = r3
            r23 = r9
        L85:
            if (r15 == r14) goto L96
            int r15 = r15 + 1
            r3 = r22
            r9 = r23
            goto L3a
        L8e:
            r22 = r3
            r23 = r9
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
        L96:
            F.K<java.lang.String, java.util.List<oi.a<java.lang.Object>>> r1 = r0.f11346c
            if (r1 == 0) goto L162
            java.lang.Object[] r3 = r1.f3548b
            java.lang.Object[] r5 = r1.f3549c
            long[] r1 = r1.f3547a
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L162
            r7 = r2
        La6:
            r8 = r1[r7]
            long r12 = ~r8
            long r12 = r12 << r22
            long r12 = r12 & r8
            long r12 = r12 & r23
            int r10 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
            if (r10 == 0) goto L155
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            int r10 = 8 - r10
            r12 = r2
        Lba:
            if (r12 >= r10) goto L14f
            long r13 = r8 & r18
            int r13 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r13 >= 0) goto L140
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r5[r13]
            java.util.List r13 = (java.util.List) r13
            java.lang.String r14 = (java.lang.String) r14
            int r15 = r13.size()
            r20 = r11
            r11 = 1
            if (r15 != r11) goto L104
            java.lang.Object r11 = r13.get(r2)
            oi.a r11 = (p308oi.a) r11
            java.lang.Object r11 = r11.invoke()
            if (r11 == 0) goto Lf3
            boolean r13 = r0.a(r11)
            if (r13 == 0) goto Lf6
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.util.ArrayList r11 = p042bi.o.p(r11)
            r4.put(r14, r11)
        Lf3:
            r26 = r1
            goto L144
        Lf6:
            java.lang.String r0 = L0.d.a(r11)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L104:
            int r11 = r13.size()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>(r11)
        L10d:
            if (r2 >= r11) goto L13a
            java.lang.Object r25 = r13.get(r2)
            oi.a r25 = (p308oi.a) r25
            r26 = r1
            java.lang.Object r1 = r25.invoke()
            if (r1 == 0) goto L132
            boolean r25 = r0.a(r1)
            if (r25 == 0) goto L124
            goto L132
        L124:
            java.lang.String r0 = L0.d.a(r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L132:
            r15.add(r1)
            int r2 = r2 + 1
            r1 = r26
            goto L10d
        L13a:
            r26 = r1
            r4.put(r14, r15)
            goto L144
        L140:
            r26 = r1
            r20 = r11
        L144:
            long r8 = r8 >> r20
            int r12 = r12 + 1
            r11 = r20
            r1 = r26
            r2 = 0
            goto Lba
        L14f:
            r26 = r1
            r1 = r11
            if (r10 != r1) goto L162
            goto L158
        L155:
            r26 = r1
            r1 = r11
        L158:
            if (r7 == r6) goto L162
            int r7 = r7 + 1
            r11 = r1
            r1 = r26
            r2 = 0
            goto La6
        L162:
            return r4
    }

    @Override // L0.n
    public final java.lang.Object d(java.lang.String r6) {
            r5 = this;
            r0 = 0
            F.K<java.lang.String, java.util.List<java.lang.Object>> r5 = r5.f11345b
            if (r5 == 0) goto Lc
            java.lang.Object r1 = r5.k(r6)
            java.util.List r1 = (java.util.List) r1
            goto Ld
        Lc:
            r1 = r0
        Ld:
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L43
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L19
            goto L43
        L19:
            int r0 = r1.size()
            r2 = 1
            if (r0 <= r2) goto L3d
            if (r5 == 0) goto L3d
            int r0 = r1.size()
            java.util.List r0 = r1.subList(r2, r0)
            int r2 = r5.i(r6)
            if (r2 >= 0) goto L31
            int r2 = ~r2
        L31:
            java.lang.Object[] r3 = r5.f3549c
            r4 = r3[r2]
            java.lang.Object[] r5 = r5.f3548b
            r5[r2] = r6
            r3[r2] = r0
            java.util.List r4 = (java.util.List) r4
        L3d:
            r5 = 0
            java.lang.Object r5 = r1.get(r5)
            return r5
        L43:
            return r0
    }
}
