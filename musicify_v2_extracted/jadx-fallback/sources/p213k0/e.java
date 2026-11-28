package p213k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p213k0.h f61748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p213k0.a f61749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f61750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f61751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pe.C1820d f61752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B0.c<k0.e.a> f61753f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(p213k0.b r1, p213k0.b r2, boolean r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61754a = null;

        static {
                n0.c[] r0 = p270n0.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                n0.c r1 = p270n0.c.ClearHistory     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                n0.c r1 = p270n0.c.MergeIfPossible     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                n0.c r1 = p270n0.c.NeverMerge     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                k0.e.b.f61754a = r0
                return
        }
    }

    public e(java.lang.String r22) {
            r21 = this;
            r0 = r21
            int r1 = r22.length()
            long r4 = Nj.C1727u0.d(r1, r1)
            k0.h r1 = new k0.h
            r11 = 0
            r1.<init>(r11)
            r0.<init>()
            r0.f61748a = r1
            k0.a r1 = new k0.a
            k0.b r12 = new k0.b
            int r2 = r22.length()
            long r14 = Nj.C1727u0.h(r2, r4)
            r18 = 0
            r19 = 0
            r16 = 0
            r17 = 0
            r20 = 60
            r13 = r22
            r12.<init>(r13, r14, r16, r17, r18, r19, r20)
            r2 = 14
            r3 = 0
            r1.<init>(r12, r3, r3, r2)
            r0.f61749b = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r1)
            r0.f61750c = r1
            k0.b r2 = new k0.b
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r10 = 60
            r3 = r22
            r2.<init>(r3, r4, r6, r7, r8, r9, r10)
            z0.C0 r1 = C4.f.h(r2)
            r0.f61751d = r1
            Pe.d r1 = new Pe.d
            r1.<init>(r0)
            r0.f61752e = r1
            B0.c r1 = new B0.c
            r2 = 16
            k0.e$a[] r2 = new k0.e.a[r2]
            r1.<init>(r11, r2)
            r0.f61753f = r1
            return
    }

    public static final void a(p213k0.e r25, p024b0.C2991b1 r26, boolean r27, p270n0.c r28) {
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r28
            k0.b r4 = r0.b()
            k0.a r5 = r0.f61749b
            l0.n r5 = r5.a()
            B0.c<l0.n$a> r5 = r5.f63333a
            int r5 = r5.f757c
            if (r5 != 0) goto L77
            long r5 = r4.f61739d
            k0.a r7 = r0.f61749b
            long r7 = r7.f61732d
            boolean r5 = p507z1.W.c(r5, r7)
            if (r5 == 0) goto L77
            k0.a r1 = r0.f61749b
            z1.W r1 = r1.f61733e
            z1.W r3 = r4.f61740e
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 == 0) goto L4a
            k0.a r1 = r0.f61749b
            kotlin.Pair<k0.g, z1.W> r1 = r1.f61735g
            kotlin.Pair<k0.g, z1.W> r3 = r4.f61741f
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 == 0) goto L4a
            k0.a r1 = r0.f61749b
            B0.c<z1.c$d<z1.c$a>> r1 = r1.f61734f
            java.util.List<z1.c$d<z1.c$a>> r3 = r4.f61736a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L49
            goto L4a
        L49:
            return
        L4a:
            k0.b r1 = r0.b()
            k0.b r3 = new k0.b
            k0.a r4 = r0.f61749b
            l0.E0 r4 = r4.f61730b
            java.lang.String r4 = r4.toString()
            k0.a r5 = r0.f61749b
            long r6 = r5.f61732d
            r8 = r6
            z1.W r7 = r5.f61733e
            r9 = r8
            kotlin.Pair<k0.g, z1.W> r8 = r5.f61735g
            B0.c<z1.c$d<z1.c$a>> r5 = r5.f61734f
            java.util.List r5 = p213k0.f.a(r7, r5)
            r23 = r9
            r9 = r5
            r5 = r23
            r10 = 0
            r11 = 32
            r3.<init>(r4, r5, r7, r8, r9, r10, r11)
            r0.d(r1, r3, r2)
            return
        L77:
            k0.a r5 = r0.f61749b
            l0.n r5 = r5.a()
            B0.c<l0.n$a> r5 = r5.f63333a
            int r5 = r5.f757c
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L87
            r5 = r6
            goto L88
        L87:
            r5 = r7
        L88:
            k0.b r8 = new k0.b
            k0.a r9 = r0.f61749b
            l0.E0 r9 = r9.f61730b
            java.lang.String r9 = r9.toString()
            k0.a r10 = r0.f61749b
            long r11 = r10.f61732d
            r13 = r11
            z1.W r12 = r10.f61733e
            r14 = r13
            kotlin.Pair<k0.g, z1.W> r13 = r10.f61735g
            B0.c<z1.c$d<z1.c$a>> r10 = r10.f61734f
            java.util.List r10 = p213k0.f.a(r12, r10)
            r23 = r14
            r14 = r10
            r10 = r23
            r15 = 0
            r16 = 32
            r8.<init>(r9, r10, r12, r13, r14, r15, r16)
            if (r1 != 0) goto Lc2
            if (r5 == 0) goto Lb4
            if (r2 == 0) goto Lb4
            goto Lb5
        Lb4:
            r6 = r7
        Lb5:
            r0.d(r4, r8, r6)
            k0.a r1 = r0.f61749b
            l0.n r1 = r1.a()
            r0.c(r4, r8, r1, r3)
            return
        Lc2:
            k0.a r5 = r0.f61749b
            l0.n r5 = r5.a()
            k0.a r7 = new k0.a
            r9 = 8
            r10 = 0
            r7.<init>(r8, r5, r10, r9)
            r1.getClass()
            l0.n r5 = r7.a()
            B0.c<l0.n$a> r5 = r5.f63333a
            int r5 = r5.f757c
            r9 = 1
            if (r5 != r9) goto L116
            l0.n r5 = r7.a()
            long r11 = r5.c()
            int r5 = p507z1.W.e(r11)
            if (r5 != r9) goto L116
            long r11 = r7.f61732d
            boolean r5 = p507z1.W.d(r11)
            if (r5 != 0) goto Lf5
            goto L116
        Lf5:
            l0.n r5 = r7.a()
            long r11 = r5.c()
            int r5 = p507z1.W.g(r11)
            java.lang.Object r9 = r1.f34473b
            z0.A0 r9 = (p506z0.A0) r9
            int r9 = r9.p()
            if (r9 == r5) goto L11a
            java.lang.Object r9 = r1.f34472a
            b0.e1 r9 = (p024b0.C3000e1) r9
            r9.invoke()
            r1.b(r5)
            goto L11a
        L116:
            r5 = -1
            r1.b(r5)
        L11a:
            l0.E0 r1 = r7.f61730b
            boolean r5 = Gj.w.v(r1, r8)
            long r11 = r7.f61732d
            long r13 = r8.f61739d
            boolean r9 = p507z1.W.c(r11, r13)
            r11 = 0
            if (r5 == 0) goto L13b
            if (r9 != 0) goto L12f
            goto L13b
        L12f:
            z1.W r1 = r8.f61740e
            r5 = 13
            k0.b r1 = p213k0.a.g(r7, r11, r1, r5)
            r0.d(r4, r1, r2)
            goto L1a1
        L13b:
            k0.a r2 = r0.f61749b
            r8 = 15
            k0.b r2 = p213k0.a.g(r2, r11, r10, r8)
            if (r5 != 0) goto L168
            k0.a r13 = new k0.a
            k0.b r14 = new k0.b
            java.lang.String r15 = r1.toString()
            r26 = r9
            long r8 = r7.f61732d
            r19 = 0
            r22 = 60
            r18 = 0
            r20 = 0
            r21 = 0
            r16 = r8
            r14.<init>(r15, r16, r18, r19, r20, r21, r22)
            r1 = 14
            r13.<init>(r14, r10, r10, r1)
            r0.f61749b = r13
            goto L183
        L168:
            r26 = r9
            if (r26 != 0) goto L183
            k0.a r1 = r0.f61749b
            long r8 = r7.f61732d
            r13 = 32
            long r13 = r8 >> r13
            int r13 = (int) r13
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r14
            int r8 = (int) r8
            long r8 = Nj.C1727u0.d(r13, r8)
            r1.f(r8)
        L183:
            if (r5 == 0) goto L191
            if (r26 == 0) goto L191
            z1.W r1 = r7.f61733e
            z1.W r5 = r2.f61740e
            boolean r1 = kotlin.jvm.internal.l.c(r5, r1)
            if (r1 != 0) goto L196
        L191:
            k0.a r1 = r0.f61749b
            r1.e(r10)
        L196:
            k0.a r1 = r0.f61749b
            r5 = 15
            k0.b r1 = p213k0.a.g(r1, r11, r10, r5)
            r0.d(r2, r1, r6)
        L1a1:
            k0.b r1 = r0.b()
            l0.n r2 = r7.a()
            r0.c(r4, r1, r2, r3)
            return
    }

    public final p213k0.b b() {
            r0 = this;
            z0.C0 r0 = r0.f61751d
            java.lang.Object r0 = r0.getValue()
            k0.b r0 = (p213k0.b) r0
            return r0
    }

    public final void c(p213k0.b r3, p213k0.b r4, p233l0.C5294n r5, p270n0.c r6) {
            r2 = this;
            int[] r0 = k0.e.b.f61754a
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 1
            k0.h r2 = r2.f61748a
            if (r6 == r0) goto L22
            r1 = 2
            if (r6 == r1) goto L1e
            r0 = 3
            if (r6 != r0) goto L18
            r6 = 0
            H1.n.g(r2, r3, r4, r5, r6)
            return
        L18:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L1e:
            H1.n.g(r2, r3, r4, r5, r0)
            return
        L22:
            z0.C0 r3 = r2.f61757b
            r4 = 0
            r3.setValue(r4)
            n0.e<n0.d> r2 = r2.f61756a
            M0.q<T> r3 = r2.f65656b
            r3.clear()
            M0.q<T> r2 = r2.f65657c
            r2.clear()
            return
    }

    public final void d(p213k0.b r6, p213k0.b r7, boolean r8) {
            r5 = this;
            z0.C0 r0 = r5.f61751d
            r0.setValue(r7)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r5.f61750c
            r1.setValue(r0)
            B0.c<k0.e$a> r5 = r5.f61753f
            T[] r0 = r5.f755a
            int r5 = r5.f757c
            r1 = 0
            r2 = r1
        L14:
            if (r2 >= r5) goto L31
            r3 = r0[r2]
            k0.e$a r3 = (k0.e.a) r3
            if (r8 == 0) goto L2a
            java.lang.CharSequence r4 = r6.f61738c
            boolean r4 = Gj.w.v(r4, r7)
            if (r4 != 0) goto L2a
            z1.W r4 = r6.f61740e
            if (r4 == 0) goto L2a
            r4 = 1
            goto L2b
        L2a:
            r4 = r1
        L2b:
            r3.a(r6, r7, r4)
            int r2 = r2 + 1
            goto L14
        L31:
            return
    }

    public final java.lang.String toString() {
            r7 = this;
            java.lang.String r0 = "TextFieldState(selection="
            M0.g r1 = M0.g.a.a()
            if (r1 == 0) goto Ld
            oi.l r2 = r1.e()
            goto Le
        Ld:
            r2 = 0
        Le:
            M0.g r3 = M0.g.a.b(r1)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3f
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L3f
            k0.b r0 = r7.b()     // Catch: java.lang.Throwable -> L3f
            long r5 = r0.f61739d     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = p507z1.W.i(r5)     // Catch: java.lang.Throwable -> L3f
            r4.append(r0)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r0 = ", text=\""
            r4.append(r0)     // Catch: java.lang.Throwable -> L3f
            k0.b r7 = r7.b()     // Catch: java.lang.Throwable -> L3f
            java.lang.CharSequence r7 = r7.f61738c     // Catch: java.lang.Throwable -> L3f
            r4.append(r7)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r7 = "\")"
            r4.append(r7)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L3f
            M0.g.a.d(r1, r3, r2)
            return r7
        L3f:
            r7 = move-exception
            M0.g.a.d(r1, r3, r2)
            throw r7
    }
}
