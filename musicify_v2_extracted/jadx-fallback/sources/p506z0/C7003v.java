package p506z0;

/* JADX INFO: renamed from: z0.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7003v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.C7010y0 f86189a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p506z0.C7010y0 f86190b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p506z0.C7010y0 f86191c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p506z0.C7010y0 f86192d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p506z0.C7010y0 f86193e = null;

    /* JADX INFO: renamed from: z0.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p506z0.T0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.L f86194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.C6993p0 f86195b;

        public a(p506z0.L r1, p506z0.C6993p0 r2) {
                r0 = this;
                r0.<init>()
                r0.f86194a = r1
                r0.f86195b = r2
                return
        }

        @Override // p506z0.T0
        public final void a(java.lang.Object r1) {
                r0 = this;
                return
        }

        @Override // p506z0.T0
        public final void d() {
                r0 = this;
                return
        }

        @Override // p506z0.T0
        public final p506z0.EnumC6960c0 i(p506z0.S0 r3, java.lang.Object r4) {
                r2 = this;
                z0.L r0 = r2.f86194a
                boolean r1 = r0 instanceof p506z0.T0
                if (r1 == 0) goto L9
                z0.T0 r0 = (p506z0.T0) r0
                goto La
            L9:
                r0 = 0
            La:
                if (r0 == 0) goto L12
                z0.c0 r0 = r0.i(r3, r4)
                if (r0 != 0) goto L14
            L12:
                z0.c0 r0 = p506z0.EnumC6960c0.IGNORED
            L14:
                z0.c0 r1 = p506z0.EnumC6960c0.IGNORED
                if (r0 != r1) goto L2c
                z0.p0 r2 = r2.f86195b
                java.lang.Object r0 = r2.f86116f
                java.util.Collection r0 = (java.util.Collection) r0
                kotlin.Pair r1 = new kotlin.Pair
                r1.<init>(r3, r4)
                java.util.ArrayList r3 = p042bi.v.v0(r1, r0)
                r2.f86116f = r3
                z0.c0 r2 = p506z0.EnumC6960c0.SCHEDULED
                return r2
            L2c:
                return r0
        }
    }

    static {
            z0.y0 r0 = new z0.y0
            java.lang.String r1 = "provider"
            r0.<init>(r1)
            p506z0.C7003v.f86189a = r0
            z0.y0 r0 = new z0.y0
            r0.<init>(r1)
            p506z0.C7003v.f86190b = r0
            z0.y0 r0 = new z0.y0
            java.lang.String r1 = "compositionLocalMap"
            r0.<init>(r1)
            p506z0.C7003v.f86191c = r0
            z0.y0 r0 = new z0.y0
            java.lang.String r1 = "providers"
            r0.<init>(r1)
            p506z0.C7003v.f86192d = r0
            z0.y0 r0 = new z0.y0
            java.lang.String r1 = "reference"
            r0.<init>(r1)
            p506z0.C7003v.f86193e = r0
            return
    }

    public static final void a(java.lang.String r3) {
            z0.m r0 = new z0.m
            java.lang.String r1 = "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("
            java.lang.String r2 = "). Please report to Google or use https://goo.gle/compose-feedback"
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public static final java.lang.Void b(java.lang.String r3) {
            z0.m r0 = new z0.m
            java.lang.String r1 = "Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API ("
            java.lang.String r2 = "). Please report to Google or use https://goo.gle/compose-feedback"
            java.lang.String r3 = F9.j.c(r1, r3, r2)
            r0.<init>(r3)
            throw r0
    }

    public static final p506z0.C6991o0 c(p506z0.L r38, p506z0.C6993p0 r39, p506z0.o1 r40, p506z0.InterfaceC6959c<?> r41) {
            r0 = r38
            r1 = r39
            r2 = r40
            r3 = r41
            r4 = 1
            z0.l1 r5 = new z0.l1
            r5.<init>()
            java.util.HashMap<z0.a, z0.a0> r6 = r2.f86091e
            if (r6 == 0) goto L15
            r5.e()
        L15:
            F.B<F.C> r6 = r2.f86092f
            if (r6 == 0) goto L20
            F.B r6 = new F.B
            r6.<init>()
            r5.l = r6
        L20:
            int r6 = r2.f86105t
            if (r3 == 0) goto L7d
            int r8 = r2.F(r6)
            if (r8 <= 0) goto L7d
            int r8 = r2.f86107v
        L2c:
            if (r8 <= 0) goto L3b
            boolean r9 = r2.y(r8)
            if (r9 != 0) goto L3b
            int[] r9 = r2.f86088b
            int r8 = r2.G(r8, r9)
            goto L2c
        L3b:
            if (r8 < 0) goto L7d
            boolean r9 = r2.y(r8)
            if (r9 == 0) goto L7d
            java.lang.Object r9 = r2.E(r8)
            int r10 = r8 + 1
            int r11 = r2.u(r8)
            int r11 = r11 + r8
            r8 = 0
        L4f:
            if (r10 >= r11) goto L68
            int r12 = r2.u(r10)
            int r12 = r12 + r10
            if (r12 <= r6) goto L59
            goto L68
        L59:
            boolean r13 = r2.y(r10)
            if (r13 == 0) goto L61
            r10 = r4
            goto L65
        L61:
            int r10 = r2.F(r10)
        L65:
            int r8 = r8 + r10
            r10 = r12
            goto L4f
        L68:
            boolean r10 = r2.y(r6)
            if (r10 == 0) goto L70
            r6 = r4
            goto L74
        L70:
            int r6 = r2.F(r6)
        L74:
            r3.j(r9)
            r3.d(r8, r6)
            r3.l()
        L7d:
            z0.a r3 = r1.f86115e
            boolean r6 = r3.a()
            if (r6 == 0) goto L235
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"
            kotlin.jvm.internal.l.e(r0, r6)
            r6 = r0
            z0.A r6 = (p506z0.A) r6
            F.K<java.lang.Object, java.lang.Object> r8 = r6.f85818H
            int r8 = r8.f3551e
            if (r8 <= 0) goto L221
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            F.K<java.lang.Object, java.lang.Object> r6 = r6.f85818H
            long[] r9 = r6.f3547a
            int r10 = r9.length
            int r10 = r10 + (-2)
            if (r10 < 0) goto L21a
            r11 = 0
        La2:
            r12 = r9[r11]
            long r14 = ~r12
            r16 = 7
            long r14 = r14 << r16
            long r14 = r14 & r12
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r17
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 == 0) goto L203
            int r14 = r11 - r10
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r19 = r4
            r4 = 0
        Lc1:
            if (r4 >= r14) goto L1f3
            r20 = 255(0xff, double:1.26E-321)
            long r22 = r12 & r20
            r24 = 128(0x80, double:6.3E-322)
            int r22 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r22 >= 0) goto L1d3
            int r22 = r11 << 3
            int r7 = r22 + r4
            r41 = r15
            java.lang.Object[] r15 = r6.f3548b
            r15 = r15[r7]
            r22 = r4
            java.lang.Object[] r4 = r6.f3549c
            r4 = r4[r7]
            r26 = r9
            java.lang.String r9 = "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap"
            kotlin.jvm.internal.l.e(r15, r9)
            boolean r9 = r4 instanceof F.L
            if (r9 == 0) goto L197
            java.lang.String r9 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>"
            kotlin.jvm.internal.l.e(r4, r9)
            F.L r4 = (F.L) r4
            java.lang.Object[] r9 = r4.f3555b
            r27 = r9
            long[] r9 = r4.f3554a
            r28 = r12
            int r12 = r9.length
            int r12 = r12 + (-2)
            if (r12 < 0) goto L18c
            r13 = 0
        Lfd:
            r0 = r9[r13]
            r31 = r9
            r30 = r10
            long r9 = ~r0
            long r9 = r9 << r16
            long r9 = r9 & r0
            long r9 = r9 & r17
            int r9 = (r9 > r17 ? 1 : (r9 == r17 ? 0 : -1))
            if (r9 == 0) goto L174
            int r9 = r13 - r12
            int r9 = ~r9
            int r9 = r9 >>> 31
            int r9 = 8 - r9
            r10 = 0
        L115:
            if (r10 >= r9) goto L169
            long r32 = r0 & r20
            int r32 = (r32 > r24 ? 1 : (r32 == r24 ? 0 : -1))
            if (r32 >= 0) goto L154
            int r32 = r13 << 3
            r33 = r0
            int r0 = r32 + r10
            r1 = r27[r0]
            r32 = r10
            r10 = r15
            z0.S0 r10 = (p506z0.S0) r10
            r35 = r15
            z0.a r15 = r10.f85920c
            r36 = r5
            if (r15 == 0) goto L151
            int r5 = r2.c(r3)
            r37 = r11
            int[] r11 = r2.f86088b
            int r11 = p506z0.n1.a(r5, r11)
            int r11 = r11 + r5
            int r15 = r15.f85995a
            if (r5 > r15) goto L15e
            if (r15 >= r11) goto L15e
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r10, r1)
            r8.add(r5)
            r4.m(r0)
            goto L15e
        L151:
            r37 = r11
            goto L15e
        L154:
            r33 = r0
            r36 = r5
            r32 = r10
            r37 = r11
            r35 = r15
        L15e:
            long r0 = r33 >> r41
            int r10 = r32 + 1
            r15 = r35
            r5 = r36
            r11 = r37
            goto L115
        L169:
            r0 = r41
            r36 = r5
            r37 = r11
            r35 = r15
            if (r9 != r0) goto L192
            goto L17a
        L174:
            r36 = r5
            r37 = r11
            r35 = r15
        L17a:
            if (r13 == r12) goto L192
            int r13 = r13 + 1
            r10 = r30
            r9 = r31
            r15 = r35
            r5 = r36
            r11 = r37
            r41 = 8
            goto Lfd
        L18c:
            r36 = r5
            r30 = r10
            r37 = r11
        L192:
            boolean r0 = r4.b()
            goto L1cb
        L197:
            r36 = r5
            r30 = r10
            r37 = r11
            r28 = r12
            r35 = r15
            java.lang.String r0 = "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap"
            kotlin.jvm.internal.l.e(r4, r0)
            r15 = r35
            z0.S0 r15 = (p506z0.S0) r15
            z0.a r0 = r15.f85920c
            if (r0 == 0) goto L1ca
            int r1 = r2.c(r3)
            int[] r5 = r2.f86088b
            int r5 = p506z0.n1.a(r1, r5)
            int r5 = r5 + r1
            int r0 = r0.f85995a
            if (r1 > r0) goto L1ca
            if (r0 >= r5) goto L1ca
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r15, r4)
            r8.add(r0)
            r0 = r19
            goto L1cb
        L1ca:
            r0 = 0
        L1cb:
            if (r0 == 0) goto L1d0
            r6.l(r7)
        L1d0:
            r0 = 8
            goto L1e0
        L1d3:
            r22 = r4
            r36 = r5
            r26 = r9
            r30 = r10
            r37 = r11
            r28 = r12
            r0 = r15
        L1e0:
            long r12 = r28 >> r0
            int r4 = r22 + 1
            r1 = r39
            r15 = r0
            r9 = r26
            r10 = r30
            r5 = r36
            r11 = r37
            r0 = r38
            goto Lc1
        L1f3:
            r36 = r5
            r26 = r9
            r30 = r10
            r37 = r11
            r0 = r15
            if (r14 != r0) goto L21e
            r10 = r30
            r7 = r37
            goto L20a
        L203:
            r19 = r4
            r36 = r5
            r26 = r9
            r7 = r11
        L20a:
            if (r7 == r10) goto L21e
            int r11 = r7 + 1
            r0 = r38
            r1 = r39
            r4 = r19
            r9 = r26
            r5 = r36
            goto La2
        L21a:
            r19 = r4
            r36 = r5
        L21e:
            r1 = r39
            goto L228
        L221:
            r19 = r4
            r36 = r5
            bi.x r8 = p042bi.x.f36258a
            goto L21e
        L228:
            java.lang.Object r0 = r1.f86116f
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r0 = p042bi.v.u0(r8, r0)
            r1.f86116f = r0
            goto L239
        L235:
            r19 = r4
            r36 = r5
        L239:
            z0.o1 r3 = r36.g()
            r3.d()     // Catch: java.lang.Throwable -> L2db
            z0.n0<java.lang.Object> r0 = r1.f86111a     // Catch: java.lang.Throwable -> L2db
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            r5 = 126665345(0x78cc281, float:2.1179178E-34)
            r6 = 0
            r3.S(r5, r0, r4, r6)     // Catch: java.lang.Throwable -> L2db
            p506z0.o1.z(r3)     // Catch: java.lang.Throwable -> L2db
            java.lang.Object r0 = r1.f86112b     // Catch: java.lang.Throwable -> L2db
            r3.U(r0)     // Catch: java.lang.Throwable -> L2db
            z0.a r0 = r1.f86115e     // Catch: java.lang.Throwable -> L2db
            java.util.List r0 = r2.D(r0, r3)     // Catch: java.lang.Throwable -> L2db
            r3.N()     // Catch: java.lang.Throwable -> L2db
            r3.j()     // Catch: java.lang.Throwable -> L2db
            r3.k()     // Catch: java.lang.Throwable -> L2db
            r2 = r19
            r3.e(r2)
            z0.o0 r2 = new z0.o0
            r3 = r36
            r2.<init>(r3)
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L2bc
            int r5 = r5.size()
            r6 = 0
        L27c:
            if (r6 >= r5) goto L2bc
            java.lang.Object r7 = r0.get(r6)
            z0.a r7 = (p506z0.C6953a) r7
            boolean r8 = r3.q(r7)
            if (r8 == 0) goto L2b7
            int r7 = r3.d(r7)
            int[] r8 = r3.f86067a
            int r8 = p506z0.n1.c(r7, r8)
            r19 = 1
            int r7 = r7 + 1
            int r9 = r3.f86068b
            if (r7 >= r9) goto L2a5
            int[] r9 = r3.f86067a
            int r7 = r7 * 5
            int r7 = r7 + 4
            r7 = r9[r7]
            goto L2a8
        L2a5:
            java.lang.Object[] r7 = r3.f86069c
            int r7 = r7.length
        L2a8:
            int r7 = r7 - r8
            if (r7 <= 0) goto L2b0
            java.lang.Object[] r7 = r3.f86069c
            r7 = r7[r8]
            goto L2b1
        L2b0:
            r7 = r4
        L2b1:
            boolean r7 = r7 instanceof p506z0.S0
            if (r7 == 0) goto L2b7
            r4 = 1
            goto L2bd
        L2b7:
            r19 = 1
            int r6 = r6 + 1
            goto L27c
        L2bc:
            r4 = 0
        L2bd:
            if (r4 == 0) goto L2da
            z0.v$a r4 = new z0.v$a
            r5 = r38
            r4.<init>(r5, r1)
            z0.o1 r1 = r3.g()
            z0.S0.a.a(r1, r0, r4)     // Catch: java.lang.Throwable -> L2d4
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2d4
            r0 = 1
            r1.e(r0)
            return r2
        L2d4:
            r0 = move-exception
            r6 = 0
            r1.e(r6)
            throw r0
        L2da:
            return r2
        L2db:
            r0 = move-exception
            r6 = 0
            r3.e(r6)
            throw r0
    }
}
