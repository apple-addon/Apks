package Ei;

/* JADX INFO: renamed from: Ei.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1084q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ei.C1084q.d f3452a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ei.C1084q.e f3453b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ei.C1084q.f f3454c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ei.C1084q.g f3455d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ei.C1084q.h f3456e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ei.C1084q.i f3457f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ei.C1084q.j f3458g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ei.C1084q.k f3459h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Ei.C1084q.l f3460i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.Set<Ei.r> f3461j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.util.Map<Ei.r, java.lang.Integer> f3462k = null;
    public static final Ei.C1084q.h l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Ei.C1084q.a f3463m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Ei.C1084q.b f3464n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @java.lang.Deprecated
    public static final Ei.C1084q.c f3465o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Aj.o f3466p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final java.util.HashMap f3467q = null;

    /* JADX INFO: renamed from: Ei.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p309oj.f {
        @Override // p309oj.f
        public final p426uj.AbstractC6333z getType() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "This method should not be called"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: Ei.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements p309oj.f {
        @Override // p309oj.f
        public final p426uj.AbstractC6333z getType() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "This method should not be called"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: Ei.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements p309oj.f {
        @Override // p309oj.f
        public final p426uj.AbstractC6333z getType() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "This method should not be called"
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: Ei.q$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r2, Ei.InterfaceC1082o r3, Ei.InterfaceC1078k r4) {
                r1 = this;
                if (r4 == 0) goto L6e
                boolean r1 = p151gj.h.s(r3)
                if (r1 == 0) goto L15
                Ei.c0 r1 = p151gj.h.f(r4)
                Ei.c0$a r2 = Ei.c0.f3435a
                if (r1 == r2) goto L15
                boolean r1 = Ei.C1084q.d(r3, r4)
                return r1
            L15:
                boolean r1 = r3 instanceof Ei.InterfaceC1077j
                if (r1 == 0) goto L1f
                r1 = r3
                Ei.j r1 = (Ei.InterfaceC1077j) r1
                r1.d()
            L1f:
                if (r3 == 0) goto L33
                Ei.k r3 = r3.d()
                boolean r1 = r3 instanceof Ei.InterfaceC1072e
                if (r1 == 0) goto L2f
                boolean r1 = p151gj.h.l(r3)
                if (r1 == 0) goto L33
            L2f:
                boolean r1 = r3 instanceof Ei.I
                if (r1 == 0) goto L1f
            L33:
                if (r3 != 0) goto L36
                goto L6c
            L36:
                if (r4 == 0) goto L6c
                if (r3 != r4) goto L3b
                goto L65
            L3b:
                boolean r1 = r4 instanceof Ei.I
                if (r1 == 0) goto L67
                boolean r1 = r3 instanceof Ei.I
                if (r1 == 0) goto L6c
                r1 = r3
                Ei.I r1 = (Ei.I) r1
                dj.c r1 = r1.c()
                r2 = r4
                Ei.I r2 = (Ei.I) r2
                dj.c r2 = r2.c()
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L6c
                Ei.D r1 = p151gj.h.d(r4)
                Ei.D r2 = p151gj.h.d(r3)
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L6c
            L65:
                r1 = 1
                return r1
            L67:
                Ei.k r4 = r4.d()
                goto L36
            L6c:
                r1 = 0
                return r1
            L6e:
                r1 = 3
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r2 = 0
                r3 = 1
                r4 = 2
                java.lang.String r0 = "from"
                r1[r2] = r0
                java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1"
                r1[r3] = r2
                java.lang.String r2 = "isVisible"
                r1[r4] = r2
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r1 = java.lang.String.format(r2, r1)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>(r1)
                throw r2
        }
    }

    /* JADX INFO: renamed from: Ei.q$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r2, Ei.InterfaceC1082o r3, Ei.InterfaceC1078k r4) {
                r1 = this;
                r1 = 1
                if (r4 == 0) goto L36
                Ei.q$d r0 = Ei.C1084q.f3452a
                boolean r4 = r0.c(r2, r3, r4)
                if (r4 == 0) goto L34
                Ei.q$b r4 = Ei.C1084q.f3464n
                if (r2 != r4) goto L10
                return r1
            L10:
                Ei.q$a r4 = Ei.C1084q.f3463m
                if (r2 != r4) goto L15
                goto L34
            L15:
                java.lang.Class<Ei.e> r4 = Ei.InterfaceC1072e.class
                Ei.k r1 = p151gj.h.i(r3, r4, r1)
                if (r1 == 0) goto L34
                boolean r3 = r2 instanceof p309oj.h
                if (r3 == 0) goto L34
                oj.h r2 = (p309oj.h) r2
                Ei.e r2 = r2.r()
                Ei.e r2 = r2.a()
                Ei.k r1 = r1.a()
                boolean r1 = r2.equals(r1)
                return r1
            L34:
                r1 = 0
                return r1
            L36:
                r1 = 3
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r2 = 0
                r3 = 1
                java.lang.String r4 = "from"
                r1[r2] = r4
                java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2"
                r1[r3] = r2
                r2 = 2
                java.lang.String r3 = "isVisible"
                r1[r2] = r3
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r1 = java.lang.String.format(r2, r1)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>(r1)
                throw r2
        }
    }

    /* JADX INFO: renamed from: Ei.q$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r7, Ei.InterfaceC1082o r8, Ei.InterfaceC1078k r9) {
                r6 = this;
                r0 = 0
                r1 = 1
                if (r9 == 0) goto L99
                java.lang.Class<Ei.e> r2 = Ei.InterfaceC1072e.class
                Ei.k r3 = p151gj.h.i(r8, r2, r1)
                Ei.e r3 = (Ei.InterfaceC1072e) r3
                r4 = 0
                Ei.k r9 = p151gj.h.i(r9, r2, r4)
                Ei.e r9 = (Ei.InterfaceC1072e) r9
                if (r9 != 0) goto L16
                goto L4a
            L16:
                if (r3 == 0) goto L35
                boolean r5 = p151gj.h.l(r3)
                if (r5 == 0) goto L35
                Ei.k r3 = p151gj.h.i(r3, r2, r1)
                Ei.e r3 = (Ei.InterfaceC1072e) r3
                if (r3 == 0) goto L35
                uj.H r5 = r9.m()
                Ei.e r3 = r3.a()
                boolean r3 = p151gj.h.r(r5, r3)
                if (r3 == 0) goto L35
                goto L8b
            L35:
                boolean r3 = r8 instanceof Ei.InterfaceC1069b
                if (r3 == 0) goto L41
                r3 = r8
                Ei.b r3 = (Ei.InterfaceC1069b) r3
                Ei.b r3 = p151gj.h.t(r3)
                goto L42
            L41:
                r3 = r8
            L42:
                Ei.k r2 = p151gj.h.i(r3, r2, r1)
                Ei.e r2 = (Ei.InterfaceC1072e) r2
                if (r2 != 0) goto L4b
            L4a:
                return r4
            L4b:
                uj.H r4 = r9.m()
                Ei.e r2 = r2.a()
                boolean r2 = p151gj.h.r(r4, r2)
                if (r2 == 0) goto L90
                Ei.q$c r2 = Ei.C1084q.f3465o
                if (r7 != r2) goto L5e
                goto L90
            L5e:
                boolean r2 = r3 instanceof Ei.InterfaceC1069b
                if (r2 != 0) goto L63
                goto L8b
            L63:
                boolean r2 = r3 instanceof Ei.InterfaceC1077j
                if (r2 == 0) goto L68
                goto L8b
            L68:
                Ei.q$b r2 = Ei.C1084q.f3464n
                if (r7 != r2) goto L6d
                goto L8b
            L6d:
                Ei.q$a r2 = Ei.C1084q.f3463m
                if (r7 == r2) goto L90
                if (r7 != 0) goto L74
                goto L90
            L74:
                boolean r2 = r7 instanceof p309oj.g
                if (r2 == 0) goto L8c
                r0 = r7
                oj.g r0 = (p309oj.g) r0
                uj.z r0 = r0.b()
                boolean r2 = p151gj.h.r(r0, r9)
                if (r2 != 0) goto L8b
                boolean r0 = p426uj.C6326s.a(r0)
                if (r0 == 0) goto L90
            L8b:
                return r1
            L8c:
                r7.getType()
                throw r0
            L90:
                Ei.k r9 = r9.d()
                boolean r6 = r6.c(r7, r8, r9)
                return r6
            L99:
                r6 = 3
                java.lang.Object[] r6 = new java.lang.Object[r6]
                r7 = 1
                r8 = 0
                r9 = 2
                java.lang.String r0 = "from"
                r6[r8] = r0
                java.lang.String r8 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3"
                r6[r7] = r8
                java.lang.String r7 = "isVisible"
                r6[r9] = r7
                java.lang.String r7 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r6 = java.lang.String.format(r7, r6)
                java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
                r7.<init>(r6)
                throw r7
        }
    }

    /* JADX INFO: renamed from: Ei.q$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r2, Ei.InterfaceC1082o r3, Ei.InterfaceC1078k r4) {
                r1 = this;
                r1 = 1
                if (r4 == 0) goto L19
                Ei.D r2 = p151gj.h.d(r3)
                Ei.D r0 = p151gj.h.d(r4)
                boolean r2 = r0.w(r2)
                if (r2 != 0) goto L13
                r1 = 0
                return r1
            L13:
                Aj.o r2 = Ei.C1084q.f3466p
                r2.a(r3, r4)
                return r1
            L19:
                r1 = 3
                java.lang.Object[] r1 = new java.lang.Object[r1]
                r2 = 0
                r3 = 1
                java.lang.String r4 = "from"
                r1[r2] = r4
                java.lang.String r2 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4"
                r1[r3] = r2
                r2 = 2
                java.lang.String r3 = "isVisible"
                r1[r2] = r3
                java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r1 = java.lang.String.format(r2, r1)
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                r2.<init>(r1)
                throw r2
        }
    }

    /* JADX INFO: renamed from: Ei.q$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r1, Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
                r0 = this;
                r0 = 1
                if (r3 == 0) goto L4
                return r0
            L4:
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                java.lang.String r3 = "from"
                r0[r1] = r3
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5"
                r0[r2] = r1
                r1 = 2
                java.lang.String r2 = "isVisible"
                r0[r1] = r2
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: Ei.q$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r1, Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
                r0 = this;
                if (r3 != 0) goto L20
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                java.lang.String r3 = "from"
                r0[r1] = r3
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6"
                r0[r2] = r1
                r1 = 2
                java.lang.String r2 = "isVisible"
                r0[r1] = r2
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                r1.<init>(r0)
                throw r1
            L20:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "This method shouldn't be invoked for LOCAL visibility"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: Ei.q$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r1, Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
                r0 = this;
                if (r3 != 0) goto L20
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                java.lang.String r3 = "from"
                r0[r1] = r3
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7"
                r0[r2] = r1
                r1 = 2
                java.lang.String r2 = "isVisible"
                r0[r1] = r2
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                r1.<init>(r0)
                throw r1
            L20:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Visibility is unknown yet"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: renamed from: Ei.q$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r1, Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
                r0 = this;
                if (r3 == 0) goto L4
                r0 = 0
                return r0
            L4:
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                java.lang.String r3 = "from"
                r0[r1] = r3
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8"
                r0[r2] = r1
                r1 = 2
                java.lang.String r2 = "isVisible"
                r0[r1] = r2
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                r1.<init>(r0)
                throw r1
        }
    }

    /* JADX INFO: renamed from: Ei.q$l */
    /* JADX INFO: compiled from: MusicApp */
    public static class l extends Ei.AbstractC1083p {
        @Override // Ei.r
        public final boolean c(Ei.C1084q.b r1, Ei.InterfaceC1082o r2, Ei.InterfaceC1078k r3) {
                r0 = this;
                if (r3 == 0) goto L4
                r0 = 0
                return r0
            L4:
                r0 = 3
                java.lang.Object[] r0 = new java.lang.Object[r0]
                r1 = 0
                r2 = 1
                java.lang.String r3 = "from"
                r0[r1] = r3
                java.lang.String r1 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9"
                r0[r2] = r1
                r1 = 2
                java.lang.String r2 = "isVisible"
                r0[r1] = r2
                java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
                java.lang.String r0 = java.lang.String.format(r1, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                r1.<init>(r0)
                throw r1
        }
    }

    static {
            r0 = 2
            r1 = 1
            r2 = 0
            Ei.q$d r3 = new Ei.q$d
            Ei.p0$e r4 = Ei.p0.e.f3447d
            r3.<init>(r4)
            Ei.C1084q.f3452a = r3
            Ei.q$e r4 = new Ei.q$e
            Ei.p0$f r5 = Ei.p0.f.f3448d
            r4.<init>(r5)
            Ei.C1084q.f3453b = r4
            Ei.q$f r5 = new Ei.q$f
            Ei.p0$g r6 = Ei.p0.g.f3449d
            r5.<init>(r6)
            Ei.C1084q.f3454c = r5
            Ei.q$g r6 = new Ei.q$g
            Ei.p0$b r7 = Ei.p0.b.f3444d
            r6.<init>(r7)
            Ei.C1084q.f3455d = r6
            Ei.q$h r7 = new Ei.q$h
            Ei.p0$h r8 = Ei.p0.h.f3450d
            r7.<init>(r8)
            Ei.C1084q.f3456e = r7
            Ei.q$i r8 = new Ei.q$i
            Ei.p0$d r9 = Ei.p0.d.f3446d
            r8.<init>(r9)
            Ei.C1084q.f3457f = r8
            Ei.q$j r9 = new Ei.q$j
            Ei.p0$a r10 = Ei.p0.a.f3443d
            r9.<init>(r10)
            Ei.C1084q.f3458g = r9
            Ei.q$k r10 = new Ei.q$k
            Ei.p0$c r11 = Ei.p0.c.f3445d
            r10.<init>(r11)
            Ei.C1084q.f3459h = r10
            Ei.q$l r11 = new Ei.q$l
            Ei.p0$i r12 = Ei.p0.i.f3451d
            r11.<init>(r12)
            Ei.C1084q.f3460i = r11
            r12 = 4
            Ei.r[] r12 = new Ei.r[r12]
            r12[r2] = r3
            r12[r1] = r4
            r12[r0] = r6
            r13 = 3
            r12[r13] = r8
            java.util.Set r12 = p042bi.n.q0(r12)
            java.util.Set r12 = java.util.Collections.unmodifiableSet(r12)
            Ei.C1084q.f3461j = r12
            java.util.HashMap r12 = new java.util.HashMap
            r13 = 6
            r12.<init>(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            r12.put(r4, r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r2)
            r12.put(r3, r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            r12.put(r6, r13)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.put(r5, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r12.put(r7, r0)
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r12)
            Ei.C1084q.f3462k = r0
            Ei.C1084q.l = r7
            Ei.q$a r0 = new Ei.q$a
            r0.<init>()
            Ei.C1084q.f3463m = r0
            Ei.q$b r0 = new Ei.q$b
            r0.<init>()
            Ei.C1084q.f3464n = r0
            Ei.q$c r0 = new Ei.q$c
            r0.<init>()
            Ei.C1084q.f3465o = r0
            Aj.o[] r0 = new Aj.o[r2]     // Catch: java.lang.Throwable -> Lee
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: java.lang.Throwable -> Lee
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> Lee
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc7
            java.lang.Object r0 = r0.next()
            Aj.o r0 = (Aj.o) r0
            goto Lc9
        Lc7:
            Aj.o$a r0 = Aj.o.a.f528a
        Lc9:
            Ei.C1084q.f3466p = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Ei.C1084q.f3467q = r0
            f(r3)
            f(r4)
            f(r5)
            f(r6)
            f(r7)
            f(r8)
            f(r9)
            f(r10)
            f(r11)
            return
        Lee:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
    }

    public static /* synthetic */ void a(int r8) {
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
    }

    public static java.lang.Integer b(Ei.r r3, Ei.r r4) {
            r0 = 0
            if (r3 == 0) goto L33
            if (r4 == 0) goto L2d
            Ei.q0 r1 = r3.a()
            Ei.q0 r2 = r4.a()
            java.lang.Integer r1 = r1.b(r2)
            if (r1 == 0) goto L14
            return r1
        L14:
            Ei.q0 r4 = r4.a()
            Ei.q0 r3 = r3.a()
            java.lang.Integer r3 = r4.b(r3)
            if (r3 == 0) goto L2c
            int r3 = r3.intValue()
            int r3 = -r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L2c:
            return r0
        L2d:
            r3 = 13
            a(r3)
            throw r0
        L33:
            r3 = 12
            a(r3)
            throw r0
    }

    public static Ei.InterfaceC1082o c(Ei.C1084q.b r4, Ei.InterfaceC1069b r5, Ei.InterfaceC1078k r6) {
            r0 = 0
            if (r5 == 0) goto L42
            if (r6 == 0) goto L3c
            Ei.k r1 = r5.a()
            Ei.o r1 = (Ei.InterfaceC1082o) r1
        Lb:
            if (r1 == 0) goto L2a
            Ei.r r2 = r1.getVisibility()
            Ei.q$i r3 = Ei.C1084q.f3457f
            if (r2 == r3) goto L2a
            Ei.r r2 = r1.getVisibility()
            boolean r2 = r2.c(r4, r1, r6)
            if (r2 != 0) goto L20
            return r1
        L20:
            r2 = 1
            java.lang.Class<Ei.o> r3 = Ei.InterfaceC1082o.class
            Ei.k r1 = p151gj.h.i(r1, r3, r2)
            Ei.o r1 = (Ei.InterfaceC1082o) r1
            goto Lb
        L2a:
            boolean r1 = r5 instanceof Hi.Z
            if (r1 == 0) goto L3b
            Hi.Z r5 = (Hi.Z) r5
            Ei.d r5 = r5.R()
            Ei.o r4 = c(r4, r5, r6)
            if (r4 == 0) goto L3b
            return r4
        L3b:
            return r0
        L3c:
            r4 = 9
            a(r4)
            throw r0
        L42:
            r4 = 8
            a(r4)
            throw r0
    }

    public static boolean d(Ei.InterfaceC1082o r1, Ei.InterfaceC1078k r2) {
            if (r2 == 0) goto L15
            Ei.c0 r2 = p151gj.h.f(r2)
            Ei.c0$a r0 = Ei.c0.f3435a
            if (r2 == r0) goto L13
            Ei.c0 r1 = p151gj.h.f(r1)
            boolean r1 = r2.equals(r1)
            return r1
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 7
            a(r1)
            r1 = 0
            throw r1
    }

    public static boolean e(Ei.r r1) {
            if (r1 == 0) goto Lf
            Ei.q$d r0 = Ei.C1084q.f3452a
            if (r1 == r0) goto Ld
            Ei.q$e r0 = Ei.C1084q.f3453b
            if (r1 != r0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
        Lf:
            r1 = 14
            a(r1)
            r1 = 0
            throw r1
    }

    public static void f(Ei.AbstractC1083p r2) {
            java.util.HashMap r0 = Ei.C1084q.f3467q
            Ei.q0 r1 = r2.f3441a
            r0.put(r1, r2)
            return
    }

    public static Ei.r g(Ei.q0 r3) {
            if (r3 == 0) goto L21
            java.util.HashMap r0 = Ei.C1084q.f3467q
            java.lang.Object r0 = r0.get(r3)
            Ei.r r0 = (Ei.r) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Inapplicable visibility: "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L21:
            r3 = 15
            a(r3)
            r3 = 0
            throw r3
    }
}
