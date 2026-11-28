package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p213k0.e f63325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p024b0.C2991b1 f63326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p233l0.InterfaceC5296o f63327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.M f63328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f63329e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: l0.m1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final /* synthetic */ class C0752a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f63330a = null;

            static {
                    l0.p1[] r0 = p233l0.p1.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    l0.p1 r1 = p233l0.p1.Start     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    l0.p1 r1 = p233l0.p1.End     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    l0.m1.a.C0752a.f63330a = r0
                    return
            }
        }

        public static long a(long r10, p233l0.D0 r12, p233l0.G0 r13) {
                int r0 = p507z1.W.f86328c
                r0 = 32
                long r1 = r10 >> r0
                int r1 = (int) r1
                r2 = 1
                long r3 = r12.a(r1, r2)
                boolean r1 = p507z1.W.d(r10)
                r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
                if (r1 == 0) goto L19
                r7 = r3
                goto L20
            L19:
                long r7 = r10 & r5
                int r1 = (int) r7
                long r7 = r12.a(r1, r2)
            L20:
                r12 = 0
                if (r13 == 0) goto L26
                l0.p1 r1 = r13.f63046a
                goto L27
            L26:
                r1 = r12
            L27:
                boolean r9 = p507z1.W.d(r10)
                if (r9 == 0) goto L2f
                r12 = r1
                goto L33
            L2f:
                if (r13 == 0) goto L33
                l0.p1 r12 = r13.f63047b
            L33:
                r13 = 2
                if (r1 == 0) goto L5b
                boolean r9 = p507z1.W.d(r3)
                if (r9 != 0) goto L5b
                int[] r9 = l0.m1.a.C0752a.f63330a
                int r1 = r1.ordinal()
                r1 = r9[r1]
                if (r1 == r2) goto L55
                if (r1 != r13) goto L4f
                long r3 = r3 & r5
                int r1 = (int) r3
                long r3 = Nj.C1727u0.d(r1, r1)
                goto L5b
            L4f:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L55:
                long r3 = r3 >> r0
                int r1 = (int) r3
                long r3 = Nj.C1727u0.d(r1, r1)
            L5b:
                if (r12 == 0) goto L86
                boolean r1 = p507z1.W.d(r7)
                if (r1 != 0) goto L86
                int[] r1 = l0.m1.a.C0752a.f63330a
                int r12 = r12.ordinal()
                r12 = r1[r12]
                if (r12 == r2) goto L7e
                if (r12 != r13) goto L78
                long r12 = r7 & r5
                int r12 = (int) r12
                long r12 = Nj.C1727u0.d(r12, r12)
            L76:
                r7 = r12
                goto L86
            L78:
                ai.n r10 = new ai.n
                r10.<init>()
                throw r10
            L7e:
                long r12 = r7 >> r0
                int r12 = (int) r12
                long r12 = Nj.C1727u0.d(r12, r12)
                goto L76
            L86:
                int r12 = p507z1.W.g(r3)
                int r13 = p507z1.W.g(r7)
                int r12 = java.lang.Math.min(r12, r13)
                int r13 = p507z1.W.f(r3)
                int r0 = p507z1.W.f(r7)
                int r13 = java.lang.Math.max(r13, r0)
                boolean r10 = p507z1.W.h(r10)
                if (r10 == 0) goto La9
                long r10 = Nj.C1727u0.d(r13, r12)
                return r10
            La9:
                long r10 = Nj.C1727u0.d(r12, r13)
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p213k0.b f63331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p233l0.D0 f63332b;

        public b(p213k0.b r1, p233l0.D0 r2) {
                r0 = this;
                r0.<init>()
                r0.f63331a = r1
                r0.f63332b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof l0.m1.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                l0.m1$b r5 = (l0.m1.b) r5
                k0.b r1 = r5.f63331a
                k0.b r3 = r4.f63331a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                l0.D0 r4 = r4.f63332b
                l0.D0 r5 = r5.f63332b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                k0.b r0 = r1.f63331a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                l0.D0 r1 = r1.f63332b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TransformedText(text="
                r0.<init>(r1)
                k0.b r1 = r2.f63331a
                r0.append(r1)
                java.lang.String r1 = ", offsetMapping="
                r0.append(r1)
                l0.D0 r2 = r2.f63332b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            return
    }

    public m1(p213k0.e r1, p024b0.C2991b1 r2, p233l0.InterfaceC5296o r3) {
            r0 = this;
            r0.<init>()
            r0.f63325a = r1
            r0.f63326b = r2
            r0.f63327c = r3
            if (r3 == 0) goto L16
            V.t r1 = new V.t
            r2 = 2
            r1.<init>(r0, r2, r3)
            z0.M r1 = C4.f.f(r1)
            goto L17
        L16:
            r1 = 0
        L17:
            r0.f63328d = r1
            l0.G0 r1 = new l0.G0
            l0.p1 r2 = p233l0.p1.Start
            r1.<init>(r2, r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f63329e = r1
            return
    }

    public static void h(p233l0.m1 r6, java.lang.CharSequence r7, p270n0.c r8, boolean r9, int r10) {
            r0 = r10 & 2
            r1 = 1
            if (r0 == 0) goto L7
            r0 = 0
            goto L8
        L7:
            r0 = r1
        L8:
            r2 = r10 & 4
            if (r2 == 0) goto Le
            n0.c r8 = p270n0.c.MergeIfPossible
        Le:
            r10 = r10 & 8
            if (r10 == 0) goto L13
            r9 = r1
        L13:
            b0.b1 r10 = r6.f63326b
            k0.e r1 = r6.f63325a
            k0.a r2 = r1.f61749b
            l0.n r2 = r2.a()
            r2.b()
            k0.a r2 = r1.f61749b
            if (r0 == 0) goto L28
            r0 = 0
            r2.e(r0)
        L28:
            long r3 = r2.f61732d
            int r0 = p507z1.W.g(r3)
            int r5 = p507z1.W.f(r3)
            r2.c(r0, r5, r7)
            int r0 = p507z1.W.g(r3)
            int r7 = r7.length()
            int r7 = r7 + r0
            Re.M.g(r2, r7, r7)
            r6.l(r2)
            p213k0.e.a(r1, r10, r9, r8)
            return
    }

    public static void i(p233l0.m1 r5, java.lang.String r6, long r7, boolean r9, int r10) {
            n0.c r0 = p270n0.c.MergeIfPossible
            r10 = r10 & 8
            if (r10 == 0) goto L7
            r9 = 1
        L7:
            b0.b1 r10 = r5.f63326b
            k0.e r1 = r5.f63325a
            k0.a r2 = r1.f61749b
            l0.n r2 = r2.a()
            r2.b()
            k0.a r2 = r1.f61749b
            long r7 = r5.e(r7)
            int r3 = p507z1.W.g(r7)
            int r4 = p507z1.W.f(r7)
            r2.c(r3, r4, r6)
            int r7 = p507z1.W.g(r7)
            int r6 = r6.length()
            int r6 = r6 + r7
            Re.M.g(r2, r6, r6)
            r5.l(r2)
            p213k0.e.a(r1, r10, r9, r0)
            return
    }

    public final void a() {
            r5 = this;
            b0.b1 r0 = r5.f63326b
            n0.c r1 = p270n0.c.MergeIfPossible
            k0.e r5 = r5.f63325a
            k0.a r2 = r5.f61749b
            l0.n r2 = r2.a()
            r2.b()
            k0.a r2 = r5.f61749b
            long r3 = r2.f61732d
            int r3 = p507z1.W.f(r3)
            Re.M.g(r2, r3, r3)
            r2 = 1
            p213k0.e.a(r5, r0, r2, r1)
            return
    }

    public final p129fi.a b(p233l0.C5282h r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p233l0.n1
            if (r0 == 0) goto L13
            r0 = r6
            l0.n1 r0 = (p233l0.n1) r0
            int r1 = r0.f63345d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f63345d = r1
            goto L18
        L13:
            l0.n1 r0 = new l0.n1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f63343b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f63345d
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            p020ai.r.b(r6)
            goto L58
        L2f:
            p020ai.r.b(r6)
            r0.f63342a = r5
            r0.f63345d = r3
            Nj.l r6 = new Nj.l
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            r6.<init>(r3, r0)
            r6.s()
            k0.e r0 = r4.f63325a
            B0.c<k0.e$a> r0 = r0.f61753f
            r0.e(r5)
            l0.o1 r0 = new l0.o1
            r0.<init>(r4, r5)
            r6.u(r0)
            java.lang.Object r4 = r6.r()
            if (r4 != r1) goto L58
            return r1
        L58:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }

    public final void c() {
            r7 = this;
            b0.b1 r0 = r7.f63326b
            n0.c r1 = p270n0.c.NeverMerge
            k0.e r2 = r7.f63325a
            k0.a r3 = r2.f61749b
            l0.n r3 = r3.a()
            r3.b()
            k0.a r3 = r2.f61749b
            long r4 = r3.f61732d
            int r4 = p507z1.W.g(r4)
            long r5 = r3.f61732d
            int r5 = p507z1.W.f(r5)
            java.lang.String r6 = ""
            r3.c(r4, r5, r6)
            long r4 = r3.f61732d
            int r4 = p507z1.W.g(r4)
            Re.M.g(r3, r4, r4)
            r7.l(r3)
            r7 = 1
            p213k0.e.a(r2, r0, r7, r1)
            return
    }

    public final p213k0.b d() {
            r1 = this;
            z0.M r0 = r1.f63328d
            if (r0 == 0) goto Lf
            java.lang.Object r0 = r0.getValue()
            l0.m1$b r0 = (l0.m1.b) r0
            if (r0 == 0) goto Lf
            k0.b r1 = r0.f63331a
            return r1
        Lf:
            k0.e r1 = r1.f63325a
            k0.b r1 = r1.b()
            return r1
    }

    public final long e(long r7) {
            r6 = this;
            z0.M r6 = r6.f63328d
            if (r6 == 0) goto Lf
            java.lang.Object r6 = r6.getValue()
            l0.m1$b r6 = (l0.m1.b) r6
            if (r6 == 0) goto Lf
            l0.D0 r6 = r6.f63332b
            goto L10
        Lf:
            r6 = 0
        L10:
            if (r6 == 0) goto L59
            int r0 = p507z1.W.f86328c
            r0 = 32
            long r0 = r7 >> r0
            int r0 = (int) r0
            r1 = 0
            long r2 = r6.a(r0, r1)
            boolean r0 = p507z1.W.d(r7)
            if (r0 == 0) goto L26
            r0 = r2
            goto L31
        L26:
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            int r0 = (int) r4
            long r0 = r6.a(r0, r1)
        L31:
            int r6 = p507z1.W.g(r2)
            int r4 = p507z1.W.g(r0)
            int r6 = java.lang.Math.min(r6, r4)
            int r2 = p507z1.W.f(r2)
            int r0 = p507z1.W.f(r0)
            int r0 = java.lang.Math.max(r2, r0)
            boolean r7 = p507z1.W.h(r7)
            if (r7 == 0) goto L54
            long r6 = Nj.C1727u0.d(r0, r6)
            return r6
        L54:
            long r6 = Nj.C1727u0.d(r6, r0)
            return r6
        L59:
            return r7
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p233l0.m1
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l0.m1 r5 = (p233l0.m1) r5
            k0.e r1 = r5.f63325a
            k0.e r3 = r4.f63325a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            l0.o r4 = r4.f63327c
            l0.o r1 = r5.f63327c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            if (r4 != 0) goto L22
            return r2
        L22:
            r5.getClass()
            return r0
    }

    public final long f(long r2) {
            r1 = this;
            z0.M r0 = r1.f63328d
            if (r0 == 0) goto Lf
            java.lang.Object r0 = r0.getValue()
            l0.m1$b r0 = (l0.m1.b) r0
            if (r0 == 0) goto Lf
            l0.D0 r0 = r0.f63332b
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L1f
            z0.C0 r1 = r1.f63329e
            java.lang.Object r1 = r1.getValue()
            l0.G0 r1 = (p233l0.G0) r1
            long r1 = l0.m1.a.a(r2, r0, r1)
            return r1
        L1f:
            return r2
    }

    public final void g(java.lang.CharSequence r8) {
            r7 = this;
            b0.b1 r0 = r7.f63326b
            n0.c r1 = p270n0.c.MergeIfPossible
            k0.e r2 = r7.f63325a
            k0.a r3 = r2.f61749b
            l0.n r3 = r3.a()
            r3.b()
            k0.a r3 = r2.f61749b
            l0.E0 r4 = r3.f61730b
            int r4 = r4.length()
            java.lang.String r5 = ""
            r6 = 0
            r3.c(r6, r4, r5)
            java.lang.String r8 = r8.toString()
            r3.append(r8)
            r7.l(r3)
            r7 = 1
            p213k0.e.a(r2, r0, r7, r1)
            return
    }

    public final int hashCode() {
            r1 = this;
            k0.e r0 = r1.f63325a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            l0.o r1 = r1.f63327c
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            return r0
    }

    public final void j(long r1) {
            r0 = this;
            long r1 = r0.e(r1)
            r0.k(r1)
            return
    }

    public final void k(long r7) {
            r6 = this;
            b0.b1 r0 = r6.f63326b
            n0.c r1 = p270n0.c.MergeIfPossible
            k0.e r6 = r6.f63325a
            k0.a r2 = r6.f61749b
            l0.n r2 = r2.a()
            r2.b()
            k0.a r2 = r6.f61749b
            int r3 = p507z1.W.f86328c
            r3 = 32
            long r3 = r7 >> r3
            int r3 = (int) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            int r7 = (int) r7
            Re.M.g(r2, r3, r7)
            r7 = 1
            p213k0.e.a(r6, r0, r7, r1)
            return
    }

    public final void l(p213k0.a r3) {
            r2 = this;
            l0.n r0 = r3.a()
            B0.c<l0.n$a> r0 = r0.f63333a
            int r0 = r0.f757c
            if (r0 <= 0) goto L1e
            long r0 = r3.f61732d
            boolean r3 = p507z1.W.d(r0)
            if (r3 == 0) goto L1e
            l0.G0 r3 = new l0.G0
            l0.p1 r0 = p233l0.p1.Start
            r3.<init>(r0, r0)
            z0.C0 r2 = r2.f63329e
            r2.setValue(r3)
        L1e:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransformedTextFieldState(textFieldState="
            r0.<init>(r1)
            k0.e r1 = r3.f63325a
            r0.append(r1)
            java.lang.String r2 = ", outputTransformation=null, outputTransformedText=null, codepointTransformation="
            r0.append(r2)
            l0.o r2 = r3.f63327c
            r0.append(r2)
            java.lang.String r2 = ", codepointTransformedText="
            r0.append(r2)
            z0.M r2 = r3.f63328d
            r0.append(r2)
            java.lang.String r2 = ", outputText=\""
            r0.append(r2)
            k0.b r1 = r1.b()
            r0.append(r1)
            java.lang.String r1 = "\", visualText=\""
            r0.append(r1)
            k0.b r3 = r3.d()
            r0.append(r3)
            java.lang.String r3 = "\")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
