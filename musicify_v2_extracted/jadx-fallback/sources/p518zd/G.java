package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class G<T> extends p518zd.U<T> implements p478xd.h {
    public static final hd.p.a l = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.g f87368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.c f87369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p440vd.d f87370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f87371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bd.n f87372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient p498yd.l f87373h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f87374j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f87375k;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87376a = null;

        static {
                hd.p$a[] r0 = hd.p.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                zd.G.a.f87376a = r0
                hd.p$a r1 = hd.p.a.NON_DEFAULT     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = zd.G.a.f87376a     // Catch: java.lang.NoSuchFieldError -> L1d
                hd.p$a r1 = hd.p.a.NON_ABSENT     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = zd.G.a.f87376a     // Catch: java.lang.NoSuchFieldError -> L28
                hd.p$a r1 = hd.p.a.NON_EMPTY     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = zd.G.a.f87376a     // Catch: java.lang.NoSuchFieldError -> L33
                hd.p$a r1 = hd.p.a.CUSTOM     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = zd.G.a.f87376a     // Catch: java.lang.NoSuchFieldError -> L3e
                hd.p$a r1 = hd.p.a.NON_NULL     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = zd.G.a.f87376a     // Catch: java.lang.NoSuchFieldError -> L49
                hd.p$a r1 = hd.p.a.ALWAYS     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                return
        }
    }

    static {
            hd.p$a r0 = hd.p.a.NON_EMPTY
            p518zd.G.l = r0
            return
    }

    public G(Ad.i r1, p440vd.d r2, p303od.l r3) {
            r0 = this;
            r0.<init>(r1)
            od.g r1 = r1.l
            r0.f87368c = r1
            r1 = 0
            r0.f87369d = r1
            r0.f87370e = r2
            r0.f87371f = r3
            r0.f87372g = r1
            r0.f87374j = r1
            r1 = 0
            r0.f87375k = r1
            yd.l$b r1 = yd.l.b.f85235a
            r0.f87373h = r1
            return
    }

    public G(p518zd.C7062c r1, p303od.c r2, p440vd.d r3, p303od.l r4, Bd.n r5, java.lang.Object r6, boolean r7) {
            r0 = this;
            r0.<init>(r1)
            od.g r1 = r1.f87368c
            r0.f87368c = r1
            yd.l$b r1 = yd.l.b.f85235a
            r0.f87373h = r1
            r0.f87369d = r2
            r0.f87370e = r3
            r0.f87371f = r4
            r0.f87372g = r5
            r0.f87374j = r6
            r0.f87375k = r7
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r15, p303od.c r16) throws p303od.i {
            r14 = this;
            r3 = r16
            vd.d r1 = r14.f87370e
            if (r1 == 0) goto Lc
            vd.d r2 = r1.a(r3)
            r4 = r2
            goto Ld
        Lc:
            r4 = r1
        Ld:
            od.u r9 = r15.f67407a
            r10 = 0
            if (r3 == 0) goto L27
            ud.g r2 = r3.a()
            od.a r5 = r9.c()
            if (r2 == 0) goto L27
            java.lang.Object r5 = r5.c(r2)
            if (r5 == 0) goto L27
            od.l r2 = r15.x(r2, r5)
            goto L28
        L27:
            r2 = r10
        L28:
            r11 = 0
            od.l<java.lang.Object> r5 = r14.f87371f
            od.g r12 = r14.f87368c
            r13 = 1
            if (r2 != 0) goto L7e
            if (r5 != 0) goto L7a
            boolean r2 = r12.y1()
            if (r2 == 0) goto L3a
        L38:
            r2 = r11
            goto L71
        L3a:
            java.lang.Class<?> r2 = r12.f67370b
            int r2 = r2.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isFinal(r2)
            if (r2 == 0) goto L48
        L46:
            r2 = r13
            goto L71
        L48:
            boolean r2 = r12.f67374f
            if (r2 == 0) goto L4d
            goto L46
        L4d:
            od.a r2 = r9.c()
            if (r3 == 0) goto L6b
            ud.g r6 = r3.a()
            if (r6 == 0) goto L6b
            ud.g r6 = r3.a()
            pd.e$b r2 = r2.H(r6)
            pd.e$b r6 = pd.e.b.STATIC
            if (r2 != r6) goto L66
            goto L46
        L66:
            pd.e$b r6 = pd.e.b.DYNAMIC
            if (r2 != r6) goto L6b
            goto L38
        L6b:
            od.n r2 = p303od.n.USE_STATIC_TYPING
            boolean r2 = r9.g(r2)
        L71:
            if (r2 == 0) goto L78
            od.l r2 = r15.n(r12, r3)
            goto L7e
        L78:
            r2 = r5
            goto L7e
        L7a:
            od.l r2 = r15.q(r5, r3)
        L7e:
            od.c r6 = r14.f87369d
            if (r6 != r3) goto L88
            if (r1 != r4) goto L88
            if (r5 != r2) goto L88
            r1 = r14
            goto L97
        L88:
            r5 = r2
            r2 = r14
            zd.c r2 = (p518zd.C7062c) r2
            zd.c r1 = new zd.c
            java.lang.Object r7 = r2.f87374j
            boolean r8 = r2.f87375k
            Bd.n r6 = r14.f87372g
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
        L97:
            if (r3 == 0) goto L10b
            java.lang.Class<T> r2 = r14.f87388a
            hd.p$b r2 = r3.c(r9, r2)
            if (r2 == 0) goto L10b
            hd.p$a r3 = hd.p.a.USE_DEFAULTS
            hd.p$a r4 = r2.f59218b
            if (r4 == r3) goto L10b
            int[] r3 = zd.G.a.f87376a
            int r4 = r4.ordinal()
            r3 = r3[r4]
            if (r3 == r13) goto Ldd
            r4 = 2
            hd.p$a r5 = p518zd.G.l
            if (r3 == r4) goto Ld5
            r4 = 3
            if (r3 == r4) goto Ld3
            r4 = 4
            if (r3 == r4) goto Lc5
            r0 = 5
            if (r3 == r0) goto Lc2
        Lbf:
            r8 = r10
            r9 = r11
            goto Lf2
        Lc2:
            r8 = r10
        Lc3:
            r9 = r13
            goto Lf2
        Lc5:
            java.lang.Class<?> r2 = r2.f59220d
            java.lang.Object r10 = r15.s(r2)
            if (r10 != 0) goto Lce
            goto Lc2
        Lce:
            boolean r11 = r15.t(r10)
            goto Lbf
        Ld3:
            r8 = r5
            goto Lc3
        Ld5:
            boolean r0 = r12.Y0()
            if (r0 == 0) goto Lc2
            r10 = r5
            goto Lc2
        Ldd:
            java.lang.Object r10 = Bd.e.a(r12)
            if (r10 == 0) goto Lc2
            java.lang.Class r0 = r10.getClass()
            boolean r0 = r0.isArray()
            if (r0 == 0) goto Lc2
            Bd.b r10 = Bd.c.j(r10)
            goto Lc2
        Lf2:
            java.lang.Object r0 = r14.f87374j
            if (r0 != r8) goto Lfa
            boolean r14 = r14.f87375k
            if (r14 == r9) goto L10b
        Lfa:
            r3 = r1
            zd.c r3 = (p518zd.C7062c) r3
            zd.c r2 = new zd.c
            od.c r4 = r3.f87369d
            vd.d r5 = r3.f87370e
            od.l<java.lang.Object> r6 = r3.f87371f
            Bd.n r7 = r3.f87372g
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
        L10b:
            return r1
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r3, p303od.w r4) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3
            java.lang.Object r0 = r3.get()
            if (r0 == 0) goto L39
            java.lang.Object r3 = r3.get()
            if (r3 != 0) goto L11
            boolean r2 = r2.f87375k
            return r2
        L11:
            java.lang.Object r0 = r2.f87374j
            if (r0 != 0) goto L17
            r2 = 0
            return r2
        L17:
            od.l<java.lang.Object> r1 = r2.f87371f
            if (r1 != 0) goto L2b
            java.lang.Class r1 = r3.getClass()     // Catch: p303od.i -> L24
            od.l r1 = r2.o(r4, r1)     // Catch: p303od.i -> L24
            goto L2b
        L24:
            r2 = move-exception
            od.t r3 = new od.t
            r3.<init>(r2)
            throw r3
        L2b:
            hd.p$a r2 = p518zd.G.l
            if (r0 != r2) goto L34
            boolean r2 = r1.d(r3, r4)
            return r2
        L34:
            boolean r2 = r0.equals(r3)
            return r2
        L39:
            r2 = 1
            return r2
    }

    @Override // p303od.l
    public final boolean e() {
            r0 = this;
            Bd.n r0 = r0.f87372g
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // p303od.l
    public final void f(T r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2
            java.lang.Object r2 = r2.get()
            if (r2 != 0) goto L10
            Bd.n r1 = r1.f87372g
            if (r1 != 0) goto Lf
            r4.h(r3)
        Lf:
            return
        L10:
            od.l<java.lang.Object> r0 = r1.f87371f
            if (r0 != 0) goto L1c
            java.lang.Class r0 = r2.getClass()
            od.l r0 = r1.o(r4, r0)
        L1c:
            vd.d r1 = r1.f87370e
            if (r1 == 0) goto L24
            r0.g(r2, r3, r4, r1)
            return
        L24:
            r0.f(r2, r3, r4)
            return
    }

    @Override // p303od.l
    public final void g(T r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference r2 = (java.util.concurrent.atomic.AtomicReference) r2
            java.lang.Object r2 = r2.get()
            if (r2 != 0) goto L10
            Bd.n r1 = r1.f87372g
            if (r1 != 0) goto Lf
            r4.h(r3)
        Lf:
            return
        L10:
            od.l<java.lang.Object> r0 = r1.f87371f
            if (r0 != 0) goto L1c
            java.lang.Class r0 = r2.getClass()
            od.l r0 = r1.o(r4, r0)
        L1c:
            r0.g(r2, r3, r4, r5)
            return
    }

    @Override // p303od.l
    public final p303od.l<T> h(Bd.n r11) {
            r10 = this;
            od.l<java.lang.Object> r0 = r10.f87371f
            if (r0 == 0) goto La
            od.l r1 = r0.h(r11)
            r6 = r1
            goto Lb
        La:
            r6 = r0
        Lb:
            Bd.n r1 = r10.f87372g
            if (r1 != 0) goto L11
            r7 = r11
            goto L17
        L11:
            Bd.n$a r2 = new Bd.n$a
            r2.<init>(r11, r1)
            r7 = r2
        L17:
            if (r0 != r6) goto L1c
            if (r1 != r7) goto L1c
            return r10
        L1c:
            r3 = r10
            zd.c r3 = (p518zd.C7062c) r3
            zd.c r2 = new zd.c
            java.lang.Object r8 = r3.f87374j
            boolean r9 = r3.f87375k
            od.c r4 = r10.f87369d
            vd.d r5 = r10.f87370e
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r2
    }

    public final p303od.l<java.lang.Object> o(p303od.w r4, java.lang.Class<?> r5) throws p303od.i {
            r3 = this;
            yd.l r0 = r3.f87373h
            od.l r0 = r0.c(r5)
            if (r0 != 0) goto L30
            od.g r0 = r3.f87368c
            boolean r1 = r0.t1()
            od.c r2 = r3.f87369d
            if (r1 == 0) goto L1b
            od.g r0 = r4.a(r5, r0)
            od.l r4 = r4.n(r0, r2)
            goto L1f
        L1b:
            od.l r4 = r4.m(r5, r2)
        L1f:
            Bd.n r0 = r3.f87372g
            if (r0 == 0) goto L27
            od.l r4 = r4.h(r0)
        L27:
            yd.l r0 = r3.f87373h
            yd.l r5 = r0.b(r5, r4)
            r3.f87373h = r5
            return r4
        L30:
            return r0
    }
}
