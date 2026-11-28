package p348qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p348qj.C6251n f74411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p348qj.N f74412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f74413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f74414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.h f74415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.h f74416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Object f74417g;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final qj.N.a f74418a = null;

        static {
                qj.N$a r0 = new qj.N$a
                java.lang.String r1 = "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;"
                r2 = 0
                java.lang.Class<dj.b> r3 = p087dj.b.class
                java.lang.String r4 = "outerClassId"
                r0.<init>(r3, r4, r1, r2)
                qj.N.a.f74418a = r0
                return
        }

        @Override // kotlin.jvm.internal.x, p445vi.n
        public final java.lang.Object get(java.lang.Object r1) {
                r0 = this;
                dj.b r1 = (p087dj.b) r1
                dj.b r0 = r1.e()
                return r0
        }
    }

    public N(p348qj.C6251n r4, p348qj.N r5, java.util.List<Yi.r> r6, java.lang.String r7, java.lang.String r8) {
            r3 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "typeParameterProtos"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "debugName"
            kotlin.jvm.internal.l.g(r7, r0)
            r3.<init>()
            r3.f74411a = r4
            r3.f74412b = r5
            r3.f74413c = r7
            r3.f74414d = r8
            qj.l r4 = r4.f74461a
            tj.c r5 = r4.f74441a
            Ei.F r7 = new Ei.F
            r8 = 2
            r7.<init>(r3, r8)
            tj.c$j r5 = r5.f(r7)
            r3.f74415e = r5
            tj.c r4 = r4.f74441a
            Ei.G r5 = new Ei.G
            r7 = 3
            r5.<init>(r3, r7)
            tj.c$j r4 = r4.f(r5)
            r3.f74416f = r4
            boolean r4 = r6.isEmpty()
            if (r4 == 0) goto L41
            bi.y r4 = p042bi.y.f36259a
            goto L6d
        L41:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r5 = r6.iterator()
            r6 = 0
        L4d:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L6d
            int r7 = r6 + 1
            java.lang.Object r8 = r5.next()
            Yi.r r8 = (Yi.r) r8
            int r0 = r8.f27360d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            sj.x r1 = new sj.x
            qj.n r2 = r3.f74411a
            r1.<init>(r2, r8, r6)
            r4.put(r0, r1)
            r6 = r7
            goto L4d
        L6d:
            r3.f74417g = r4
            return
    }

    public static p426uj.H a(p426uj.H r7, p426uj.AbstractC6333z r8) {
            Bi.m r0 = D1.c.m(r7)
            Fi.g r1 = r7.getAnnotations()
            uj.z r2 = Bi.i.f(r7)
            java.util.List r3 = Bi.i.d(r7)
            java.util.List r4 = Bi.i.g(r7)
            java.util.List r4 = p042bi.v.W(r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r5 = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r5, r6)
            r4.<init>(r6)
            java.util.Iterator r5 = r5.iterator()
        L2a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L3e
            java.lang.Object r6 = r5.next()
            uj.d0 r6 = (p426uj.d0) r6
            uj.z r6 = r6.getType()
            r4.add(r6)
            goto L2a
        L3e:
            r6 = 1
            r5 = r8
            uj.H r8 = Bi.i.b(r0, r1, r2, r3, r4, r5, r6)
            boolean r7 = r7.I0()
            uj.H r7 = r8.O0(r7)
            return r7
    }

    public static final java.util.ArrayList e(Yi.p r2, p348qj.N r3) {
            java.util.List<Yi.p$b> r0 = r2.f27297d
            java.lang.String r1 = "getArgumentList(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            qj.n r1 = r3.f74411a
            aj.g r1 = r1.f74464d
            Yi.p r2 = p021aj.f.a(r2, r1)
            if (r2 == 0) goto L18
            java.util.ArrayList r2 = e(r2, r3)
            goto L19
        L18:
            r2 = 0
        L19:
            if (r2 != 0) goto L1d
            bi.x r2 = p042bi.x.f36258a
        L1d:
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r2 = p042bi.v.u0(r2, r0)
            return r2
    }

    public static p426uj.W f(java.util.List r0, Fi.g r1, p426uj.Y r2, Ei.InterfaceC1078k r3) {
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L11:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L25
            java.lang.Object r3 = r0.next()
            uj.V r3 = (p426uj.V) r3
            uj.W r3 = r3.a(r1)
            r2.add(r3)
            goto L11
        L25:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r2.iterator()
        L2e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3e
            java.lang.Object r2 = r1.next()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            p042bi.s.D(r2, r0)
            goto L2e
        L3e:
            uj.W$a r1 = p426uj.W.f77019b
            r1.getClass()
            uj.W r0 = uj.W.a.j(r0)
            return r0
    }

    public static final Ei.InterfaceC1072e h(p348qj.N r3, Yi.p r4, int r5) {
            qj.n r0 = r3.f74411a
            aj.c r0 = r0.f74462b
            dj.b r5 = p348qj.F.a(r0, r5)
            Ei.L r0 = new Ei.L
            r1 = 3
            r0.<init>(r3, r1)
            Fj.i r4 = Fj.p.x(r0, r4)
            qj.M r0 = p348qj.M.f74410a
            Fj.x r4 = Fj.t.H(r4, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        L21:
            r1 = r4
            Fj.x$a r1 = (Fj.x.a) r1
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r1 = r1.next()
            r0.add(r1)
            goto L21
        L32:
            qj.N$a r4 = qj.N.a.f74418a
            Fj.i r4 = Fj.p.x(r4, r5)
            int r4 = Fj.t.z(r4)
        L3c:
            int r1 = r0.size()
            if (r1 >= r4) goto L4b
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            goto L3c
        L4b:
            qj.n r3 = r3.f74411a
            qj.l r3 = r3.f74461a
            Ei.H r3 = r3.l
            Ei.e r3 = r3.a(r5, r0)
            return r3
    }

    public final java.util.List<Ei.g0> b() {
            r0 = this;
            java.lang.Object r0 = r0.f74417g
            java.util.Collection r0 = r0.values()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = p042bi.v.M0(r0)
            return r0
    }

    public final Ei.g0 c(int r3) {
            r2 = this;
            java.lang.Object r0 = r2.f74417g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r0.get(r1)
            Ei.g0 r0 = (Ei.g0) r0
            if (r0 != 0) goto L19
            qj.N r2 = r2.f74412b
            if (r2 == 0) goto L17
            Ei.g0 r2 = r2.c(r3)
            return r2
        L17:
            r2 = 0
            return r2
        L19:
            return r0
    }

    public final p426uj.H d(Yi.p r26, boolean r27) {
            r25 = this;
            r0 = r25
            r1 = r26
            r5 = 64
            r6 = 32
            r8 = 1
            r9 = 16
            java.lang.String r10 = "proto"
            kotlin.jvm.internal.l.g(r1, r10)
            int r10 = r1.f27296c
            r11 = r10 & 16
            r12 = 0
            if (r11 != r9) goto L19
            r11 = r8
            goto L1a
        L19:
            r11 = r12
        L1a:
            r13 = 128(0x80, float:1.8E-43)
            qj.n r14 = r0.f74411a
            if (r11 == 0) goto L34
            int r10 = r1.f27302j
            aj.c r11 = r14.f74462b
            dj.b r10 = p348qj.F.a(r11, r10)
            boolean r10 = r10.f56895c
            if (r10 == 0) goto L4a
            qj.l r10 = r14.f74461a
            qj.v r10 = r10.f74447g
            r10.getClass()
            goto L4a
        L34:
            r10 = r10 & r13
            if (r10 != r13) goto L4a
            int r10 = r1.f27304x
            aj.c r11 = r14.f74462b
            dj.b r10 = p348qj.F.a(r11, r10)
            boolean r10 = r10.f56895c
            if (r10 == 0) goto L4a
            qj.l r10 = r14.f74461a
            qj.v r10 = r10.f74447g
            r10.getClass()
        L4a:
            int r10 = r1.f27296c
            r11 = r10 & 16
            if (r11 != r9) goto L52
            r9 = r8
            goto L53
        L52:
            r9 = r12
        L53:
            java.lang.String r11 = "getTypeConstructor(...)"
            if (r9 == 0) goto L6f
            int r5 = r1.f27302j
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            tj.h r6 = r0.f74415e
            java.lang.Object r5 = r6.invoke(r5)
            Ei.h r5 = (Ei.InterfaceC1075h) r5
            if (r5 != 0) goto Lf8
            int r5 = r1.f27302j
            Ei.e r5 = h(r0, r1, r5)
            goto Lf8
        L6f:
            r9 = r10 & 32
            if (r9 != r6) goto L91
            int r5 = r1.f27303k
            Ei.g0 r5 = r0.c(r5)
            if (r5 != 0) goto Lf8
            wj.l r5 = wj.l.f82361a
            wj.k r5 = wj.k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER
            int r6 = r1.f27303k
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r9 = r0.f74414d
            java.lang.String[] r6 = new java.lang.String[]{r6, r9}
            wj.j r5 = wj.l.d(r5, r6)
            goto L10a
        L91:
            r6 = r10 & 64
            if (r6 != r5) goto Lde
            aj.c r5 = r14.f74462b
            int r6 = r1.l
            java.lang.String r5 = r5.c(r6)
            java.util.List r6 = r0.b()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        La7:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto Lc3
            java.lang.Object r9 = r6.next()
            r10 = r9
            Ei.g0 r10 = (Ei.g0) r10
            dj.f r10 = r10.getName()
            java.lang.String r10 = r10.e()
            boolean r10 = kotlin.jvm.internal.l.c(r10, r5)
            if (r10 == 0) goto La7
            goto Lc4
        Lc3:
            r9 = 0
        Lc4:
            r6 = r9
            Ei.g0 r6 = (Ei.g0) r6
            if (r6 != 0) goto Ldc
            wj.l r6 = wj.l.f82361a
            wj.k r6 = wj.k.CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME
            Ei.k r9 = r14.f74463c
            java.lang.String r9 = r9.toString()
            java.lang.String[] r5 = new java.lang.String[]{r5, r9}
            wj.j r5 = wj.l.d(r6, r5)
            goto L10a
        Ldc:
            r5 = r6
            goto Lf8
        Lde:
            r5 = r10 & 128(0x80, float:1.8E-43)
            if (r5 != r13) goto L100
            int r5 = r1.f27304x
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            tj.h r6 = r0.f74416f
            java.lang.Object r5 = r6.invoke(r5)
            Ei.h r5 = (Ei.InterfaceC1075h) r5
            if (r5 != 0) goto Lf8
            int r5 = r1.f27304x
            Ei.e r5 = h(r0, r1, r5)
        Lf8:
            uj.Y r5 = r5.i()
            kotlin.jvm.internal.l.f(r5, r11)
            goto L10a
        L100:
            wj.l r5 = wj.l.f82361a
            wj.k r5 = wj.k.UNKNOWN_TYPE
            java.lang.String[] r6 = new java.lang.String[r12]
            wj.j r5 = wj.l.d(r5, r6)
        L10a:
            Ei.h r6 = r5.d()
            boolean r6 = wj.l.f(r6)
            if (r6 == 0) goto L132
            wj.l r0 = wj.l.f82361a
            wj.k r0 = wj.k.TYPE_FOR_ERROR_TYPE_CONSTRUCTOR
            java.lang.String r1 = r5.toString()
            java.lang.String[] r1 = new java.lang.String[]{r1}
            java.lang.String r2 = "kind"
            kotlin.jvm.internal.l.g(r0, r2)
            bi.x r2 = p042bi.x.f36258a
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r8)
            java.lang.String[] r1 = (java.lang.String[]) r1
            wj.i r0 = wj.l.e(r0, r2, r5, r1)
            return r0
        L132:
            sj.a r6 = new sj.a
            qj.l r9 = r14.f74461a
            tj.c r9 = r9.f74441a
            qj.L r10 = new qj.L
            r10.<init>(r1, r0)
            r6.<init>(r9, r10)
            qj.l r9 = r14.f74461a
            java.util.List<uj.V> r10 = r9.f74457r
            Ei.k r13 = r14.f74463c
            uj.W r10 = f(r10, r6, r5, r13)
            java.util.ArrayList r15 = e(r1, r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r12 = 10
            int r12 = p042bi.p.A(r15, r12)
            r2.<init>(r12)
            java.util.Iterator r12 = r15.iterator()
            r15 = 0
        L15e:
            boolean r16 = r12.hasNext()
            r17 = 0
            aj.g r7 = r14.f74464d
            if (r16 == 0) goto L222
            java.lang.Object r16 = r12.next()
            int r18 = r15 + 1
            if (r15 < 0) goto L21e
            r4 = r16
            Yi.p$b r4 = (Yi.p.b) r4
            java.util.List r3 = r5.getParameters()
            java.lang.String r8 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r3, r8)
            java.lang.Object r3 = p042bi.v.e0(r15, r3)
            Ei.g0 r3 = (Ei.g0) r3
            Yi.p$b$c r8 = r4.f27310c
            Yi.p$b$c r15 = Yi.p.b.c.STAR
            if (r8 != r15) goto L1a0
            if (r3 != 0) goto L199
            uj.M r3 = new uj.M
            Ei.D r4 = r9.f74442b
            Bi.m r4 = r4.j()
            r3.<init>(r4)
        L196:
            r8 = 4
            goto L216
        L199:
            uj.O r4 = new uj.O
            r4.<init>(r3)
            r3 = r4
            goto L196
        L1a0:
            java.lang.String r3 = "getProjection(...)"
            kotlin.jvm.internal.l.f(r8, r3)
            int[] r3 = qj.I.a.f74404d
            int r15 = r8.ordinal()
            r3 = r3[r15]
            r15 = 1
            if (r3 == r15) goto L1d9
            r15 = 2
            if (r3 == r15) goto L1d6
            r15 = 3
            if (r3 == r15) goto L1d3
            r15 = 4
            if (r3 == r15) goto L1bf
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L1bf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Only IN, OUT and INV are supported. Actual argument: "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L1d3:
            uj.p0 r3 = p426uj.p0.INVARIANT
            goto L1db
        L1d6:
            uj.p0 r3 = p426uj.p0.OUT_VARIANCE
            goto L1db
        L1d9:
            uj.p0 r3 = p426uj.p0.IN_VARIANCE
        L1db:
            int r8 = r4.f27309b
            r16 = r8
            r15 = 2
            r8 = r16 & 2
            if (r8 != r15) goto L1e8
            Yi.p r7 = r4.f27311d
            r8 = 4
            goto L1f6
        L1e8:
            r8 = 4
            r15 = r16 & 4
            if (r15 != r8) goto L1f4
            int r15 = r4.f27312e
            Yi.p r7 = r7.a(r15)
            goto L1f6
        L1f4:
            r7 = r17
        L1f6:
            if (r7 != 0) goto L20c
            uj.f0 r3 = new uj.f0
            wj.k r7 = wj.k.NO_RECORDED_TYPE
            java.lang.String r4 = r4.toString()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            wj.i r4 = wj.l.c(r7, r4)
            r3.<init>(r4)
            goto L216
        L20c:
            uj.f0 r4 = new uj.f0
            uj.z r7 = r0.g(r7)
            r4.<init>(r7, r3)
            r3 = r4
        L216:
            r2.add(r3)
            r15 = r18
            r8 = 1
            goto L15e
        L21e:
            p042bi.o.z()
            throw r17
        L222:
            java.util.List r2 = p042bi.v.M0(r2)
            Ei.h r3 = r5.d()
            if (r27 == 0) goto L295
            boolean r4 = r3 instanceof Ei.f0
            if (r4 == 0) goto L295
            Ei.f0 r3 = (Ei.f0) r3
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r3, r4)
            java.lang.String r4 = "arguments"
            kotlin.jvm.internal.l.g(r2, r4)
            uj.S r19 = new uj.S
            r19.<init>()
            r4 = r17
            uj.T r20 = uj.T.a.a(r4, r3, r2)
            uj.W$a r2 = p426uj.W.f77019b
            r2.getClass()
            uj.W r2 = p426uj.W.f77020c
            java.lang.String r3 = "attributes"
            kotlin.jvm.internal.l.g(r2, r3)
            r22 = 0
            r23 = 0
            r24 = 1
            r21 = r2
            uj.H r2 = r19.c(r20, r21, r22, r23, r24)
            java.util.List<uj.V> r3 = r9.f74457r
            Fi.g r4 = r2.getAnnotations()
            java.util.ArrayList r4 = p042bi.v.s0(r6, r4)
            boolean r6 = r4.isEmpty()
            if (r6 == 0) goto L272
            Fi.g$a$a r4 = Fi.g.a.f4448a
            goto L278
        L272:
            Fi.h r6 = new Fi.h
            r6.<init>(r4)
            r4 = r6
        L278:
            uj.W r3 = f(r3, r4, r5, r13)
            boolean r4 = p426uj.m0.e(r2)
            if (r4 != 0) goto L289
            boolean r4 = r1.f27298e
            if (r4 == 0) goto L287
            goto L289
        L287:
            r8 = 0
            goto L28a
        L289:
            r8 = 1
        L28a:
            uj.H r2 = r2.O0(r8)
            uj.H r2 = r2.P0(r3)
        L292:
            r4 = 0
            goto L3bc
        L295:
            aj.b$a r3 = p021aj.b.f29150a
            int r4 = r1.f27292Q
            java.lang.Boolean r3 = r3.c(r4)
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L381
            boolean r3 = r1.f27298e
            java.util.List r4 = r5.getParameters()
            int r4 = r4.size()
            int r6 = r2.size()
            int r4 = r4 - r6
            if (r4 == 0) goto L2dd
            r15 = 1
            if (r4 == r15) goto L2ba
        L2b7:
            r4 = 0
            goto L36f
        L2ba:
            int r4 = r2.size()
            int r4 = r4 - r15
            if (r4 < 0) goto L2d9
            Bi.m r6 = r5.j()
            Ei.e r4 = r6.w(r4)
            uj.Y r4 = r4.i()
            kotlin.jvm.internal.l.f(r4, r11)
            r6 = 0
            uj.H r17 = p426uj.C.c(r10, r4, r2, r3, r6)
            r4 = r17
            goto L36f
        L2d9:
            r6 = 0
            r4 = r6
            goto L36f
        L2dd:
            r6 = 0
            uj.H r4 = p426uj.C.c(r10, r5, r2, r3, r6)
            uj.Y r3 = r4.n0()
            Ei.h r3 = r3.d()
            if (r3 == 0) goto L2f1
            Ci.f r3 = Bi.i.e(r3)
            goto L2f2
        L2f1:
            r3 = 0
        L2f2:
            Ci.f$a r6 = Ci.f.a.f2186c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r6)
            if (r3 != 0) goto L2fb
            goto L2b7
        L2fb:
            java.util.List r3 = Bi.i.g(r4)
            java.lang.Object r3 = p042bi.v.m0(r3)
            uj.d0 r3 = (p426uj.d0) r3
            if (r3 == 0) goto L2b7
            uj.z r3 = r3.getType()
            if (r3 != 0) goto L30e
            goto L2b7
        L30e:
            uj.Y r6 = r3.n0()
            Ei.h r6 = r6.d()
            if (r6 == 0) goto L31d
            dj.c r6 = p232kj.d.g(r6)
            goto L31e
        L31d:
            r6 = 0
        L31e:
            java.util.List r8 = r3.y()
            int r8 = r8.size()
            r15 = 1
            if (r8 != r15) goto L36f
            dj.c r8 = Bi.s.f1483g
            boolean r8 = kotlin.jvm.internal.l.c(r6, r8)
            if (r8 != 0) goto L33a
            dj.c r8 = p348qj.O.f74419a
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            if (r6 != 0) goto L33a
            goto L36f
        L33a:
            java.util.List r3 = r3.y()
            java.lang.Object r3 = p042bi.v.z0(r3)
            uj.d0 r3 = (p426uj.d0) r3
            uj.z r3 = r3.getType()
            java.lang.String r6 = "getType(...)"
            kotlin.jvm.internal.l.f(r3, r6)
            boolean r6 = r13 instanceof Ei.InterfaceC1068a
            if (r6 == 0) goto L355
            r6 = r13
            Ei.a r6 = (Ei.InterfaceC1068a) r6
            goto L356
        L355:
            r6 = 0
        L356:
            if (r6 == 0) goto L35d
            dj.c r6 = p232kj.d.c(r6)
            goto L35e
        L35d:
            r6 = 0
        L35e:
            dj.c r8 = p348qj.K.f74407a
            boolean r6 = kotlin.jvm.internal.l.c(r6, r8)
            if (r6 == 0) goto L36b
            uj.H r4 = a(r4, r3)
            goto L36f
        L36b:
            uj.H r4 = a(r4, r3)
        L36f:
            if (r4 != 0) goto L37e
            wj.l r3 = wj.l.f82361a
            wj.k r3 = wj.k.INCONSISTENT_SUSPEND_FUNCTION
            r4 = 0
            java.lang.String[] r6 = new java.lang.String[r4]
            wj.i r2 = wj.l.e(r3, r2, r5, r6)
            goto L292
        L37e:
            r2 = r4
            goto L292
        L381:
            boolean r3 = r1.f27298e
            r4 = 0
            uj.H r2 = p426uj.C.c(r10, r5, r2, r3, r4)
            aj.b$a r3 = p021aj.b.f29151b
            int r5 = r1.f27292Q
            java.lang.Boolean r3 = r3.c(r5)
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L3bc
            r15 = 1
            uj.n r3 = p426uj.C6322n.a.a(r2, r15)
            if (r3 == 0) goto L39f
            r2 = r3
            goto L3bc
        L39f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "null DefinitelyNotNullType for '"
            r1.<init>(r3)
            r1.append(r2)
            r2 = 39
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L3bc:
            int r3 = r1.f27296c
            r5 = 1024(0x400, float:1.435E-42)
            r6 = r3 & 1024(0x400, float:1.435E-42)
            if (r6 != r5) goto L3c7
            Yi.p r7 = r1.f27290L
            goto L3d4
        L3c7:
            r5 = 2048(0x800, float:2.87E-42)
            r3 = r3 & r5
            if (r3 != r5) goto L3d3
            int r1 = r1.f27291M
            Yi.p r7 = r7.a(r1)
            goto L3d4
        L3d3:
            r7 = r4
        L3d4:
            if (r7 == 0) goto L3e0
            r4 = 0
            uj.H r0 = r0.d(r7, r4)
            uj.H r0 = p426uj.L.c(r2, r0)
            return r0
        L3e0:
            return r2
    }

    public final p426uj.AbstractC6333z g(Yi.p r9) {
            r8 = this;
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.l.g(r9, r0)
            int r0 = r9.f27296c
            r1 = 2
            r0 = r0 & r1
            r2 = 1
            if (r0 != r1) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L48
            qj.n r0 = r8.f74411a
            aj.c r1 = r0.f74462b
            int r3 = r9.f27299f
            java.lang.String r1 = r1.c(r3)
            uj.H r3 = r8.d(r9, r2)
            aj.g r4 = r0.f74464d
            int r5 = r9.f27296c
            r6 = r5 & 4
            r7 = 4
            if (r6 != r7) goto L2b
            Yi.p r4 = r9.f27300g
            goto L38
        L2b:
            r6 = 8
            r5 = r5 & r6
            if (r5 != r6) goto L37
            int r5 = r9.f27301h
            Yi.p r4 = r4.a(r5)
            goto L38
        L37:
            r4 = 0
        L38:
            kotlin.jvm.internal.l.d(r4)
            uj.H r8 = r8.d(r4, r2)
            qj.l r0 = r0.f74461a
            qj.s r0 = r0.f74450j
            uj.z r8 = r0.a(r9, r1, r3, r8)
            return r8
        L48:
            uj.H r8 = r8.d(r9, r2)
            return r8
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f74413c
            r0.append(r1)
            qj.N r3 = r3.f74412b
            if (r3 != 0) goto L11
            java.lang.String r3 = ""
            goto L21
        L11:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ". Child of "
            r1.<init>(r2)
            java.lang.String r3 = r3.f74413c
            r1.append(r3)
            java.lang.String r3 = r1.toString()
        L21:
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
