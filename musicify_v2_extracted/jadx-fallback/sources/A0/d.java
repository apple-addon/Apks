package A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class A extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.A f65c = null;

        static {
                A0.d$A r0 = new A0.d$A
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.A.f65c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                oi.a r0 = (p308oi.a) r0
                B0.c<oi.a<kotlin.Unit>> r1 = r4.f5959g
                r1.e(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class B extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.B f66c = null;

        static {
                A0.d$B r0 = new A0.d$B
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.B.f66c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r3.O()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class C extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C f67c = null;

        static {
                A0.d$C r0 = new A0.d$C
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.C.f67c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                z0.S0 r0 = (p506z0.S0) r0
                F.K<z0.S0, H0.k> r1 = r4.f5961i
                if (r1 == 0) goto L12
                java.lang.Object r0 = r1.d(r0)
                H0.k r0 = (H0.k) r0
                goto L13
            L12:
                r0 = 0
            L13:
                if (r0 == 0) goto L29
                java.util.ArrayList<B0.c<z0.d1>> r1 = r4.f5962j
                if (r1 != 0) goto L20
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r4.f5962j = r1
            L20:
                B0.c<z0.d1> r2 = r4.f5957e
                r1.add(r2)
                B0.c<z0.d1> r0 = r0.f5948b
                r4.f5957e = r0
            L29:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class D extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.D f68c = null;

        static {
                A0.d$D r0 = new A0.d$D
                r1 = 0
                r2 = 2
                r3 = 1
                r0.<init>(r3, r1, r2)
                A0.d.D.f68c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r4, p506z0.InterfaceC6959c r5, p506z0.o1 r6, H0.o r7, A0.e r8) {
                r3 = this;
                r3 = 0
                int r4 = r4.a(r3)
                int r5 = r6.f86107v
                int[] r8 = r6.f86088b
                int r0 = r6.r(r5)
                int r8 = r6.P(r0, r8)
                int[] r0 = r6.f86088b
                r1 = 1
                int r5 = r5 + r1
                int r5 = r6.r(r5)
                int r5 = r6.g(r5, r0)
                int r0 = r5 - r4
                int r8 = java.lang.Math.max(r8, r0)
            L23:
                if (r8 >= r5) goto L43
                java.lang.Object[] r0 = r6.f86089c
                int r2 = r6.h(r8)
                r0 = r0[r2]
                boolean r2 = r0 instanceof p506z0.C6964d1
                if (r2 == 0) goto L37
                z0.d1 r0 = (p506z0.C6964d1) r0
                r7.e(r0)
                goto L40
            L37:
                boolean r2 = r0 instanceof p506z0.S0
                if (r2 == 0) goto L40
                z0.S0 r0 = (p506z0.S0) r0
                r0.d()
            L40:
                int r8 = r8 + 1
                goto L23
            L43:
                if (r4 <= 0) goto L46
                r3 = r1
            L46:
                java.lang.String r5 = "Check failed"
                if (r3 != 0) goto L4d
                p506z0.C7003v.a(r5)
            L4d:
                int r3 = r6.f86107v
                int[] r7 = r6.f86088b
                int r8 = r6.r(r3)
                int r7 = r6.P(r8, r7)
                int[] r8 = r6.f86088b
                int r0 = r3 + 1
                int r0 = r6.r(r0)
                int r8 = r6.g(r0, r8)
                int r8 = r8 - r4
                if (r8 < r7) goto L69
                goto L6c
            L69:
                p506z0.C7003v.a(r5)
            L6c:
                r6.L(r8, r4, r3)
                int r3 = r6.f86095i
                if (r3 < r7) goto L76
                int r3 = r3 - r4
                r6.f86095i = r3
            L76:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.E f69c = null;

        static {
                A0.d$E r0 = new A0.d$E
                r1 = 1
                r2 = 2
                r0.<init>(r1, r2)
                A0.d.E.f69c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r2 = r1.b(r0)
                r5 = 1
                java.lang.Object r5 = r1.b(r5)
                z0.a r5 = (p506z0.C6953a) r5
                int r0 = r1.a(r0)
                boolean r1 = r2 instanceof p506z0.C6964d1
                if (r1 == 0) goto L1a
                r1 = r2
                z0.d1 r1 = (p506z0.C6964d1) r1
                r4.h(r1)
            L1a:
                int r1 = r3.c(r5)
                java.lang.Object r0 = r3.M(r1, r0, r2)
                boolean r1 = r0 instanceof p506z0.C6964d1
                if (r1 == 0) goto L2c
                z0.d1 r0 = (p506z0.C6964d1) r0
                r4.e(r0)
                return
            L2c:
                boolean r1 = r0 instanceof p506z0.S0
                if (r1 == 0) goto L35
                z0.S0 r0 = (p506z0.S0) r0
                r0.d()
            L35:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class F extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.F f70c = null;

        static {
                A0.d$F r0 = new A0.d$F
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.F.f70c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                r3.V(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class G extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.G f71c = null;

        static {
                A0.d$G r0 = new A0.d$G
                r1 = 2
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.G.f71c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                r3 = 1
                java.lang.Object r1 = r1.b(r3)
                oi.p r1 = (p308oi.p) r1
                r2.a(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class H extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.H f72c = null;

        static {
                A0.d$H r0 = new A0.d$H
                r1 = 1
                r0.<init>(r1, r1)
                A0.d.H.f72c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r2 = r1.b(r0)
                int r0 = r1.a(r0)
                boolean r1 = r2 instanceof p506z0.C6964d1
                if (r1 == 0) goto L13
                r1 = r2
                z0.d1 r1 = (p506z0.C6964d1) r1
                r4.h(r1)
            L13:
                int r1 = r3.f86105t
                java.lang.Object r0 = r3.M(r1, r0, r2)
                boolean r1 = r0 instanceof p506z0.C6964d1
                if (r1 == 0) goto L23
                z0.d1 r0 = (p506z0.C6964d1) r0
                r4.e(r0)
                return
            L23:
                boolean r1 = r0 instanceof p506z0.S0
                if (r1 == 0) goto L2c
                z0.S0 r0 = (p506z0.S0) r0
                r0.d()
            L2c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class I extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.I f73c = null;

        static {
                A0.d$I r0 = new A0.d$I
                r1 = 0
                r2 = 2
                r3 = 1
                r0.<init>(r3, r1, r2)
                A0.d.I.f73c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                int r1 = r1.a(r0)
            L5:
                if (r0 >= r1) goto Ld
                r2.l()
                int r0 = r0 + 1
                goto L5
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class J extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.J f74c = null;

        static {
                A0.d$J r0 = new A0.d$J
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.J.f74c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r2.k()
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0928a extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0928a f75c = null;

        static {
                A0.d$a r0 = new A0.d$a
                r1 = 0
                r2 = 2
                r3 = 1
                r0.<init>(r3, r1, r2)
                A0.d.C0928a.f75c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                int r0 = r1.a(r0)
                r3.a(r0)
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0929b extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0929b f76c = null;

        static {
                A0.d$b r0 = new A0.d$b
                r1 = 2
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.C0929b.f76c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r3, p506z0.InterfaceC6959c r4, p506z0.o1 r5, H0.o r6, A0.e r7) {
                r2 = this;
                r2 = 0
                java.lang.Object r2 = r3.b(r2)
                z0.a r2 = (p506z0.C6953a) r2
                r4 = 1
                java.lang.Object r3 = r3.b(r4)
                boolean r7 = r3 instanceof p506z0.C6964d1
                if (r7 == 0) goto L16
                r7 = r3
                z0.d1 r7 = (p506z0.C6964d1) r7
                r6.h(r7)
            L16:
                int r6 = r5.f86099n
                if (r6 != 0) goto L1b
                goto L20
            L1b:
                java.lang.String r6 = "Can only append a slot if not current inserting"
                p506z0.C7003v.a(r6)
            L20:
                int r6 = r5.f86095i
                int r7 = r5.f86096j
                int r2 = r5.c(r2)
                int[] r0 = r5.f86088b
                int r1 = r2 + 1
                int r1 = r5.r(r1)
                int r0 = r5.g(r1, r0)
                r5.f86095i = r0
                r5.f86096j = r0
                r5.x(r4, r2)
                if (r6 < r0) goto L41
                int r6 = r6 + 1
                int r7 = r7 + 1
            L41:
                java.lang.Object[] r2 = r5.f86089c
                r2[r0] = r3
                r5.f86095i = r6
                r5.f86096j = r7
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0930c extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0930c f77c = null;

        static {
                A0.d$c r0 = new A0.d$c
                r1 = 2
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.C0930c.f77c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r2, p506z0.InterfaceC6959c r3, p506z0.o1 r4, H0.o r5, A0.e r6) {
                r1 = this;
                r1 = 1
                java.lang.Object r1 = r2.b(r1)
                H0.j r1 = (H0.j) r1
                r0 = 0
                if (r1 == 0) goto Ld
                int r1 = r1.f5946a
                goto Le
            Ld:
                r1 = r0
            Le:
                java.lang.Object r2 = r2.b(r0)
                A0.a r2 = (A0.a) r2
                if (r1 <= 0) goto L1c
                z0.x0 r0 = new z0.x0
                r0.<init>(r3, r1)
                r3 = r0
            L1c:
                if (r6 == 0) goto L24
                A0.g r1 = new A0.g
                r1.<init>(r6, r4)
                goto L25
            L24:
                r1 = 0
            L25:
                r2.h1(r3, r4, r5, r1)
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0002d extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0002d f78c = null;

        static {
                A0.d$d r0 = new A0.d$d
                r1 = 2
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.C0002d.f78c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r2, p506z0.InterfaceC6959c r3, p506z0.o1 r4, H0.o r5, A0.e r6) {
                r1 = this;
                r1 = 0
                java.lang.Object r4 = r2.b(r1)
                H0.j r4 = (H0.j) r4
                int r4 = r4.f5946a
                r5 = 1
                java.lang.Object r2 = r2.b(r5)
                java.util.List r2 = (java.util.List) r2
                r5 = r2
                java.util.Collection r5 = (java.util.Collection) r5
                int r5 = r5.size()
            L17:
                if (r1 >= r5) goto L28
                java.lang.Object r6 = r2.get(r1)
                int r0 = r4 + r1
                r3.i(r0, r6)
                r3.e(r0, r6)
                int r1 = r1 + 1
                goto L17
            L28:
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0931e extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0931e f79c = null;

        static {
                A0.d$e r0 = new A0.d$e
                r1 = 4
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.C0931e.f79c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r9, p506z0.InterfaceC6959c r10, p506z0.o1 r11, H0.o r12, A0.e r13) {
                r8 = this;
                r8 = 2
                java.lang.Object r8 = r9.b(r8)
                z0.p0 r8 = (p506z0.C6993p0) r8
                r10 = 3
                java.lang.Object r10 = r9.b(r10)
                z0.p0 r10 = (p506z0.C6993p0) r10
                r12 = 1
                java.lang.Object r13 = r9.b(r12)
                z0.x r13 = (p506z0.AbstractC7007x) r13
                r1 = 0
                java.lang.Object r9 = r9.b(r1)
                z0.o0 r9 = (p506z0.C6991o0) r9
                if (r9 != 0) goto L30
                z0.o0 r9 = r13.o(r8)
                if (r9 == 0) goto L25
                goto L30
            L25:
                java.lang.String r8 = "Could not resolve state for movable content"
                p506z0.C7003v.b(r8)
                ai.h r8 = new ai.h
                r8.<init>()
                throw r8
            L30:
                int r8 = r11.f86099n
                if (r8 > 0) goto L3e
                int r8 = r11.f86105t
                int r8 = r8 + r12
                int r8 = r11.u(r8)
                if (r8 != r12) goto L3e
                goto L43
            L3e:
                java.lang.String r8 = "Check failed"
                p506z0.C7003v.a(r8)
            L43:
                int r8 = r11.f86105t
                int r13 = r11.f86095i
                int r0 = r11.f86096j
                r11.a(r12)
                r11.R()
                r11.d()
                z0.l1 r9 = r9.f86086a
                z0.o1 r2 = r9.g()
                r3 = 2
                r7 = 1
                r5 = 0
                r6 = 1
                r4 = r11
                java.util.List r9 = z0.o1.a.a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7d
                r2.e(r12)
                r4.k()
                r4.j()
                r4.f86105t = r8
                r4.f86095i = r13
                r4.f86096j = r0
                z0.L r8 = r10.f86113c
                java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeOwner"
                kotlin.jvm.internal.l.e(r8, r10)
                z0.T0 r8 = (p506z0.T0) r8
                z0.S0.a.a(r4, r9, r8)
                return
            L7d:
                r0 = move-exception
                r8 = r0
                r2.e(r1)
                throw r8
        }
    }

    /* JADX INFO: renamed from: A0.d$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0932f extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0932f f80c = null;

        static {
                A0.d$f r0 = new A0.d$f
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.C0932f.f80c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                int r0 = r3.f86105t
                z0.t r1 = new z0.t
                r1.<init>(r4, r3)
                r3.n(r0, r1)
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0933g extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0933g f81c = null;

        static {
                A0.d$g r0 = new A0.d$g
                r1 = 2
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.C0933g.f81c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r6, p506z0.InterfaceC6959c r7, p506z0.o1 r8, H0.o r9, A0.e r10) {
                r5 = this;
                r5 = 0
                java.lang.Object r9 = r6.b(r5)
                H0.j r9 = (H0.j) r9
                r10 = 1
                java.lang.Object r6 = r6.b(r10)
                z0.a r6 = (p506z0.C6953a) r6
                int r6 = r8.c(r6)
                int r0 = r8.f86105t
                if (r0 >= r6) goto L18
                r0 = r10
                goto L19
            L18:
                r0 = r5
            L19:
                java.lang.String r1 = "Check failed"
                if (r0 != 0) goto L20
                p506z0.C7003v.a(r1)
            L20:
                p221k8.V.c(r8, r7, r6)
                int r0 = r8.f86105t
                int r2 = r8.f86107v
            L27:
                if (r2 < 0) goto L36
                boolean r3 = r8.y(r2)
                if (r3 != 0) goto L36
                int[] r3 = r8.f86088b
                int r2 = r8.G(r2, r3)
                goto L27
            L36:
                int r2 = r2 + r10
                r3 = r5
            L38:
                if (r2 >= r0) goto L5d
                boolean r4 = r8.v(r0, r2)
                if (r4 == 0) goto L4a
                boolean r4 = r8.y(r2)
                if (r4 == 0) goto L47
                r3 = r5
            L47:
                int r2 = r2 + 1
                goto L38
            L4a:
                boolean r4 = r8.y(r2)
                if (r4 == 0) goto L52
                r4 = r10
                goto L56
            L52:
                int r4 = r8.F(r2)
            L56:
                int r3 = r3 + r4
                int r4 = r8.u(r2)
                int r2 = r2 + r4
                goto L38
            L5d:
                int r0 = r8.f86105t
                if (r0 >= r6) goto L91
                boolean r0 = r8.v(r6, r0)
                if (r0 == 0) goto L8b
                int r0 = r8.f86105t
                int r2 = r8.f86106u
                if (r0 >= r2) goto L87
                int[] r2 = r8.f86088b
                int r0 = r8.r(r0)
                int r0 = r0 * 5
                int r0 = r0 + r10
                r0 = r2[r0]
                r2 = 1073741824(0x40000000, float:2.0)
                r0 = r0 & r2
                if (r0 == 0) goto L87
                int r0 = r8.f86105t
                java.lang.Object r0 = r8.E(r0)
                r7.j(r0)
                r3 = r5
            L87:
                r8.R()
                goto L5d
            L8b:
                int r0 = r8.N()
                int r3 = r3 + r0
                goto L5d
            L91:
                if (r0 != r6) goto L94
                goto L97
            L94:
                p506z0.C7003v.a(r1)
            L97:
                r9.f5946a = r3
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0934h extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0934h f82c = null;

        static {
                A0.d$h r0 = new A0.d$h
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.C0934h.f82c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r1 = r1.b(r0)
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                int r3 = r1.length
            L8:
                if (r0 >= r3) goto L12
                r4 = r1[r0]
                r2.j(r4)
                int r0 = r0 + 1
                goto L8
            L12:
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0935i extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0935i f83c = null;

        static {
                A0.d$i r0 = new A0.d$i
                r1 = 2
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.C0935i.f83c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                oi.l r0 = (p308oi.l) r0
                r2 = 1
                java.lang.Object r1 = r1.b(r2)
                z0.w r1 = (p506z0.InterfaceC7005w) r1
                r0.invoke(r1)
                return
        }
    }

    /* JADX INFO: renamed from: A0.d$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0936j extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.C0936j f84c = null;

        static {
                A0.d$j r0 = new A0.d$j
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.C0936j.f84c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r3.j()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.k f85c = null;

        static {
                A0.d$k r0 = new A0.d$k
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.k.f85c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                p221k8.V.c(r3, r2, r0)
                r3.j()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.l f86c = null;

        static {
                A0.d$l r0 = new A0.d$l
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.l.f86c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                z0.S0 r0 = (p506z0.S0) r0
                F.K<z0.S0, H0.k> r1 = r4.f5961i
                if (r1 == 0) goto L2a
                java.lang.Object r2 = r1.d(r0)
                H0.k r2 = (H0.k) r2
                if (r2 == 0) goto L2a
                java.util.ArrayList<B0.c<z0.d1>> r2 = r4.f5962j
                if (r2 == 0) goto L27
                int r3 = r2.size()
                int r3 = r3 + (-1)
                java.lang.Object r2 = r2.remove(r3)
                B0.c r2 = (B0.c) r2
                if (r2 == 0) goto L27
                r4.f5957e = r2
            L27:
                r1.k(r0)
            L2a:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.m f87c = null;

        static {
                A0.d$m r0 = new A0.d$m
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.m.f87c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                z0.a r0 = (p506z0.C6953a) r0
                r0.getClass()
                int r0 = r3.c(r0)
                r3.l(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.n f88c = null;

        static {
                A0.d$n r0 = new A0.d$n
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.n.f88c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                r3.l(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.o f89c = null;

        static {
                A0.d$o r0 = new A0.d$o
                r1 = 1
                r2 = 2
                r0.<init>(r1, r2)
                A0.d.o.f89c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r4 = r1.b(r0)
                oi.a r4 = (p308oi.a) r4
                java.lang.Object r4 = r4.invoke()
                r5 = 1
                java.lang.Object r5 = r1.b(r5)
                z0.a r5 = (p506z0.C6953a) r5
                int r0 = r1.a(r0)
                r5.getClass()
                int r1 = r3.c(r5)
                r3.X(r1, r4)
                r2.e(r0, r4)
                r2.j(r4)
                return
        }

        @Override // A0.d
        public final p506z0.C6953a b(A0.h.a r1) {
                r0 = this;
                r0 = 1
                java.lang.Object r0 = r1.b(r0)
                z0.a r0 = (p506z0.C6953a) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.p f90c = null;

        static {
                A0.d$p r0 = new A0.d$p
                r1 = 2
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.p.f90c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 1
                java.lang.Object r0 = r1.b(r0)
                z0.l1 r0 = (p506z0.l1) r0
                r2 = 0
                java.lang.Object r1 = r1.b(r2)
                z0.a r1 = (p506z0.C6953a) r1
                r3.d()
                r1.getClass()
                int r1 = r0.d(r1)
                r3.A(r0, r1)
                r3.k()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.q f91c = null;

        static {
                A0.d$q r0 = new A0.d$q
                r1 = 3
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.q.f91c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r6, p506z0.InterfaceC6959c r7, p506z0.o1 r8, H0.o r9, A0.e r10) {
                r5 = this;
                r5 = 1
                java.lang.Object r0 = r6.b(r5)
                z0.l1 r0 = (p506z0.l1) r0
                r1 = 0
                java.lang.Object r2 = r6.b(r1)
                z0.a r2 = (p506z0.C6953a) r2
                r3 = 2
                java.lang.Object r6 = r6.b(r3)
                A0.c r6 = (A0.c) r6
                z0.o1 r3 = r0.g()
                if (r10 == 0) goto L21
                A0.g r4 = new A0.g     // Catch: java.lang.Throwable -> L4a
                r4.<init>(r10, r8)     // Catch: java.lang.Throwable -> L4a
                goto L22
            L21:
                r4 = 0
            L22:
                A0.h r10 = r6.f62c     // Catch: java.lang.Throwable -> L4a
                boolean r10 = r10.j1()     // Catch: java.lang.Throwable -> L4a
                if (r10 != 0) goto L2f
                java.lang.String r10 = "FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?"
                p506z0.C7003v.a(r10)     // Catch: java.lang.Throwable -> L4a
            L2f:
                A0.h r6 = r6.f61b     // Catch: java.lang.Throwable -> L4a
                r6.i1(r7, r3, r9, r4)     // Catch: java.lang.Throwable -> L4a
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L4a
                r3.e(r5)
                r8.d()
                r2.getClass()
                int r5 = r0.d(r2)
                r8.A(r0, r5)
                r8.k()
                return
            L4a:
                r5 = move-exception
                r3.e(r1)
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.r f92c = null;

        static {
                A0.d$r r0 = new A0.d$r
                r1 = 0
                r2 = 2
                r3 = 1
                r0.<init>(r3, r1, r2)
                A0.d.r.f92c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r18, p506z0.InterfaceC6959c r19, p506z0.o1 r20, H0.o r21, A0.e r22) {
                r17 = this;
                r0 = r20
                r1 = 0
                r2 = r18
                int r2 = r2.a(r1)
                int r3 = r0.f86099n
                if (r3 != 0) goto Le
                goto L13
            Le:
                java.lang.String r3 = "Cannot move a group while inserting"
                p506z0.C7003v.a(r3)
            L13:
                r3 = 1
                if (r2 < 0) goto L18
                r4 = r3
                goto L19
            L18:
                r4 = r1
            L19:
                java.lang.String r5 = "Parameter offset is out of bounds"
                if (r4 != 0) goto L20
                p506z0.C7003v.a(r5)
            L20:
                if (r2 != 0) goto L24
                goto L16c
            L24:
                int r4 = r0.f86105t
                int r6 = r0.f86107v
                int r7 = r0.f86106u
                r8 = r4
            L2b:
                if (r2 <= 0) goto L43
                int[] r9 = r0.f86088b
                int r10 = r0.r(r8)
                int r10 = r10 * 5
                int r10 = r10 + 3
                r9 = r9[r10]
                int r8 = r8 + r9
                if (r8 > r7) goto L3d
                goto L40
            L3d:
                p506z0.C7003v.a(r5)
            L40:
                int r2 = r2 + (-1)
                goto L2b
            L43:
                int[] r2 = r0.f86088b
                int r5 = r0.r(r8)
                int r5 = r5 * 5
                int r5 = r5 + 3
                r2 = r2[r5]
                int[] r5 = r0.f86088b
                int r7 = r0.f86105t
                int r7 = r0.r(r7)
                int r5 = r0.g(r7, r5)
                int[] r7 = r0.f86088b
                int r9 = r0.r(r8)
                int r7 = r0.g(r9, r7)
                int[] r9 = r0.f86088b
                int r8 = r8 + r2
                int r10 = r0.r(r8)
                int r9 = r0.g(r10, r9)
                int r10 = r9 - r7
                int r11 = r0.f86105t
                int r11 = r11 - r3
                int r11 = java.lang.Math.max(r11, r1)
                r0.x(r10, r11)
                r0.w(r2)
                int[] r11 = r0.f86088b
                int r12 = r0.r(r8)
                int r12 = r12 * 5
                int r13 = r0.r(r4)
                int r13 = r13 * 5
                int r14 = r2 * 5
                int r14 = r14 + r12
                p242la.C5335f0.f(r13, r12, r14, r11, r11)
                if (r10 <= 0) goto La6
                java.lang.Object[] r12 = r0.f86089c
                int r13 = r7 + r10
                int r13 = r0.h(r13)
                int r9 = r9 + r10
                int r9 = r0.h(r9)
                int r9 = r9 - r13
                java.lang.System.arraycopy(r12, r13, r12, r5, r9)
            La6:
                int r7 = r7 + r10
                int r5 = r7 - r5
                int r9 = r0.f86097k
                int r12 = r0.l
                java.lang.Object[] r13 = r0.f86089c
                int r13 = r13.length
                int r14 = r0.f86098m
                int r15 = r4 + r2
                r1 = r4
            Lb5:
                if (r1 >= r15) goto Lee
                r18 = r3
                int r3 = r0.r(r1)
                int r16 = r0.g(r3, r11)
                r19 = r1
                int r1 = r16 - r5
                r21 = r3
                if (r14 >= r3) goto Lcb
                r3 = 0
                goto Lcc
            Lcb:
                r3 = r9
            Lcc:
                int r1 = p506z0.o1.i(r1, r3, r12, r13)
                int r3 = r0.f86097k
                r22 = r5
                int r5 = r0.l
                r16 = r9
                java.lang.Object[] r9 = r0.f86089c
                int r9 = r9.length
                int r1 = p506z0.o1.i(r1, r3, r5, r9)
                int r3 = r21 * 5
                int r3 = r3 + 4
                r11[r3] = r1
                int r1 = r19 + 1
                r3 = r18
                r5 = r22
                r9 = r16
                goto Lb5
            Lee:
                r18 = r3
                int r1 = r8 + r2
                int r3 = r0.p()
                java.util.ArrayList<z0.a> r5 = r0.f86090d
                int r5 = p506z0.n1.b(r5, r8, r3)
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                if (r5 < 0) goto L127
            L103:
                java.util.ArrayList<z0.a> r11 = r0.f86090d
                int r11 = r11.size()
                if (r5 >= r11) goto L127
                java.util.ArrayList<z0.a> r11 = r0.f86090d
                java.lang.Object r11 = r11.get(r5)
                z0.a r11 = (p506z0.C6953a) r11
                int r12 = r0.c(r11)
                if (r12 < r8) goto L127
                if (r12 >= r1) goto L127
                r9.add(r11)
                java.util.ArrayList<z0.a> r11 = r0.f86090d
                java.lang.Object r11 = r11.remove(r5)
                z0.a r11 = (p506z0.C6953a) r11
                goto L103
            L127:
                int r1 = r4 - r8
                int r5 = r9.size()
                r11 = 0
            L12e:
                if (r11 >= r5) goto L155
                java.lang.Object r12 = r9.get(r11)
                z0.a r12 = (p506z0.C6953a) r12
                int r13 = r0.c(r12)
                int r13 = r13 + r1
                int r14 = r0.f86093g
                if (r13 < r14) goto L145
                int r14 = r3 - r13
                int r14 = -r14
                r12.f85995a = r14
                goto L147
            L145:
                r12.f85995a = r13
            L147:
                java.util.ArrayList<z0.a> r14 = r0.f86090d
                int r13 = p506z0.n1.b(r14, r13, r3)
                java.util.ArrayList<z0.a> r14 = r0.f86090d
                r14.add(r13, r12)
                int r11 = r11 + 1
                goto L12e
            L155:
                boolean r1 = r0.K(r8, r2)
                if (r1 == 0) goto L160
                java.lang.String r1 = "Unexpectedly removed anchors"
                p506z0.C7003v.a(r1)
            L160:
                int r1 = r0.f86106u
                r0.m(r6, r1, r4)
                if (r10 <= 0) goto L16c
                int r8 = r8 + (-1)
                r0.L(r7, r10, r8)
            L16c:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.s f93c = null;

        static {
                A0.d$s r0 = new A0.d$s
                r1 = 0
                r2 = 2
                r3 = 3
                r0.<init>(r3, r1, r2)
                A0.d.s.f93c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                int r0 = r1.a(r0)
                r3 = 1
                int r3 = r1.a(r3)
                r4 = 2
                int r1 = r1.a(r4)
                r2.c(r0, r3, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.t f94c = null;

        static {
                A0.d$t r0 = new A0.d$t
                r1 = 1
                r0.<init>(r1, r1)
                A0.d.t.f94c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r4 = r1.b(r0)
                z0.a r4 = (p506z0.C6953a) r4
                int r0 = r1.a(r0)
                r2.l()
                r4.getClass()
                int r1 = r3.c(r4)
                java.lang.Object r1 = r3.E(r1)
                r2.i(r0, r1)
                return
        }

        @Override // A0.d
        public final p506z0.C6953a b(A0.h.a r1) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                z0.a r0 = (p506z0.C6953a) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class u extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.u f95c = null;

        static {
                A0.d$u r0 = new A0.d$u
                r1 = 3
                r2 = 1
                r3 = 0
                r0.<init>(r3, r1, r2)
                A0.d.u.f95c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                z0.L r0 = (p506z0.L) r0
                r4 = 2
                java.lang.Object r4 = r1.b(r4)
                z0.p0 r4 = (p506z0.C6993p0) r4
                r5 = 1
                java.lang.Object r1 = r1.b(r5)
                z0.x r1 = (p506z0.AbstractC7007x) r1
                r5 = 0
                z0.o0 r0 = p506z0.C7003v.c(r0, r4, r3, r5)
                r1.n(r4, r0, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class v extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.v f96c = null;

        static {
                A0.d$v r0 = new A0.d$v
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.v.f96c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                z0.d1 r0 = (p506z0.C6964d1) r0
                r4.h(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class w extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.w f97c = null;

        static {
                A0.d$w r0 = new A0.d$w
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r2)
                A0.d.w.f97c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.b(r0)
                z0.S0 r0 = (p506z0.S0) r0
                java.util.Set<z0.c1> r1 = r4.f5953a
                if (r1 != 0) goto Lc
                return
            Lc:
                H0.k r2 = new H0.k
                r2.<init>(r1)
                F.K<z0.S0, H0.k> r1 = r4.f5961i
                if (r1 != 0) goto L1b
                F.K r1 = F.W.b()
                r4.f5961i = r1
            L1b:
                r1.m(r0, r2)
                B0.c<z0.d1> r0 = r4.f5957e
                z0.d1 r1 = new z0.d1
                r3 = -1
                r1.<init>(r2, r3)
                r0.e(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class x extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.x f98c = null;

        static {
                A0.d$x r0 = new A0.d$x
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.x.f98c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                int r0 = r3.f86105t
                com.apple.android.music.browse.i r1 = new com.apple.android.music.browse.i
                r2 = 3
                r1.<init>(r4, r2)
                r3.n(r0, r1)
                r3.J()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class y extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.y f99c = null;

        static {
                A0.d$y r0 = new A0.d$y
                r1 = 2
                r2 = 0
                r0.<init>(r1, r2, r1)
                A0.d.y.f99c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                r0 = 0
                int r0 = r1.a(r0)
                r3 = 1
                int r1 = r1.a(r3)
                r2.d(r0, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class z extends A0.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final A0.d.z f100c = null;

        static {
                A0.d$z r0 = new A0.d$z
                r1 = 0
                r2 = 3
                r0.<init>(r1, r1, r2)
                A0.d.z.f100c = r0
                return
        }

        @Override // A0.d
        public final void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5) {
                r0 = this;
                int r0 = r3.f86099n
                if (r0 != 0) goto L5
                goto La
            L5:
                java.lang.String r0 = "Cannot reset when inserting"
                p506z0.C7003v.a(r0)
            La:
                r3.I()
                r0 = 0
                r3.f86105t = r0
                int r1 = r3.o()
                int r2 = r3.f86094h
                int r1 = r1 - r2
                r3.f86106u = r1
                r3.f86095i = r0
                r3.f86096j = r0
                r3.f86100o = r0
                return
        }
    }

    public d(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f63a = r1
            r0.f64b = r2
            return
    }

    public /* synthetic */ d(int r3, int r4, int r5) {
            r2 = this;
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r4 = r1
        Lb:
            r2.<init>(r3, r4)
            return
    }

    public abstract void a(A0.h.a r1, p506z0.InterfaceC6959c r2, p506z0.o1 r3, H0.o r4, A0.e r5);

    public p506z0.C6953a b(A0.h.a r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.Class r1 = r1.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r0.b(r1)
            java.lang.String r1 = r1.i()
            if (r1 != 0) goto L12
            java.lang.String r1 = ""
        L12:
            return r1
    }
}
