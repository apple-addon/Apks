package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Eg.c, Re.Q {
    public static final java.lang.Object c(O.e1 r5, float r6, I.E r7, p150gi.c r8) {
            boolean r0 = r8 instanceof O.I0
            if (r0 == 0) goto L13
            r0 = r8
            O.I0 r0 = (O.I0) r0
            int r1 = r0.f13763c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13763c = r1
            goto L18
        L13:
            O.I0 r0 = new O.I0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f13762b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13763c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.jvm.internal.C r5 = r0.f13761a
            p020ai.r.b(r8)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r8)
            kotlin.jvm.internal.C r8 = new kotlin.jvm.internal.C
            r8.<init>()
            O.K0 r2 = new O.K0
            r4 = 0
            r2.<init>(r6, r7, r8, r4)
            r0.f13761a = r8
            r0.f13763c = r3
            K.O0 r6 = K.O0.Default
            java.lang.Object r5 = r5.a(r6, r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = r8
        L4d:
            float r5 = r5.f62966a
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
    }

    public static final p426uj.f0 d(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.f0 r0 = new uj.f0
            r0.<init>(r1)
            return r0
    }

    public static Qi.i e(Qi.i r3, Ei.InterfaceC1074g r4, Ui.g r5, int r6) {
            r6 = r6 & 2
            if (r6 == 0) goto L5
            r5 = 0
        L5:
            java.lang.String r6 = "<this>"
            kotlin.jvm.internal.l.g(r3, r6)
            ai.m r6 = p020ai.m.NONE
            Qi.a r0 = new Qi.a
            r0.<init>(r3, r4)
            ai.k r6 = p020ai.l.a(r6, r0)
            Qi.c r0 = r3.f15907a
            if (r5 == 0) goto L20
            Qi.j r1 = new Qi.j
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            goto L22
        L20:
            Qi.k r1 = r3.f15908b
        L22:
            Qi.i r3 = new Qi.i
            r3.<init>(r0, r1, r6)
            return r3
    }

    public static final boolean f(p426uj.AbstractC6333z r5, p426uj.Y r6, java.util.Set r7) {
            uj.Y r0 = r5.n0()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r6)
            if (r0 == 0) goto Lc
            goto L85
        Lc:
            uj.Y r0 = r5.n0()
            Ei.h r0 = r0.d()
            boolean r1 = r0 instanceof Ei.InterfaceC1076i
            r2 = 0
            if (r1 == 0) goto L1c
            Ei.i r0 = (Ei.InterfaceC1076i) r0
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 == 0) goto L24
            java.util.List r0 = r0.n()
            goto L25
        L24:
            r0 = r2
        L25:
            java.util.List r5 = r5.y()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            bi.B r5 = p042bi.v.T0(r5)
            boolean r1 = r5 instanceof java.util.Collection
            r3 = 0
            if (r1 == 0) goto L3e
            r1 = r5
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L3e
            goto L87
        L3e:
            java.util.Iterator r5 = r5.iterator()
        L42:
            r1 = r5
            bi.C r1 = (p042bi.C) r1
            java.util.Iterator<T> r4 = r1.f36212a
            boolean r4 = r4.hasNext()
            if (r4 == 0) goto L87
            java.lang.Object r1 = r1.next()
            bi.A r1 = (p042bi.A) r1
            int r4 = r1.f36208a
            T r1 = r1.f36209b
            uj.d0 r1 = (p426uj.d0) r1
            if (r0 == 0) goto L62
            java.lang.Object r4 = p042bi.v.e0(r4, r0)
            Ei.g0 r4 = (Ei.g0) r4
            goto L63
        L62:
            r4 = r2
        L63:
            if (r4 == 0) goto L6e
            if (r7 == 0) goto L6e
            boolean r4 = r7.contains(r4)
            if (r4 == 0) goto L6e
            goto L74
        L6e:
            boolean r4 = r1.b()
            if (r4 == 0) goto L76
        L74:
            r1 = r3
            goto L83
        L76:
            uj.z r1 = r1.getType()
            java.lang.String r4 = "getType(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            boolean r1 = f(r1, r6, r7)
        L83:
            if (r1 == 0) goto L42
        L85:
            r5 = 1
            return r5
        L87:
            return r3
    }

    public static final Qi.i g(Qi.i r3, Fi.g r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "additionalAnnotations"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L11
            return r3
        L11:
            Qi.i r0 = new Qi.i
            ai.m r1 = p020ai.m.NONE
            Qi.b r2 = new Qi.b
            r2.<init>(r3, r4)
            ai.k r4 = p020ai.l.a(r1, r2)
            Qi.c r1 = r3.f15907a
            Qi.k r3 = r3.f15908b
            r0.<init>(r1, r3, r4)
            return r0
    }

    public static final p426uj.f0 h(p426uj.AbstractC6333z r1, p426uj.p0 r2, Ei.g0 r3) {
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "projectionKind"
            kotlin.jvm.internal.l.g(r2, r0)
            uj.f0 r0 = new uj.f0
            if (r3 == 0) goto L13
            uj.p0 r3 = r3.B()
            goto L14
        L13:
            r3 = 0
        L14:
            if (r3 != r2) goto L18
            uj.p0 r2 = p426uj.p0.INVARIANT
        L18:
            r0.<init>(r1, r2)
            return r0
    }

    public static final void i(wk.l r3, wk.z r4) {
            java.util.List r4 = r3.d(r4)     // Catch: java.io.FileNotFoundException -> L2f
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        L9:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r4.next()
            wk.z r1 = (wk.z) r1
            wk.k r2 = r3.e(r1)     // Catch: java.io.IOException -> L21
            boolean r2 = r2.f82427b     // Catch: java.io.IOException -> L21
            if (r2 == 0) goto L23
            i(r3, r1)     // Catch: java.io.IOException -> L21
            goto L23
        L21:
            r1 = move-exception
            goto L27
        L23:
            r3.a(r1)     // Catch: java.io.IOException -> L21
            goto L9
        L27:
            if (r0 != 0) goto L9
            r0 = r1
            goto L9
        L2b:
            if (r0 != 0) goto L2e
            goto L2f
        L2e:
            throw r0
        L2f:
            return
    }

    public static boolean j(java.lang.Class r1, java.lang.reflect.Method r2) {
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Class r2 = r2.getReturnType()
            boolean r1 = r2.equals(r1)
            return r1
    }

    public static boolean k(java.lang.reflect.Method r1, p445vi.d r2) {
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Class r2 = p287ni.a.h(r2)
            boolean r1 = j(r2, r1)
            return r1
    }

    public static final void l(p426uj.AbstractC6333z r6, p426uj.H r7, java.util.LinkedHashSet r8, java.util.Set r9) {
            uj.Y r0 = r6.n0()
            Ei.h r0 = r0.d()
            boolean r1 = r0 instanceof Ei.g0
            if (r1 == 0) goto L3b
            uj.Y r6 = r6.n0()
            uj.Y r1 = r7.n0()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r1)
            if (r6 != 0) goto L1e
            r8.add(r0)
            return
        L1e:
            Ei.g0 r0 = (Ei.g0) r0
            java.util.List r6 = r0.getUpperBounds()
            java.util.Iterator r6 = r6.iterator()
        L28:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r6.next()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            kotlin.jvm.internal.l.d(r0)
            l(r0, r7, r8, r9)
            goto L28
        L3b:
            uj.Y r0 = r6.n0()
            Ei.h r0 = r0.d()
            boolean r1 = r0 instanceof Ei.InterfaceC1076i
            r2 = 0
            if (r1 == 0) goto L4b
            Ei.i r0 = (Ei.InterfaceC1076i) r0
            goto L4c
        L4b:
            r0 = r2
        L4c:
            if (r0 == 0) goto L53
            java.util.List r0 = r0.n()
            goto L54
        L53:
            r0 = r2
        L54:
            java.util.List r6 = r6.y()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r1 = 0
        L5f:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto Lbc
            int r3 = r1 + 1
            java.lang.Object r4 = r6.next()
            uj.d0 r4 = (p426uj.d0) r4
            if (r0 == 0) goto L76
            java.lang.Object r1 = p042bi.v.e0(r1, r0)
            Ei.g0 r1 = (Ei.g0) r1
            goto L77
        L76:
            r1 = r2
        L77:
            if (r1 == 0) goto L82
            if (r9 == 0) goto L82
            boolean r1 = r9.contains(r1)
            if (r1 == 0) goto L82
            goto Lba
        L82:
            boolean r1 = r4.b()
            if (r1 == 0) goto L89
            goto Lba
        L89:
            uj.z r1 = r4.getType()
            uj.Y r1 = r1.n0()
            Ei.h r1 = r1.d()
            boolean r1 = p042bi.v.T(r8, r1)
            if (r1 != 0) goto Lba
            uj.z r1 = r4.getType()
            uj.Y r1 = r1.n0()
            uj.Y r5 = r7.n0()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r5)
            if (r1 == 0) goto Lae
            goto Lba
        Lae:
            uj.z r1 = r4.getType()
            java.lang.String r4 = "getType(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            l(r1, r7, r8, r9)
        Lba:
            r1 = r3
            goto L5f
        Lbc:
            return
    }

    public static final Bi.m m(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.Y r1 = r1.n0()
            Bi.m r1 = r1.j()
            java.lang.String r0 = "getBuiltIns(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final p426uj.AbstractC6333z n(Ei.g0 r6) {
            java.util.List r0 = r6.getUpperBounds()
            java.lang.String r1 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            r0.isEmpty()
            java.util.List r0 = r6.getUpperBounds()
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L1b:
            boolean r2 = r0.hasNext()
            r3 = 0
            if (r2 == 0) goto L4c
            java.lang.Object r2 = r0.next()
            r4 = r2
            uj.z r4 = (p426uj.AbstractC6333z) r4
            uj.Y r4 = r4.n0()
            Ei.h r4 = r4.d()
            boolean r5 = r4 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L38
            r3 = r4
            Ei.e r3 = (Ei.InterfaceC1072e) r3
        L38:
            if (r3 != 0) goto L3b
            goto L1b
        L3b:
            Ei.f r4 = r3.getKind()
            Ei.f r5 = Ei.EnumC1073f.INTERFACE
            if (r4 == r5) goto L1b
            Ei.f r3 = r3.getKind()
            Ei.f r4 = Ei.EnumC1073f.ANNOTATION_CLASS
            if (r3 == r4) goto L1b
            r3 = r2
        L4c:
            uj.z r3 = (p426uj.AbstractC6333z) r3
            if (r3 != 0) goto L63
            java.util.List r6 = r6.getUpperBounds()
            kotlin.jvm.internal.l.f(r6, r1)
            java.lang.Object r6 = p042bi.v.b0(r6)
            java.lang.String r0 = "first(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            uj.z r6 = (p426uj.AbstractC6333z) r6
            return r6
        L63:
            return r3
    }

    public static final boolean o(p507z1.C7015c r6) {
            java.lang.String r0 = r6.f86347b
            int r0 = r0.length()
            r1 = 0
            java.util.List<z1.c$d<? extends z1.c$a>> r6 = r6.f86346a
            if (r6 == 0) goto L30
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = r1
        L13:
            if (r3 >= r2) goto L30
            java.lang.Object r4 = r6.get(r3)
            z1.c$d r4 = (p507z1.C7015c.d) r4
            T r5 = r4.f86357a
            boolean r5 = r5 instanceof p507z1.AbstractC7027o
            if (r5 == 0) goto L2d
            int r5 = r4.f86358b
            int r4 = r4.f86359c
            boolean r4 = p507z1.C7017e.b(r1, r0, r5, r4)
            if (r4 == 0) goto L2d
            r6 = 1
            return r6
        L2d:
            int r3 = r3 + 1
            goto L13
        L30:
            return r1
    }

    public static final boolean p(Ei.g0 r3, p426uj.Y r4, java.util.Set r5) {
            java.lang.String r0 = "typeParameter"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.List r0 = r3.getUpperBounds()
            java.lang.String r1 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L1e
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L1e
            goto L4d
        L1e:
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4d
            java.lang.Object r1 = r0.next()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            kotlin.jvm.internal.l.d(r1)
            uj.H r2 = r3.m()
            uj.Y r2 = r2.n0()
            boolean r2 = f(r1, r2, r5)
            if (r2 == 0) goto L22
            if (r4 == 0) goto L4b
            uj.Y r1 = r1.n0()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r4)
            if (r1 == 0) goto L22
        L4b:
            r3 = 1
            return r3
        L4d:
            r3 = 0
            return r3
    }

    public static /* synthetic */ boolean q(Ei.g0 r1, p426uj.Y r2, int r3) {
            r3 = r3 & 2
            r0 = 0
            if (r3 == 0) goto L6
            r2 = r0
        L6:
            boolean r1 = p(r1, r2, r0)
            return r1
    }

    public static final boolean r(p426uj.AbstractC6333z r1, p426uj.AbstractC6333z r2) {
            java.lang.String r0 = "superType"
            kotlin.jvm.internal.l.g(r2, r0)
            vj.o r0 = vj.d.f77903a
            boolean r1 = r0.d(r1, r2)
            return r1
    }

    public static final kotlin.jvm.internal.C5258b s(java.lang.Object[] r1) {
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r1, r0)
            kotlin.jvm.internal.b r0 = new kotlin.jvm.internal.b
            r0.<init>(r1)
            return r0
    }

    public static final p426uj.o0 t(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 1
            uj.o0 r1 = p426uj.m0.g(r1, r0)
            java.lang.String r0 = "makeNullable(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final p426uj.AbstractC6333z u(p426uj.AbstractC6333z r1, Fi.g r2) {
            Fi.g r0 = r1.getAnnotations()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L11
            return r1
        L11:
            uj.o0 r0 = r1.K0()
            uj.W r1 = r1.U()
            uj.W r1 = Gj.p.h(r1, r2)
            uj.o0 r1 = r0.N0(r1)
            return r1
    }

    public static final p426uj.o0 v(p426uj.AbstractC6333z r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r10, r0)
            uj.o0 r10 = r10.K0()
            boolean r0 = r10 instanceof p426uj.AbstractC6327t
            r1 = 2
            r2 = 10
            java.lang.String r3 = "getParameters(...)"
            r4 = 0
            if (r0 == 0) goto Lb7
            r0 = r10
            uj.t r0 = (p426uj.AbstractC6327t) r0
            uj.H r5 = r0.f77077b
            uj.Y r6 = r5.n0()
            java.util.List r6 = r6.getParameters()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L64
            uj.Y r6 = r5.n0()
            Ei.h r6 = r6.d()
            if (r6 != 0) goto L31
            goto L64
        L31:
            uj.Y r6 = r5.n0()
            java.util.List r6 = r6.getParameters()
            kotlin.jvm.internal.l.f(r6, r3)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = p042bi.p.A(r6, r2)
            r7.<init>(r8)
            java.util.Iterator r6 = r6.iterator()
        L4b:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L60
            java.lang.Object r8 = r6.next()
            Ei.g0 r8 = (Ei.g0) r8
            uj.O r9 = new uj.O
            r9.<init>(r8)
            r7.add(r9)
            goto L4b
        L60:
            uj.H r5 = p426uj.i0.d(r5, r7, r4, r1)
        L64:
            uj.H r0 = r0.f77078c
            uj.Y r6 = r0.n0()
            java.util.List r6 = r6.getParameters()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto Lb2
            uj.Y r6 = r0.n0()
            Ei.h r6 = r6.d()
            if (r6 != 0) goto L7f
            goto Lb2
        L7f:
            uj.Y r6 = r0.n0()
            java.util.List r6 = r6.getParameters()
            kotlin.jvm.internal.l.f(r6, r3)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r3 = new java.util.ArrayList
            int r2 = p042bi.p.A(r6, r2)
            r3.<init>(r2)
            java.util.Iterator r2 = r6.iterator()
        L99:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto Lae
            java.lang.Object r6 = r2.next()
            Ei.g0 r6 = (Ei.g0) r6
            uj.O r7 = new uj.O
            r7.<init>(r6)
            r3.add(r7)
            goto L99
        Lae:
            uj.H r0 = p426uj.i0.d(r0, r3, r4, r1)
        Lb2:
            uj.o0 r0 = p426uj.C.a(r5, r0)
            goto L10a
        Lb7:
            boolean r0 = r10 instanceof p426uj.H
            if (r0 == 0) goto L10f
            r0 = r10
            uj.H r0 = (p426uj.H) r0
            uj.Y r5 = r0.n0()
            java.util.List r5 = r5.getParameters()
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L10a
            uj.Y r5 = r0.n0()
            Ei.h r5 = r5.d()
            if (r5 != 0) goto Ld7
            goto L10a
        Ld7:
            uj.Y r5 = r0.n0()
            java.util.List r5 = r5.getParameters()
            kotlin.jvm.internal.l.f(r5, r3)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r3 = new java.util.ArrayList
            int r2 = p042bi.p.A(r5, r2)
            r3.<init>(r2)
            java.util.Iterator r2 = r5.iterator()
        Lf1:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L106
            java.lang.Object r5 = r2.next()
            Ei.g0 r5 = (Ei.g0) r5
            uj.O r6 = new uj.O
            r6.<init>(r5)
            r3.add(r6)
            goto Lf1
        L106:
            uj.H r0 = p426uj.i0.d(r0, r3, r4, r1)
        L10a:
            uj.o0 r10 = P0.o.m(r0, r10)
            return r10
        L10f:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
    }

    public static final java.lang.Object w(O.e1 r5, float r6, p150gi.c r7) {
            boolean r0 = r7 instanceof O.L0
            if (r0 == 0) goto L13
            r0 = r7
            O.L0 r0 = (O.L0) r0
            int r1 = r0.f13793c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13793c = r1
            goto L18
        L13:
            O.L0 r0 = new O.L0
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f13792b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13793c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.jvm.internal.C r5 = r0.f13791a
            p020ai.r.b(r7)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r7)
            kotlin.jvm.internal.C r7 = new kotlin.jvm.internal.C
            r7.<init>()
            O.M0 r2 = new O.M0
            r4 = 0
            r2.<init>(r7, r6, r4)
            r0.f13791a = r7
            r0.f13793c = r3
            K.O0 r6 = K.O0.Default
            java.lang.Object r5 = r5.a(r6, r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = r7
        L4d:
            float r5 = r5.f62966a
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
    }

    public static final boolean x(java.lang.String r1, p308oi.a r2) {
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.Object r1 = r2.invoke()     // Catch: java.lang.Throwable -> L10
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L10
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L10
            return r1
        L10:
            r1 = 0
            return r1
    }

    public static int y(int r4) {
            long r0 = (long) r4
            r2 = -862048943(0xffffffffcc9e2d51, double:NaN)
            long r0 = r0 * r2
            int r4 = (int) r0
            r0 = 15
            int r4 = java.lang.Integer.rotateLeft(r4, r0)
            long r0 = (long) r4
            r2 = 461845907(0x1b873593, double:2.281821963E-315)
            long r0 = r0 * r2
            int r4 = (int) r0
            return r4
    }

    public static int z(int r6) {
            r0 = 1
            r1 = 2
            r2 = 3
            int[] r1 = new int[]{r0, r1, r2}
            r3 = 0
        L8:
            if (r3 >= r2) goto L18
            r4 = r1[r3]
            int r5 = r4 + (-1)
            if (r4 == 0) goto L16
            if (r5 != r6) goto L13
            return r4
        L13:
            int r3 = r3 + 1
            goto L8
        L16:
            r6 = 0
            throw r6
        L18:
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.A()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // Eg.c
    public java.lang.StackTraceElement[] b(java.lang.StackTraceElement[] r3) {
            r2 = this;
            int r2 = r3.length
            r0 = 1024(0x400, float:1.435E-42)
            if (r2 > r0) goto L6
            return r3
        L6:
            java.lang.StackTraceElement[] r2 = new java.lang.StackTraceElement[r0]
            r0 = 0
            r1 = 512(0x200, float:7.17E-43)
            java.lang.System.arraycopy(r3, r0, r2, r0, r1)
            int r0 = r3.length
            int r0 = r0 - r1
            java.lang.System.arraycopy(r3, r0, r2, r1, r1)
            return r2
    }
}
