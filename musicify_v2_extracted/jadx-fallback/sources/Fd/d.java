package Fd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Rf.q, Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static V0.C2541g f4394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static V0.C2536b f4395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static X0.a f4396d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4397a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.f4397a = r1
            r0.<init>()
            return
    }

    public static /* synthetic */ void b(int r3) {
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            switch(r3) {
                case 1: goto L25;
                case 2: goto L20;
                case 3: goto L7;
                case 4: goto L25;
                case 5: goto L1b;
                case 6: goto L16;
                case 7: goto L20;
                case 8: goto L11;
                case 9: goto Lc;
                case 10: goto L1b;
                case 11: goto L16;
                default: goto L7;
            }
        L7:
            java.lang.String r2 = "a"
            r0[r1] = r2
            goto L29
        Lc:
            java.lang.String r2 = "typeProjection"
            r0[r1] = r2
            goto L29
        L11:
            java.lang.String r2 = "type"
            r0[r1] = r2
            goto L29
        L16:
            java.lang.String r2 = "supertype"
            r0[r1] = r2
            goto L29
        L1b:
            java.lang.String r2 = "subtype"
            r0[r1] = r2
            goto L29
        L20:
            java.lang.String r2 = "typeCheckingProcedure"
            r0[r1] = r2
            goto L29
        L25:
            java.lang.String r2 = "b"
            r0[r1] = r2
        L29:
            r1 = 1
            java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckerProcedureCallbacksImpl"
            r0[r1] = r2
            r1 = 2
            switch(r3) {
                case 3: goto L46;
                case 4: goto L46;
                case 5: goto L41;
                case 6: goto L41;
                case 7: goto L41;
                case 8: goto L3c;
                case 9: goto L3c;
                case 10: goto L37;
                case 11: goto L37;
                default: goto L32;
            }
        L32:
            java.lang.String r3 = "assertEqualTypes"
            r0[r1] = r3
            goto L4a
        L37:
            java.lang.String r3 = "noCorrespondingSupertype"
            r0[r1] = r3
            goto L4a
        L3c:
            java.lang.String r3 = "capture"
            r0[r1] = r3
            goto L4a
        L41:
            java.lang.String r3 = "assertSubtype"
            r0[r1] = r3
            goto L4a
        L46:
            java.lang.String r3 = "assertEqualTypeConstructors"
            r0[r1] = r3
        L4a:
            java.lang.String r3 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r3 = java.lang.String.format(r3, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r3)
            throw r0
    }

    public static final java.lang.Object c(java.lang.Object r1, Ei.InterfaceC1069b r2) {
            boolean r0 = r2 instanceof Ei.U
            if (r0 == 0) goto Le
            r0 = r2
            Ei.o0 r0 = (Ei.o0) r0
            boolean r0 = p151gj.j.e(r0)
            if (r0 == 0) goto Le
            goto L25
        Le:
            uj.z r0 = g(r2)
            if (r0 == 0) goto L25
            java.lang.Class r0 = q(r0)
            if (r0 == 0) goto L25
            java.lang.reflect.Method r2 = h(r0, r2)
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object r1 = r2.invoke(r1, r0)
        L25:
            return r1
    }

    public static final p523zi.h d(Ei.InterfaceC1088v r3, p523zi.h r4, boolean r5) {
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = p151gj.j.a(r3)
            if (r0 != 0) goto L97
            java.util.List r0 = r3.w0()
            java.lang.String r1 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            java.lang.String r2 = "getType(...)"
            if (r1 == 0) goto L26
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L26
            goto L44
        L26:
            java.util.Iterator r0 = r0.iterator()
        L2a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r0.next()
            Ei.X r1 = (Ei.X) r1
            uj.z r1 = r1.getType()
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r1 = p151gj.j.g(r1)
            if (r1 == 0) goto L2a
            goto L97
        L44:
            java.util.List r0 = r3.g()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L5d
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L5d
            goto L7b
        L5d:
            java.util.Iterator r0 = r0.iterator()
        L61:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7b
            java.lang.Object r1 = r0.next()
            Ei.n0 r1 = (Ei.n0) r1
            uj.z r1 = r1.getType()
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r1 = p151gj.j.g(r1)
            if (r1 == 0) goto L61
            goto L97
        L7b:
            uj.z r0 = r3.getReturnType()
            r1 = 1
            if (r0 == 0) goto L89
            boolean r0 = p151gj.j.c(r0)
            if (r0 != r1) goto L89
            goto L97
        L89:
            uj.z r0 = g(r3)
            if (r0 == 0) goto L96
            boolean r0 = p151gj.j.g(r0)
            if (r0 != r1) goto L96
            goto L97
        L96:
            return r4
        L97:
            zi.l r0 = new zi.l
            r0.<init>(r3, r4, r5)
            return r0
    }

    public static final java.lang.Object e(gk.r r1, p044bk.c r2, java.io.InputStream r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r2, r0)
            Hi.K r0 = new Hi.K
            r0.<init>(r3)
            java.lang.Object r1 = hk.G.a(r1, r2, r0)     // Catch: java.lang.Throwable -> L17
            r0.a()
            return r1
        L17:
            r1 = move-exception
            r0.a()
            throw r1
    }

    public static final Fj.i f(gk.r r5, java.io.InputStream r6, p044bk.c r7, gk.EnumC5004b r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.l.g(r8, r0)
            Hi.K r0 = new Hi.K
            r0.<init>(r6)
            r6 = 16384(0x4000, float:2.2959E-41)
            char[] r6 = new char[r6]
            hk.T r6 = R6.b.c(r5, r0, r6)
            int[] r0 = hk.C5043z.f59381a
            int r8 = r8.ordinal()
            r8 = r0[r8]
            r1 = 1
            r2 = 3
            r3 = 2
            if (r8 == r1) goto L7c
            r4 = 8
            if (r8 == r3) goto L44
            if (r8 != r2) goto L3e
            byte r8 = r6.w()
            if (r8 != r4) goto L3b
            r6.g(r4)
            gk.b r8 = gk.EnumC5004b.ARRAY_WRAPPED
            goto L7e
        L3b:
            gk.b r8 = gk.EnumC5004b.WHITESPACE_SEPARATED
            goto L7e
        L3e:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L44:
            byte r8 = r6.w()
            if (r8 != r4) goto L50
            r6.g(r4)
            gk.b r8 = gk.EnumC5004b.ARRAY_WRAPPED
            goto L7e
        L50:
            java.lang.String r5 = Re.C1906e.e(r4)
            int r7 = r6.f59330a
            int r8 = r7 + (-1)
            hk.f r0 = r6.f59305h
            int r1 = r0.f59349b
            if (r7 == r1) goto L6a
            if (r8 >= 0) goto L61
            goto L6a
        L61:
            char[] r7 = r0.f59348a
            char r7 = r7[r8]
            java.lang.String r7 = java.lang.String.valueOf(r7)
            goto L6c
        L6a:
            java.lang.String r7 = "EOF"
        L6c:
            java.lang.String r0 = "Expected "
            java.lang.String r1 = ", but had '"
            java.lang.String r2 = "' instead"
            java.lang.String r5 = J3.C1344j.e(r0, r5, r1, r7, r2)
            r7 = 4
            r0 = 0
            hk.AbstractC5019a.r(r6, r5, r8, r0, r7)
            throw r0
        L7c:
            gk.b r8 = gk.EnumC5004b.WHITESPACE_SEPARATED
        L7e:
            int r8 = r8.ordinal()
            r8 = r0[r8]
            if (r8 == r1) goto L9e
            if (r8 == r3) goto L98
            if (r8 == r2) goto L90
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L90:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "AbstractJsonLexer.determineFormat must be called beforehand."
            r5.<init>(r6)
            throw r5
        L98:
            hk.y r8 = new hk.y
            r8.<init>(r5, r6, r7)
            goto La3
        L9e:
            hk.A r8 = new hk.A
            r8.<init>(r5, r6, r7)
        La3:
            hk.F r5 = new hk.F
            r5.<init>(r8)
            Fj.i r5 = Fj.p.u(r5)
            return r5
    }

    public static final p426uj.AbstractC6333z g(Ei.InterfaceC1069b r3) {
            Ei.X r0 = r3.O()
            Ei.X r1 = r3.L()
            if (r0 == 0) goto Lf
            uj.z r3 = r0.getType()
            return r3
        Lf:
            r0 = 0
            if (r1 != 0) goto L13
            goto L2f
        L13:
            boolean r2 = r3 instanceof Ei.InterfaceC1077j
            if (r2 == 0) goto L1c
            uj.z r3 = r1.getType()
            return r3
        L1c:
            Ei.k r3 = r3.d()
            boolean r1 = r3 instanceof Ei.InterfaceC1072e
            if (r1 == 0) goto L27
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            goto L28
        L27:
            r3 = r0
        L28:
            if (r3 == 0) goto L2f
            uj.H r3 = r3.m()
            return r3
        L2f:
            return r0
    }

    public static final java.lang.reflect.Method h(java.lang.Class r3, Ei.InterfaceC1069b r4) {
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "unbox-impl"
            r1 = 0
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.NoSuchMethodException -> L12
            java.lang.reflect.Method r0 = r3.getDeclaredMethod(r0, r1)     // Catch: java.lang.NoSuchMethodException -> L12
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.NoSuchMethodException -> L12
            return r0
        L12:
            yi.h0 r0 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "No unbox method found in inline class: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " (calling "
            r1.append(r3)
            r1.append(r4)
            r3 = 41
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final java.util.ArrayList i(p426uj.H r6) {
            uj.H r0 = p426uj.i0.a(r6)
            java.util.ArrayList r0 = j(r0)
            if (r0 == 0) goto L72
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r3 = p042bi.p.A(r0, r2)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L37
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "unbox-impl-"
            r4.<init>(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r1.add(r3)
            goto L19
        L37:
            uj.Y r6 = r6.n0()
            Ei.h r6 = r6.d()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r6, r0)
            Ei.e r6 = (Ei.InterfaceC1072e) r6
            java.lang.Class r6 = p503yi.p0.k(r6)
            kotlin.jvm.internal.l.d(r6)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = p042bi.p.A(r1, r2)
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L5a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L71
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            r3 = 0
            java.lang.Class[] r3 = new java.lang.Class[r3]
            java.lang.reflect.Method r2 = r6.getDeclaredMethod(r2, r3)
            r0.add(r2)
            goto L5a
        L71:
            return r0
        L72:
            r6 = 0
            return r6
    }

    public static final java.util.ArrayList j(p426uj.H r7) {
            boolean r0 = p151gj.j.h(r7)
            r1 = 0
            if (r0 == 0) goto L95
            uj.Y r7 = r7.n0()
            Ei.h r7 = r7.d()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r7, r0)
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            int r0 = p232kj.d.f62951a
            Ei.l0 r7 = r7.T()
            boolean r0 = r7 instanceof Ei.E
            if (r0 == 0) goto L23
            r1 = r7
            Ei.E r1 = (Ei.E) r1
        L23:
            kotlin.jvm.internal.l.d(r1)
            java.util.ArrayList r7 = r1.f3399a
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L31:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L94
            java.lang.Object r1 = r7.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.component1()
            dj.f r2 = (p087dj.f) r2
            java.lang.Object r1 = r1.component2()
            uj.H r1 = (p426uj.H) r1
            java.util.ArrayList r1 = j(r1)
            if (r1 == 0) goto L86
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r1, r4)
            r3.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L5e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L8e
            java.lang.Object r4 = r1.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r2.g()
            r5.append(r6)
            r6 = 45
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.add(r4)
            goto L5e
        L86:
            java.lang.String r1 = r2.g()
            java.util.List r3 = Bd.c.l(r1)
        L8e:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            p042bi.s.D(r3, r0)
            goto L31
        L94:
            return r0
        L95:
            return r1
    }

    public static long k(java.lang.CharSequence r6) {
            if (r6 != 0) goto L5
            r0 = 0
            return r0
        L5:
            int r0 = r6.length()
            r1 = -3750763034362895579(0xcbf29ce484222325, double:-7.302176725335867E57)
            r3 = 0
        Lf:
            if (r3 >= r0) goto L20
            char r4 = r6.charAt(r3)
            long r4 = (long) r4
            long r1 = r1 ^ r4
            r4 = 1099511628211(0x100000001b3, double:5.43230922702E-312)
            long r1 = r1 * r4
            int r3 = r3 + 1
            goto Lf
        L20:
            return r1
    }

    public static final void l(p506z0.C6994q r1, p308oi.p r2) {
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>"
            kotlin.jvm.internal.l.e(r2, r0)
            r0 = 2
            kotlin.jvm.internal.J.d(r0, r2)
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.invoke(r1, r0)
            return
    }

    public static java.lang.String m(java.lang.String r3, java.lang.String r4) {
            int r0 = r3.length()
            int r1 = r4.length()
            int r0 = r0 - r1
            if (r0 < 0) goto L3f
            r1 = 1
            if (r0 > r1) goto L3f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r3.length()
            int r2 = r4.length()
            int r2 = r2 + r1
            r0.<init>(r2)
            r1 = 0
        L1d:
            int r2 = r3.length()
            if (r1 >= r2) goto L3a
            char r2 = r3.charAt(r1)
            r0.append(r2)
            int r2 = r4.length()
            if (r2 <= r1) goto L37
            char r2 = r4.charAt(r1)
            r0.append(r2)
        L37:
            int r1 = r1 + 1
            goto L1d
        L3a:
            java.lang.String r3 = r0.toString()
            return r3
        L3f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Invalid input received"
            r3.<init>(r4)
            throw r3
    }

    public static final int n(wk.F r4, int r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r5 = r5 + 1
            byte[][] r1 = r4.f82390e
            int r1 = r1.length
            int[] r4 = r4.f82391f
            kotlin.jvm.internal.l.g(r4, r0)
            int r1 = r1 + (-1)
            r0 = 0
        L12:
            if (r0 > r1) goto L24
            int r2 = r0 + r1
            int r2 = r2 >>> 1
            r3 = r4[r2]
            if (r3 >= r5) goto L1f
            int r0 = r2 + 1
            goto L12
        L1f:
            if (r3 <= r5) goto L27
            int r1 = r2 + (-1)
            goto L12
        L24:
            int r4 = -r0
            int r2 = r4 + (-1)
        L27:
            if (r2 < 0) goto L2a
            return r2
        L2a:
            int r4 = ~r2
            return r4
    }

    public static final java.lang.Class p(Ei.InterfaceC1078k r4) {
            boolean r0 = r4 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L3f
            boolean r0 = p151gj.j.b(r4)
            if (r0 == 0) goto L3f
            r0 = r4
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            java.lang.Class r1 = p503yi.p0.k(r0)
            if (r1 == 0) goto L14
            return r1
        L14:
            yi.h0 r1 = new yi.h0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Class object for the class "
            r2.<init>(r3)
            dj.f r0 = r0.getName()
            r2.append(r0)
            java.lang.String r0 = " cannot be found (classId="
            r2.append(r0)
            Ei.h r4 = (Ei.InterfaceC1075h) r4
            dj.b r4 = p232kj.d.f(r4)
            r2.append(r4)
            r4 = 41
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            throw r1
        L3f:
            r4 = 0
            return r4
    }

    public static final java.lang.Class q(p426uj.AbstractC6333z r2) {
            uj.Y r0 = r2.n0()
            Ei.h r0 = r0.d()
            java.lang.Class r0 = p(r0)
            if (r0 != 0) goto Lf
            goto L2a
        Lf:
            boolean r1 = p426uj.m0.e(r2)
            if (r1 != 0) goto L16
            goto L29
        L16:
            uj.H r2 = p151gj.j.i(r2)
            if (r2 != 0) goto L1d
            goto L2a
        L1d:
            boolean r1 = p426uj.m0.e(r2)
            if (r1 != 0) goto L2a
            boolean r2 = Bi.m.H(r2)
            if (r2 != 0) goto L2a
        L29:
            return r0
        L2a:
            r2 = 0
            return r2
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f4397a
            switch(r2) {
                case 3: goto L12;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.s5 r2 = com.google.android.gms.internal.measurement.C4690s5.f53879b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.r5 r2 = (com.google.android.gms.internal.measurement.InterfaceC4683r5) r2
            java.lang.String r2 = r2.d()
            return r2
        L12:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.n0()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }

    @Override // Rf.s
    public /* synthetic */ java.lang.Object o() {
            r1 = this;
            Rf.B r1 = new Rf.B
            java.lang.String r0 = "StandardIntegrity"
            r1.<init>(r0)
            return r1
    }
}
