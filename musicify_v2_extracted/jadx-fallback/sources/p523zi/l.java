package p523zi;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<M extends java.lang.reflect.Member> implements p523zi.h<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f87567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p523zi.h<M> f87568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f87569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zi.l.a f87570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p425ui.f[] f87571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f87572f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p425ui.f f87573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<java.lang.reflect.Method>[] f87574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.reflect.Method f87575c;

        public a(p425ui.f r2, java.util.List<java.lang.reflect.Method>[] r3, java.lang.reflect.Method r4) {
                r1 = this;
                java.lang.String r0 = "argumentRange"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f87573a = r2
                r1.f87574b = r3
                r1.f87575c = r4
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p523zi.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Method f87576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Method f87577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f87578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList f87579d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.ArrayList f87580e;

        public b(Ei.InterfaceC1088v r5, p503yi.E r6, java.lang.String r7, java.util.List<? extends Ei.Q> r8) {
                r4 = this;
                java.lang.String r0 = "container"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "constructorDesc"
                kotlin.jvm.internal.l.g(r7, r0)
                r4.<init>()
                java.lang.String r0 = "constructor-impl"
                java.lang.reflect.Method r0 = r6.m(r0, r7)
                kotlin.jvm.internal.l.d(r0)
                r4.f87576a = r0
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "V"
                java.lang.String r7 = Gj.A.W(r7, r1)
                r0.append(r7)
                java.lang.Class r7 = r6.g()
                java.lang.String r7 = Ki.C1633f.b(r7)
                r0.append(r7)
                java.lang.String r7 = r0.toString()
                java.lang.String r0 = "box-impl"
                java.lang.reflect.Method r6 = r6.m(r0, r7)
                kotlin.jvm.internal.l.d(r6)
                r4.f87577b = r6
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.ArrayList r6 = new java.util.ArrayList
                r7 = 10
                int r0 = p042bi.p.A(r8, r7)
                r6.<init>(r0)
                java.util.Iterator r0 = r8.iterator()
            L51:
                boolean r1 = r0.hasNext()
                r2 = 0
                if (r1 == 0) goto L85
                java.lang.Object r1 = r0.next()
                Ei.Q r1 = (Ei.Q) r1
                uj.z r1 = r1.getType()
                java.lang.String r3 = "getType(...)"
                kotlin.jvm.internal.l.f(r1, r3)
                uj.H r1 = p426uj.i0.a(r1)
                java.util.ArrayList r3 = Fd.d.i(r1)
                if (r3 != 0) goto L80
                java.lang.Class r1 = Fd.d.q(r1)
                if (r1 == 0) goto L81
                java.lang.reflect.Method r1 = Fd.d.h(r1, r5)
                java.util.List r2 = Bd.c.l(r1)
                goto L81
            L80:
                r2 = r3
            L81:
                r6.add(r2)
                goto L51
            L85:
                r4.f87578c = r6
                java.util.ArrayList r5 = new java.util.ArrayList
                int r6 = p042bi.p.A(r8, r7)
                r5.<init>(r6)
                java.util.Iterator r6 = r8.iterator()
                r8 = 0
            L95:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto Lf9
                java.lang.Object r0 = r6.next()
                int r1 = r8 + 1
                if (r8 < 0) goto Lf5
                Ei.Q r0 = (Ei.Q) r0
                uj.z r0 = r0.getType()
                uj.Y r0 = r0.n0()
                Ei.h r0 = r0.d()
                java.lang.String r3 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
                kotlin.jvm.internal.l.e(r0, r3)
                Ei.e r0 = (Ei.InterfaceC1072e) r0
                java.util.ArrayList r3 = r4.f87578c
                java.lang.Object r8 = r3.get(r8)
                java.util.List r8 = (java.util.List) r8
                if (r8 == 0) goto Le5
                java.lang.Iterable r8 = (java.lang.Iterable) r8
                java.util.ArrayList r0 = new java.util.ArrayList
                int r3 = p042bi.p.A(r8, r7)
                r0.<init>(r3)
                java.util.Iterator r8 = r8.iterator()
            Ld1:
                boolean r3 = r8.hasNext()
                if (r3 == 0) goto Lf0
                java.lang.Object r3 = r8.next()
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3
                java.lang.Class r3 = r3.getReturnType()
                r0.add(r3)
                goto Ld1
            Le5:
                java.lang.Class r8 = p503yi.p0.k(r0)
                kotlin.jvm.internal.l.d(r8)
                java.util.List r0 = Bd.c.l(r8)
            Lf0:
                r5.add(r0)
                r8 = r1
                goto L95
            Lf5:
                p042bi.o.z()
                throw r2
            Lf9:
                r4.f87579d = r5
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r5 = r5.iterator()
            L104:
                boolean r7 = r5.hasNext()
                if (r7 == 0) goto L114
                java.lang.Object r7 = r5.next()
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                p042bi.s.D(r7, r6)
                goto L104
            L114:
                r4.f87580e = r6
                return
        }

        @Override // p523zi.h
        public final /* bridge */ /* synthetic */ java.lang.reflect.Member a() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p523zi.h
        public final java.util.List<java.lang.reflect.Type> b() {
                r0 = this;
                java.util.ArrayList r0 = r0.f87580e
                return r0
        }

        @Override // p523zi.h
        public final boolean c() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // p523zi.h
        public final java.lang.Object call(java.lang.Object[] r10) {
                r9 = this;
                java.lang.String r0 = "args"
                kotlin.jvm.internal.l.g(r10, r0)
                java.util.ArrayList r0 = r9.f87578c
                java.lang.String r1 = "other"
                kotlin.jvm.internal.l.g(r0, r1)
                int r1 = r10.length
                java.util.ArrayList r2 = new java.util.ArrayList
                r3 = 10
                int r4 = p042bi.p.A(r0, r3)
                int r4 = java.lang.Math.min(r4, r1)
                r2.<init>(r4)
                java.util.Iterator r0 = r0.iterator()
                r4 = 0
                r5 = r4
            L22:
                boolean r6 = r0.hasNext()
                if (r6 == 0) goto L3c
                java.lang.Object r6 = r0.next()
                if (r5 >= r1) goto L3c
                int r7 = r5 + 1
                r5 = r10[r5]
                kotlin.Pair r8 = new kotlin.Pair
                r8.<init>(r5, r6)
                r2.add(r8)
                r5 = r7
                goto L22
            L3c:
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                java.util.Iterator r0 = r2.iterator()
            L45:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L8c
                java.lang.Object r1 = r0.next()
                kotlin.Pair r1 = (kotlin.Pair) r1
                java.lang.Object r2 = r1.component1()
                java.lang.Object r1 = r1.component2()
                java.util.List r1 = (java.util.List) r1
                if (r1 == 0) goto L82
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r5 = new java.util.ArrayList
                int r6 = p042bi.p.A(r1, r3)
                r5.<init>(r6)
                java.util.Iterator r1 = r1.iterator()
            L6c:
                boolean r6 = r1.hasNext()
                if (r6 == 0) goto L86
                java.lang.Object r6 = r1.next()
                java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6
                java.lang.Object[] r7 = new java.lang.Object[r4]
                java.lang.Object r6 = r6.invoke(r2, r7)
                r5.add(r6)
                goto L6c
            L82:
                java.util.List r5 = Bd.c.l(r2)
            L86:
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                p042bi.s.D(r5, r10)
                goto L45
            L8c:
                java.lang.Object[] r0 = new java.lang.Object[r4]
                java.lang.Object[] r10 = r10.toArray(r0)
                int r0 = r10.length
                java.lang.Object[] r0 = java.util.Arrays.copyOf(r10, r0)
                java.lang.reflect.Method r1 = r9.f87576a
                r2 = 0
                r1.invoke(r2, r0)
                int r0 = r10.length
                java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r0)
                java.lang.reflect.Method r9 = r9.f87577b
                java.lang.Object r9 = r9.invoke(r2, r10)
                return r9
        }

        @Override // p523zi.h
        public final java.lang.reflect.Type getReturnType() {
                r1 = this;
                java.lang.reflect.Method r1 = r1.f87577b
                java.lang.Class r1 = r1.getReturnType()
                java.lang.String r0 = "getReturnType(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    public l(Ei.InterfaceC1088v r11, p523zi.h r12, boolean r13) {
            r10 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r11, r0)
            r10.<init>()
            r10.f87567a = r13
            boolean r0 = r12 instanceof zi.i.g.c
            java.lang.String r1 = "getValueParameters(...)"
            r2 = 0
            r3 = 0
            if (r0 == 0) goto La2
            Ei.X r0 = r11.O()
            if (r0 != 0) goto L1c
            Ei.X r0 = r11.L()
        L1c:
            if (r0 == 0) goto L23
            uj.z r0 = r0.getType()
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 == 0) goto La2
            boolean r4 = p151gj.j.h(r0)
            if (r4 == 0) goto La2
            if (r13 == 0) goto L5b
            java.util.List r13 = r11.g()
            kotlin.jvm.internal.l.f(r13, r1)
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            boolean r4 = r13 instanceof java.util.Collection
            if (r4 == 0) goto L45
            r4 = r13
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L45
            goto La2
        L45:
            java.util.Iterator r13 = r13.iterator()
        L49:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto La2
            java.lang.Object r4 = r13.next()
            Ei.n0 r4 = (Ei.n0) r4
            boolean r4 = r4.z0()
            if (r4 == 0) goto L49
        L5b:
            uj.H r13 = p426uj.i0.a(r0)
            java.util.ArrayList r13 = Fd.d.i(r13)
            kotlin.jvm.internal.l.d(r13)
            java.util.ArrayList r0 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r13, r4)
            r0.<init>(r4)
            java.util.Iterator r13 = r13.iterator()
        L75:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L90
            java.lang.Object r4 = r13.next()
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4
            r5 = r12
            zi.i$g$c r5 = (zi.i.g.c) r5
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.Object r5 = r5.f87560g
            java.lang.Object r4 = r4.invoke(r5, r6)
            r0.add(r4)
            goto L75
        L90:
            java.lang.Object[] r13 = new java.lang.Object[r3]
            java.lang.Object[] r13 = r0.toArray(r13)
            zi.i$g$d r0 = new zi.i$g$d
            zi.i$g r12 = (zi.i.g) r12
            M extends java.lang.reflect.Member r12 = r12.f87548a
            java.lang.reflect.Method r12 = (java.lang.reflect.Method) r12
            r0.<init>(r12, r13)
            r12 = r0
        La2:
            r10.f87568b = r12
            java.lang.reflect.Member r13 = r12.a()
            r10.f87569c = r13
            uj.z r13 = r11.getReturnType()
            kotlin.jvm.internal.l.d(r13)
            boolean r0 = r11.isSuspend()
            r4 = 1
            if (r0 == 0) goto Ld4
            uj.H r0 = p151gj.j.i(r13)
            if (r0 == 0) goto Lc9
            uj.k0 r5 = p426uj.k0.d(r13)
            uj.p0 r6 = p426uj.p0.INVARIANT
            uj.z r0 = r5.j(r0, r6)
            goto Lca
        Lc9:
            r0 = r2
        Lca:
            if (r0 == 0) goto Ld4
            boolean r0 = Bi.m.H(r0)
            if (r0 != r4) goto Ld4
        Ld2:
            r0 = r2
            goto L111
        Ld4:
            java.lang.Class r13 = Fd.d.q(r13)
            if (r13 == 0) goto Ld2
            java.lang.String r0 = "box-impl"
            java.lang.reflect.Method r5 = Fd.d.h(r13, r11)     // Catch: java.lang.NoSuchMethodException -> Lf0
            java.lang.Class r5 = r5.getReturnType()     // Catch: java.lang.NoSuchMethodException -> Lf0
            java.lang.Class[] r5 = new java.lang.Class[]{r5}     // Catch: java.lang.NoSuchMethodException -> Lf0
            java.lang.reflect.Method r0 = r13.getDeclaredMethod(r0, r5)     // Catch: java.lang.NoSuchMethodException -> Lf0
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.NoSuchMethodException -> Lf0
            goto L111
        Lf0:
            yi.h0 r10 = new yi.h0
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "No box method found in inline class: "
            r12.<init>(r0)
            r12.append(r13)
            java.lang.String r13 = " (calling "
            r12.append(r13)
            r12.append(r11)
            r11 = 41
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            r10.<init>(r11)
            throw r10
        L111:
            boolean r13 = p151gj.j.a(r11)
            if (r13 == 0) goto L122
            zi.l$a r11 = new zi.l$a
            ui.f r12 = p425ui.f.f76983d
            java.util.List[] r13 = new java.util.List[r3]
            r11.<init>(r12, r13, r0)
            goto L29a
        L122:
            boolean r13 = r12 instanceof zi.i.g.c
            java.lang.String r5 = "getContainingDeclaration(...)"
            r6 = -1
            if (r13 == 0) goto L131
            r13 = r12
            zi.i$g$c r13 = (zi.i.g.c) r13
            boolean r13 = r13.f87559f
            if (r13 != 0) goto L131
            goto L15a
        L131:
            boolean r13 = r12 instanceof zi.i.g.d
            if (r13 == 0) goto L136
            goto L15a
        L136:
            boolean r13 = r11 instanceof Ei.InterfaceC1077j
            if (r13 == 0) goto L141
            boolean r13 = r12 instanceof p523zi.g
            if (r13 == 0) goto L13f
            goto L15a
        L13f:
            r6 = r3
            goto L15a
        L141:
            Ei.X r13 = r11.L()
            if (r13 == 0) goto L13f
            boolean r13 = r12 instanceof p523zi.g
            if (r13 != 0) goto L13f
            Ei.k r13 = r11.d()
            kotlin.jvm.internal.l.f(r13, r5)
            boolean r13 = p151gj.j.f(r13)
            if (r13 == 0) goto L159
            goto L13f
        L159:
            r6 = r4
        L15a:
            boolean r13 = r12 instanceof zi.i.g.d
            if (r13 == 0) goto L166
            r13 = r12
            zi.i$g$d r13 = (zi.i.g.d) r13
            java.lang.Object[] r13 = r13.f87561f
            int r13 = r13.length
            int r13 = -r13
            goto L167
        L166:
            r13 = r6
        L167:
            java.lang.reflect.Member r12 = r12.a()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            Ei.X r8 = r11.O()
            if (r8 == 0) goto L17b
            uj.z r8 = r8.getType()
            goto L17c
        L17b:
            r8 = r2
        L17c:
            if (r8 == 0) goto L183
            r7.add(r8)
            goto L1f1
        L183:
            boolean r8 = r11 instanceof Ei.InterfaceC1077j
            if (r8 == 0) goto L1ac
            r12 = r11
            Ei.j r12 = (Ei.InterfaceC1077j) r12
            Ei.e r12 = r12.b0()
            java.lang.String r5 = "getConstructedClass(...)"
            kotlin.jvm.internal.l.f(r12, r5)
            boolean r5 = r12.A()
            if (r5 == 0) goto L1f1
            Ei.k r12 = r12.d()
            java.lang.String r5 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r12, r5)
            Ei.e r12 = (Ei.InterfaceC1072e) r12
            uj.H r12 = r12.m()
            r7.add(r12)
            goto L1f1
        L1ac:
            Ei.k r8 = r11.d()
            kotlin.jvm.internal.l.f(r8, r5)
            boolean r5 = r8 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L1f1
            Ei.e r8 = (Ei.InterfaceC1072e) r8
            boolean r5 = p151gj.j.f(r8)
            if (r5 == 0) goto L1f1
            if (r12 == 0) goto L1d6
            java.lang.Class r12 = r12.getDeclaringClass()
            if (r12 != 0) goto L1c9
            r12 = r3
            goto L1d2
        L1c9:
            vi.d r12 = p287ni.a.k(r12)
            boolean r12 = r12.q()
            r12 = r12 ^ r4
        L1d2:
            if (r12 != r4) goto L1d6
            r12 = r4
            goto L1d7
        L1d6:
            r12 = r3
        L1d7:
            if (r12 == 0) goto L1ea
            uj.H r12 = r8.m()
            java.lang.String r5 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r12, r5)
            uj.o0 r12 = D1.c.t(r12)
            r7.add(r12)
            goto L1f1
        L1ea:
            uj.H r12 = r8.m()
            r7.add(r12)
        L1f1:
            java.util.List r12 = r11.g()
            kotlin.jvm.internal.l.f(r12, r1)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r12 = r12.iterator()
        L1fe:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L212
            java.lang.Object r1 = r12.next()
            Ei.n0 r1 = (Ei.n0) r1
            uj.z r1 = r1.getType()
            r7.add(r1)
            goto L1fe
        L212:
            java.util.Iterator r12 = r7.iterator()
            r1 = r3
        L217:
            boolean r5 = r12.hasNext()
            if (r5 == 0) goto L235
            java.lang.Object r5 = r12.next()
            uj.z r5 = (p426uj.AbstractC6333z) r5
            uj.H r5 = p426uj.i0.a(r5)
            java.util.ArrayList r5 = Fd.d.i(r5)
            if (r5 == 0) goto L232
            int r5 = r5.size()
            goto L233
        L232:
            r5 = r4
        L233:
            int r1 = r1 + r5
            goto L217
        L235:
            boolean r12 = r10.f87567a
            if (r12 == 0) goto L23f
            int r12 = r1 + 31
            int r12 = r12 / 32
            int r12 = r12 + r4
            goto L240
        L23f:
            r12 = r3
        L240:
            boolean r5 = r11.isSuspend()
            int r5 = r5 + r12
            int r1 = r1 + r13
            int r1 = r1 + r5
            boolean r12 = r10.f87567a
            int r13 = Gj.r.f(r10)
            if (r13 != r1) goto L321
            int r12 = java.lang.Math.max(r6, r3)
            int r13 = r7.size()
            int r13 = r13 + r6
            ui.f r12 = p425ui.j.n(r12, r13)
            java.util.List[] r13 = new java.util.List[r1]
            r5 = r3
        L25f:
            if (r5 >= r1) goto L295
            int r8 = r12.f76976a
            int r9 = r12.f76977b
            if (r5 > r9) goto L26b
            if (r8 > r5) goto L26b
            r8 = r4
            goto L26c
        L26b:
            r8 = r3
        L26c:
            if (r8 == 0) goto L28f
            int r8 = r5 - r6
            java.lang.Object r8 = r7.get(r8)
            uj.z r8 = (p426uj.AbstractC6333z) r8
            uj.H r8 = p426uj.i0.a(r8)
            java.util.ArrayList r9 = Fd.d.i(r8)
            if (r9 != 0) goto L290
            java.lang.Class r8 = Fd.d.q(r8)
            if (r8 == 0) goto L28f
            java.lang.reflect.Method r8 = Fd.d.h(r8, r11)
            java.util.List r9 = Bd.c.l(r8)
            goto L290
        L28f:
            r9 = r2
        L290:
            r13[r5] = r9
            int r5 = r5 + 1
            goto L25f
        L295:
            zi.l$a r11 = new zi.l$a
            r11.<init>(r12, r13, r0)
        L29a:
            r10.f87570d = r11
            ci.b r12 = Bd.c.i()
            zi.h<M extends java.lang.reflect.Member> r13 = r10.f87568b
            boolean r0 = r13 instanceof zi.i.g.d
            if (r0 == 0) goto L2ac
            zi.i$g$d r13 = (zi.i.g.d) r13
            java.lang.Object[] r13 = r13.f87561f
            int r13 = r13.length
            goto L2b3
        L2ac:
            boolean r13 = r13 instanceof zi.i.g.c
            if (r13 == 0) goto L2b2
            r13 = r4
            goto L2b3
        L2b2:
            r13 = r3
        L2b3:
            if (r13 <= 0) goto L2bc
            ui.f r0 = p425ui.j.n(r3, r13)
            r12.add(r0)
        L2bc:
            java.util.List<java.lang.reflect.Method>[] r11 = r11.f87574b
            int r0 = r11.length
            r1 = r3
        L2c0:
            if (r1 >= r0) goto L2d8
            r2 = r11[r1]
            if (r2 == 0) goto L2cb
            int r2 = r2.size()
            goto L2cc
        L2cb:
            r2 = r4
        L2cc:
            int r2 = r2 + r13
            ui.f r13 = p425ui.j.n(r13, r2)
            r12.add(r13)
            int r1 = r1 + 1
            r13 = r2
            goto L2c0
        L2d8:
            ci.b r11 = Bd.c.d(r12)
            ui.f[] r12 = new p425ui.f[r3]
            java.lang.Object[] r11 = r11.toArray(r12)
            ui.f[] r11 = (p425ui.f[]) r11
            r10.f87571e = r11
            zi.l$a r11 = r10.f87570d
            ui.f r11 = r11.f87573a
            boolean r12 = r11 instanceof java.util.Collection
            if (r12 == 0) goto L2f8
            r12 = r11
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L2f8
            goto L31e
        L2f8:
            java.util.Iterator r11 = r11.iterator()
        L2fc:
            r12 = r11
            ui.e r12 = (p425ui.e) r12
            boolean r12 = r12.f76981c
            if (r12 == 0) goto L31e
            r12 = r11
            bi.D r12 = (p042bi.D) r12
            int r12 = r12.a()
            zi.l$a r13 = r10.f87570d
            java.util.List<java.lang.reflect.Method>[] r13 = r13.f87574b
            r12 = r13[r12]
            if (r12 != 0) goto L314
        L312:
            r12 = r3
            goto L31b
        L314:
            int r12 = r12.size()
            if (r12 <= r4) goto L312
            r12 = r4
        L31b:
            if (r12 == 0) goto L2fc
            r3 = r4
        L31e:
            r10.f87572f = r3
            return
        L321:
            yi.h0 r13 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Inconsistent number of parameters in the descriptor and Java reflection object: "
            r0.<init>(r2)
            int r2 = Gj.r.f(r10)
            r0.append(r2)
            java.lang.String r2 = " != "
            r0.append(r2)
            r0.append(r1)
            java.lang.String r1 = "\nCalling: "
            r0.append(r1)
            r0.append(r11)
            java.lang.String r11 = "\nParameter types: "
            r0.append(r11)
            zi.h<M extends java.lang.reflect.Member> r10 = r10.f87568b
            java.util.List r10 = r10.b()
            r0.append(r10)
            java.lang.String r10 = ")\nDefault: "
            r0.append(r10)
            r0.append(r12)
            java.lang.String r10 = r0.toString()
            r13.<init>(r10)
            throw r13
    }

    @Override // p523zi.h
    public final M a() {
            r0 = this;
            M extends java.lang.reflect.Member r0 = r0.f87569c
            return r0
    }

    @Override // p523zi.h
    public final java.util.List<java.lang.reflect.Type> b() {
            r0 = this;
            zi.h<M extends java.lang.reflect.Member> r0 = r0.f87568b
            java.util.List r0 = r0.b()
            return r0
    }

    @Override // p523zi.h
    public final boolean c() {
            r0 = this;
            zi.h<M extends java.lang.reflect.Member> r0 = r0.f87568b
            boolean r0 = r0 instanceof zi.i.g.a
            return r0
    }

    @Override // p523zi.h
    public final java.lang.Object call(java.lang.Object[] r14) {
            r13 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.l.g(r14, r0)
            zi.l$a r0 = r13.f87570d
            ui.f r1 = r0.f87573a
            java.util.List<java.lang.reflect.Method>[] r2 = r0.f87574b
            boolean r3 = r1.isEmpty()
            r4 = 0
            if (r3 == 0) goto L14
            goto Lbe
        L14:
            boolean r3 = r13.f87572f
            java.lang.String r5 = "getReturnType(...)"
            r6 = 0
            int r7 = r1.f76977b
            int r1 = r1.f76976a
            if (r3 == 0) goto L86
            int r3 = r14.length
            ci.b r8 = new ci.b
            r8.<init>(r3)
            r3 = r6
        L26:
            if (r3 >= r1) goto L30
            r9 = r14[r3]
            r8.add(r9)
            int r3 = r3 + 1
            goto L26
        L30:
            if (r1 > r7) goto L6a
        L32:
            r3 = r2[r1]
            r9 = r14[r1]
            if (r3 == 0) goto L62
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L3e:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto L65
            java.lang.Object r10 = r3.next()
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10
            if (r9 == 0) goto L53
            java.lang.Object[] r11 = new java.lang.Object[r6]
            java.lang.Object r10 = r10.invoke(r9, r11)
            goto L5e
        L53:
            java.lang.Class r10 = r10.getReturnType()
            kotlin.jvm.internal.l.f(r10, r5)
            java.lang.Object r10 = p503yi.p0.e(r10)
        L5e:
            r8.add(r10)
            goto L3e
        L62:
            r8.add(r9)
        L65:
            if (r1 == r7) goto L6a
            int r1 = r1 + 1
            goto L32
        L6a:
            int r7 = r7 + 1
            int r1 = r14.length
            int r1 = r1 + (-1)
            if (r7 > r1) goto L7b
        L71:
            r2 = r14[r7]
            r8.add(r2)
            if (r7 == r1) goto L7b
            int r7 = r7 + 1
            goto L71
        L7b:
            ci.b r14 = Bd.c.d(r8)
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.Object[] r14 = r14.toArray(r1)
            goto Lbe
        L86:
            int r3 = r14.length
            java.lang.Object[] r8 = new java.lang.Object[r3]
            r9 = r6
        L8a:
            if (r9 >= r3) goto Lbd
            if (r9 > r7) goto Lb6
            if (r1 > r9) goto Lb6
            r10 = r2[r9]
            if (r10 == 0) goto L9b
            java.lang.Object r10 = p042bi.v.z0(r10)
            java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10
            goto L9c
        L9b:
            r10 = r4
        L9c:
            r11 = r14[r9]
            if (r10 != 0) goto La1
            goto Lb8
        La1:
            if (r11 == 0) goto Laa
            java.lang.Object[] r12 = new java.lang.Object[r6]
            java.lang.Object r11 = r10.invoke(r11, r12)
            goto Lb8
        Laa:
            java.lang.Class r10 = r10.getReturnType()
            kotlin.jvm.internal.l.f(r10, r5)
            java.lang.Object r11 = p503yi.p0.e(r10)
            goto Lb8
        Lb6:
            r11 = r14[r9]
        Lb8:
            r8[r9] = r11
            int r9 = r9 + 1
            goto L8a
        Lbd:
            r14 = r8
        Lbe:
            zi.h<M extends java.lang.reflect.Member> r13 = r13.f87568b
            java.lang.Object r13 = r13.call(r14)
            fi.a r14 = p129fi.a.COROUTINE_SUSPENDED
            if (r13 != r14) goto Lc9
            goto Ld9
        Lc9:
            java.lang.reflect.Method r14 = r0.f87575c
            if (r14 == 0) goto Ld9
            java.lang.Object[] r0 = new java.lang.Object[]{r13}
            java.lang.Object r14 = r14.invoke(r4, r0)
            if (r14 != 0) goto Ld8
            goto Ld9
        Ld8:
            return r14
        Ld9:
            return r13
    }

    public final p425ui.f d(int r3) {
            r2 = this;
            ui.f[] r2 = r2.f87571e
            if (r3 < 0) goto La
            int r0 = r2.length
            if (r3 >= r0) goto La
            r2 = r2[r3]
            return r2
        La:
            int r0 = r2.length
            r1 = 1
            if (r0 != 0) goto L14
            ui.f r2 = new ui.f
            r2.<init>(r3, r3, r1)
            return r2
        L14:
            int r0 = r2.length
            int r3 = r3 - r0
            java.lang.Object r2 = p042bi.n.c0(r2)
            ui.f r2 = (p425ui.f) r2
            int r2 = r2.f76977b
            int r2 = r2 + r1
            int r2 = r2 + r3
            ui.f r3 = new ui.f
            r3.<init>(r2, r2, r1)
            return r3
    }

    @Override // p523zi.h
    public final java.lang.reflect.Type getReturnType() {
            r0 = this;
            zi.h<M extends java.lang.reflect.Member> r0 = r0.f87568b
            java.lang.reflect.Type r0 = r0.getReturnType()
            return r0
    }
}
