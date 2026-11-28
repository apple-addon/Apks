package Vi;

/* JADX INFO: renamed from: Vi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2610g {

    /* JADX INFO: renamed from: Vi.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p426uj.o0 f24310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24311b;

        public a(p426uj.o0 r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f24310a = r1
                r0.f24311b = r2
                return
        }
    }

    /* JADX INFO: renamed from: Vi.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p426uj.H f24312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f24314c;

        public b(p426uj.H r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.f24312a = r1
                r0.f24313b = r2
                r0.f24314c = r3
                return
        }
    }

    public static Vi.C2610g.b a(p426uj.H r18, Vi.C2605b r19, int r20, Vi.b0 r21, boolean r22, boolean r23) {
            r0 = r19
            r1 = r21
            r2 = r23
            r3 = 2
            r4 = 0
            r5 = 1
            java.lang.String r6 = "<this>"
            kotlin.jvm.internal.l.g(r1, r6)
            Vi.b0 r6 = Vi.b0.INFLEXIBLE
            if (r1 == r6) goto L14
            r7 = r5
            goto L15
        L14:
            r7 = r4
        L15:
            if (r2 == 0) goto L1c
            if (r22 != 0) goto L1a
            goto L1c
        L1a:
            r8 = r4
            goto L1d
        L1c:
            r8 = r5
        L1d:
            r9 = 0
            if (r7 != 0) goto L30
            java.util.List r7 = r18.y()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L30
            Vi.g$b r0 = new Vi.g$b
            r0.<init>(r9, r5, r4)
            return r0
        L30:
            uj.Y r7 = r18.n0()
            Ei.h r7 = r7.d()
            if (r7 != 0) goto L40
            Vi.g$b r0 = new Vi.g$b
            r0.<init>(r9, r5, r4)
            return r0
        L40:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r20)
            java.lang.Object r10 = r0.invoke(r10)
            Vi.h r10 = (Vi.C2611h) r10
            Vi.f r11 = Vi.d0.f24305a
            if (r1 == r6) goto Lbb
            boolean r11 = r7 instanceof Ei.InterfaceC1072e
            if (r11 != 0) goto L53
            goto Lbb
        L53:
            Vi.i r11 = r10.f24317b
            Vi.i r12 = Vi.EnumC2612i.READ_ONLY
            if (r11 != r12) goto L9c
            Vi.b0 r11 = Vi.b0.FLEXIBLE_LOWER
            if (r1 != r11) goto L9c
            r11 = r7
            Ei.e r11 = (Ei.InterfaceC1072e) r11
            java.lang.String r12 = Di.c.f2901a
            dj.d r12 = p151gj.h.g(r11)
            java.util.HashMap<dj.d, dj.c> r13 = Di.c.f2910j
            boolean r12 = r13.containsKey(r12)
            if (r12 == 0) goto L9c
            dj.d r7 = p151gj.h.g(r11)
            java.lang.Object r7 = r13.get(r7)
            dj.c r7 = (p087dj.c) r7
            if (r7 == 0) goto L83
            Bi.m r11 = p232kj.d.e(r11)
            Ei.e r7 = r11.j(r7)
            goto Lbc
        L83:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Given class "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r2 = " is not a mutable collection"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L9c:
            Vi.i r11 = Vi.EnumC2612i.MUTABLE
            Vi.i r12 = r10.f24317b
            if (r12 != r11) goto Lbb
            Vi.b0 r11 = Vi.b0.FLEXIBLE_UPPER
            if (r1 != r11) goto Lbb
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            java.lang.String r11 = Di.c.f2901a
            dj.d r11 = p151gj.h.g(r7)
            java.util.HashMap<dj.d, dj.c> r12 = Di.c.f2911k
            boolean r11 = r12.containsKey(r11)
            if (r11 == 0) goto Lbb
            Ei.e r7 = Di.d.a(r7)
            goto Lbc
        Lbb:
            r7 = r9
        Lbc:
            if (r1 == r6) goto Ld7
            Vi.k r1 = r10.f24316a
            if (r1 != 0) goto Lc4
            r1 = -1
            goto Lcc
        Lc4:
            int[] r6 = Vi.d0.a.f24307a
            int r1 = r1.ordinal()
            r1 = r6[r1]
        Lcc:
            if (r1 == r5) goto Ld4
            if (r1 == r3) goto Ld1
            goto Ld7
        Ld1:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto Ld8
        Ld4:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto Ld8
        Ld7:
            r1 = r9
        Ld8:
            if (r7 == 0) goto Le0
            uj.Y r6 = r7.i()
            if (r6 != 0) goto Le4
        Le0:
            uj.Y r6 = r18.n0()
        Le4:
            int r11 = r20 + 1
            java.util.List r12 = r18.y()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.List r13 = r6.getParameters()
            java.lang.String r14 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r14 = r12.iterator()
            java.util.Iterator r15 = r13.iterator()
            r16 = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r5 = 10
            int r12 = p042bi.p.A(r12, r5)
            int r13 = p042bi.p.A(r13, r5)
            int r12 = java.lang.Math.min(r12, r13)
            r3.<init>(r12)
        L114:
            boolean r12 = r14.hasNext()
            if (r12 == 0) goto L1c7
            boolean r12 = r15.hasNext()
            if (r12 == 0) goto L1c7
            java.lang.Object r12 = r14.next()
            java.lang.Object r13 = r15.next()
            Ei.g0 r13 = (Ei.g0) r13
            uj.d0 r12 = (p426uj.d0) r12
            if (r8 != 0) goto L134
            Vi.g$a r5 = new Vi.g$a
            r5.<init>(r9, r4)
            goto L182
        L134:
            boolean r5 = r12.b()
            if (r5 != 0) goto L147
            uj.z r5 = r12.getType()
            uj.o0 r5 = r5.K0()
            Vi.g$a r5 = b(r5, r0, r11, r2)
            goto L182
        L147:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r11)
            java.lang.Object r5 = r0.invoke(r5)
            Vi.h r5 = (Vi.C2611h) r5
            Vi.k r5 = r5.f24316a
            Vi.k r9 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            if (r5 != r9) goto L17b
            uj.z r5 = r12.getType()
            uj.o0 r5 = r5.K0()
            Vi.g$a r9 = new Vi.g$a
            uj.H r0 = L0.a.r(r5)
            uj.H r0 = r0.O0(r4)
            uj.H r5 = L0.a.x(r5)
            r4 = 1
            uj.H r5 = r5.O0(r4)
            uj.o0 r0 = p426uj.C.a(r0, r5)
            r9.<init>(r0, r4)
            r5 = r9
            goto L182
        L17b:
            r4 = 1
            Vi.g$a r5 = new Vi.g$a
            r0 = 0
            r5.<init>(r0, r4)
        L182:
            int r0 = r5.f24311b
            int r11 = r11 + r0
            java.lang.String r0 = "getProjectionKind(...)"
            uj.o0 r4 = r5.f24310a
            if (r4 == 0) goto L197
            uj.p0 r5 = r12.c()
            kotlin.jvm.internal.l.f(r5, r0)
            uj.f0 r0 = D1.c.h(r4, r5, r13)
            goto L1bc
        L197:
            if (r7 == 0) goto L1b4
            boolean r4 = r12.b()
            if (r4 != 0) goto L1b4
            uj.z r4 = r12.getType()
            java.lang.String r5 = "getType(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            uj.p0 r5 = r12.c()
            kotlin.jvm.internal.l.f(r5, r0)
            uj.f0 r0 = D1.c.h(r4, r5, r13)
            goto L1bc
        L1b4:
            if (r7 == 0) goto L1bb
            uj.O r0 = p426uj.m0.j(r13)
            goto L1bc
        L1bb:
            r0 = 0
        L1bc:
            r3.add(r0)
            r0 = r19
            r4 = 0
            r5 = 10
            r9 = 0
            goto L114
        L1c7:
            int r11 = r11 - r20
            if (r7 != 0) goto L1ef
            if (r1 != 0) goto L1ef
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L1d4
            goto L1e7
        L1d4:
            java.util.Iterator r0 = r3.iterator()
        L1d8:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L1e7
            java.lang.Object r2 = r0.next()
            uj.d0 r2 = (p426uj.d0) r2
            if (r2 != 0) goto L1ef
            goto L1d8
        L1e7:
            Vi.g$b r0 = new Vi.g$b
            r1 = 0
            r2 = 0
            r0.<init>(r1, r11, r2)
            return r0
        L1ef:
            Fi.g r0 = r18.getAnnotations()
            Vi.f r2 = Vi.d0.f24306b
            if (r7 == 0) goto L1f8
            goto L1f9
        L1f8:
            r2 = 0
        L1f9:
            Vi.f r4 = Vi.d0.f24305a
            if (r1 == 0) goto L1fe
            goto L1ff
        L1fe:
            r4 = 0
        L1ff:
            r5 = 3
            Fi.g[] r5 = new Fi.g[r5]
            r17 = 0
            r5[r17] = r0
            r0 = 1
            r5[r0] = r2
            r5[r16] = r4
            java.util.List r2 = p042bi.n.P(r5)
            r4 = r2
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            int r4 = r4.size()
            if (r4 == 0) goto L29b
            if (r4 == r0) goto L224
            Fi.n r4 = new Fi.n
            java.util.List r2 = p042bi.v.M0(r2)
            r4.<init>(r2)
            goto L22b
        L224:
            java.lang.Object r2 = p042bi.v.z0(r2)
            r4 = r2
            Fi.g r4 = (Fi.g) r4
        L22b:
            uj.W r2 = Gj.p.i(r4)
            java.util.List r4 = r18.y()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r5 = r3.iterator()
            java.util.Iterator r7 = r4.iterator()
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            int r3 = p042bi.p.A(r3, r9)
            int r4 = p042bi.p.A(r4, r9)
            int r3 = java.lang.Math.min(r3, r4)
            r8.<init>(r3)
        L250:
            boolean r3 = r5.hasNext()
            if (r3 == 0) goto L270
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L270
            java.lang.Object r3 = r5.next()
            java.lang.Object r4 = r7.next()
            uj.d0 r4 = (p426uj.d0) r4
            uj.d0 r3 = (p426uj.d0) r3
            if (r3 != 0) goto L26b
            goto L26c
        L26b:
            r4 = r3
        L26c:
            r8.add(r4)
            goto L250
        L270:
            if (r1 == 0) goto L278
            boolean r3 = r1.booleanValue()
        L276:
            r4 = 0
            goto L27d
        L278:
            boolean r3 = r18.I0()
            goto L276
        L27d:
            uj.H r2 = p426uj.C.c(r2, r6, r8, r3, r4)
            boolean r3 = r10.f24318c
            if (r3 == 0) goto L28b
            Vi.j r3 = new Vi.j
            r3.<init>(r2)
            r2 = r3
        L28b:
            if (r1 == 0) goto L293
            boolean r1 = r10.f24319d
            if (r1 == 0) goto L293
            r4 = r0
            goto L295
        L293:
            r4 = r17
        L295:
            Vi.g$b r0 = new Vi.g$b
            r0.<init>(r2, r11, r4)
            return r0
        L29b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "At least one Annotations object expected"
            r0.<init>(r1)
            throw r0
    }

    public static Vi.C2610g.a b(p426uj.o0 r16, Vi.C2605b r17, int r18, boolean r19) {
            r0 = r16
            boolean r1 = p133g1.c.l(r0)
            r2 = 0
            if (r1 == 0) goto L10
            Vi.g$a r0 = new Vi.g$a
            r1 = 1
            r0.<init>(r2, r1)
            return r0
        L10:
            boolean r1 = r0 instanceof p426uj.AbstractC6327t
            if (r1 == 0) goto L7d
            boolean r7 = r0 instanceof Si.i
            r1 = r0
            uj.t r1 = (p426uj.AbstractC6327t) r1
            Vi.b0 r6 = Vi.b0.FLEXIBLE_LOWER
            uj.H r3 = r1.f77077b
            r4 = r17
            r5 = r18
            r8 = r19
            Vi.g$b r9 = a(r3, r4, r5, r6, r7, r8)
            Vi.b0 r6 = Vi.b0.FLEXIBLE_UPPER
            uj.H r3 = r1.f77078c
            r4 = r17
            r5 = r18
            r8 = r19
            Vi.g$b r3 = a(r3, r4, r5, r6, r7, r8)
            uj.H r4 = r3.f24312a
            uj.H r5 = r9.f24312a
            if (r5 != 0) goto L3e
            if (r4 != 0) goto L3e
            goto L75
        L3e:
            boolean r2 = r9.f24314c
            if (r2 != 0) goto L64
            boolean r2 = r3.f24314c
            if (r2 == 0) goto L47
            goto L64
        L47:
            uj.H r0 = r1.f77078c
            uj.H r1 = r1.f77077b
            if (r7 == 0) goto L59
            Si.i r2 = new Si.i
            if (r5 != 0) goto L52
            r5 = r1
        L52:
            if (r4 != 0) goto L55
            r4 = r0
        L55:
            r2.<init>(r5, r4)
            goto L75
        L59:
            if (r5 != 0) goto L5c
            r5 = r1
        L5c:
            if (r4 != 0) goto L5f
            r4 = r0
        L5f:
            uj.o0 r2 = p426uj.C.a(r5, r4)
            goto L75
        L64:
            if (r4 == 0) goto L6e
            if (r5 != 0) goto L69
            r5 = r4
        L69:
            uj.o0 r5 = p426uj.C.a(r5, r4)
            goto L71
        L6e:
            kotlin.jvm.internal.l.d(r5)
        L71:
            uj.o0 r2 = P0.o.p(r0, r5)
        L75:
            Vi.g$a r0 = new Vi.g$a
            int r1 = r9.f24313b
            r0.<init>(r2, r1)
            return r0
        L7d:
            boolean r1 = r0 instanceof p426uj.H
            if (r1 == 0) goto La3
            r10 = r0
            uj.H r10 = (p426uj.H) r10
            Vi.b0 r13 = Vi.b0.INFLEXIBLE
            r14 = 0
            r11 = r17
            r12 = r18
            r15 = r19
            Vi.g$b r1 = a(r10, r11, r12, r13, r14, r15)
            Vi.g$a r2 = new Vi.g$a
            boolean r3 = r1.f24314c
            uj.H r4 = r1.f24312a
            if (r3 == 0) goto L9d
            uj.o0 r4 = P0.o.p(r0, r4)
        L9d:
            int r0 = r1.f24313b
            r2.<init>(r4, r0)
            return r2
        La3:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
    }
}
