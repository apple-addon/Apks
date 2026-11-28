package S;

/* JADX INFO: renamed from: S.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2057e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.C2057e.k f18731a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S.C2057e.d f18732b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final S.C2057e.l f18733c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final S.C2057e.b f18734d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final S.C2057e.c f18735e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final S.C2057e.i f18736f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final S.C2057e.h f18737g = null;

    /* JADX INFO: renamed from: S.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S.C2057e.a.C0195a f18738a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final S.C2057e.a.b f18739b = null;

        /* JADX INFO: renamed from: S.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0195a implements S.C2057e.InterfaceC0196e {
            @Override // S.C2057e.InterfaceC0196e
            public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                    r0 = this;
                    r0 = 0
                    S.C2057e.b(r3, r5, r0)
                    return
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "AbsoluteArrangement#Left"
                    return r0
            }
        }

        /* JADX INFO: renamed from: S.e$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements S.C2057e.InterfaceC0196e {
            @Override // S.C2057e.InterfaceC0196e
            public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                    r0 = this;
                    r0 = 0
                    S.C2057e.c(r2, r3, r5, r0)
                    return
            }

            public final java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "AbsoluteArrangement#Right"
                    return r0
            }
        }

        static {
                S.e$a$a r0 = new S.e$a$a
                r0.<init>()
                S.C2057e.a.f18738a = r0
                S.e$a$b r0 = new S.e$a$b
                r0.<init>()
                S.C2057e.a.f18739b = r0
                return
        }
    }

    /* JADX INFO: renamed from: S.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements S.C2057e.m {
        @Override // S.C2057e.m
        public final void b(O1.c r1, int r2, int[] r3, int[] r4) {
                r0 = this;
                r0 = 0
                S.C2057e.c(r2, r3, r4, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#Bottom"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements S.C2057e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18740a;

        public c() {
                r1 = this;
                r1.<init>()
                r0 = 0
                float r0 = (float) r0
                r1.f18740a = r0
                return
        }

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
                r0 = this;
                float r0 = r0.f18740a
                return r0
        }

        @Override // S.C2057e.m
        public final void b(O1.c r1, int r2, int[] r3, int[] r4) {
                r0 = this;
                r0 = 0
                S.C2057e.a(r2, r3, r4, r0)
                return
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                r0 = this;
                O1.n r0 = O1.n.Ltr
                if (r4 != r0) goto L9
                r0 = 0
                S.C2057e.a(r2, r3, r5, r0)
                return
            L9:
                r0 = 1
                S.C2057e.a(r2, r3, r5, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#Center"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements S.C2057e.InterfaceC0196e {
        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                r0 = this;
                O1.n r0 = O1.n.Ltr
                if (r4 != r0) goto L9
                r0 = 0
                S.C2057e.c(r2, r3, r5, r0)
                return
            L9:
                r0 = 1
                S.C2057e.b(r3, r5, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#End"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0196e {
        default float a() {
                r0 = this;
                r0 = 0
                float r0 = (float) r0
                return r0
        }

        void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5);
    }

    /* JADX INFO: renamed from: S.e$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends S.C2057e.InterfaceC0196e, S.C2057e.m {
    }

    /* JADX INFO: renamed from: S.e$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements S.C2057e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18741a;

        public g() {
                r1 = this;
                r1.<init>()
                r0 = 0
                float r0 = (float) r0
                r1.f18741a = r0
                return
        }

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
                r0 = this;
                float r0 = r0.f18741a
                return r0
        }

        @Override // S.C2057e.m
        public final void b(O1.c r1, int r2, int[] r3, int[] r4) {
                r0 = this;
                r0 = 0
                S.C2057e.d(r2, r3, r4, r0)
                return
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                r0 = this;
                O1.n r0 = O1.n.Ltr
                if (r4 != r0) goto L9
                r0 = 0
                S.C2057e.d(r2, r3, r5, r0)
                return
            L9:
                r0 = 1
                S.C2057e.d(r2, r3, r5, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#SpaceAround"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements S.C2057e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18742a;

        public h() {
                r1 = this;
                r1.<init>()
                r0 = 0
                float r0 = (float) r0
                r1.f18742a = r0
                return
        }

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
                r0 = this;
                float r0 = r0.f18742a
                return r0
        }

        @Override // S.C2057e.m
        public final void b(O1.c r1, int r2, int[] r3, int[] r4) {
                r0 = this;
                r0 = 0
                S.C2057e.e(r2, r3, r4, r0)
                return
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                r0 = this;
                O1.n r0 = O1.n.Ltr
                if (r4 != r0) goto L9
                r0 = 0
                S.C2057e.e(r2, r3, r5, r0)
                return
            L9:
                r0 = 1
                S.C2057e.e(r2, r3, r5, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#SpaceBetween"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements S.C2057e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18743a;

        public i() {
                r1 = this;
                r1.<init>()
                r0 = 0
                float r0 = (float) r0
                r1.f18743a = r0
                return
        }

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
                r0 = this;
                float r0 = r0.f18743a
                return r0
        }

        @Override // S.C2057e.m
        public final void b(O1.c r1, int r2, int[] r3, int[] r4) {
                r0 = this;
                r0 = 0
                S.C2057e.f(r2, r3, r4, r0)
                return
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                r0 = this;
                O1.n r0 = O1.n.Ltr
                if (r4 != r0) goto L9
                r0 = 0
                S.C2057e.f(r2, r3, r5, r0)
                return
            L9:
                r0 = 1
                S.C2057e.f(r2, r3, r5, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#SpaceEvenly"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements S.C2057e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f18744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f18745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.p<java.lang.Integer, O1.n, java.lang.Integer> f18746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f18747d;

        public j() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public j(float r1, boolean r2, p308oi.p r3) {
                r0 = this;
                r0.<init>()
                r0.f18744a = r1
                r0.f18745b = r2
                r0.f18746c = r3
                r0.f18747d = r1
                return
        }

        @Override // S.C2057e.InterfaceC0196e, S.C2057e.m
        public final float a() {
                r0 = this;
                float r0 = r0.f18747d
                return r0
        }

        @Override // S.C2057e.m
        public final void b(O1.c r7, int r8, int[] r9, int[] r10) {
                r6 = this;
                O1.n r4 = O1.n.Ltr
                r0 = r6
                r1 = r7
                r2 = r8
                r3 = r9
                r5 = r10
                r0.c(r1, r2, r3, r4, r5)
                return
        }

        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c r11, int r12, int[] r13, O1.n r14, int[] r15) {
                r10 = this;
                r0 = -1
                r1 = 1
                int r2 = r13.length
                if (r2 != 0) goto L7
                goto L83
            L7:
                float r2 = r10.f18744a
                int r11 = r11.x0(r2)
                boolean r2 = r10.f18745b
                r3 = 0
                if (r2 == 0) goto L18
                O1.n r2 = O1.n.Rtl
                if (r14 != r2) goto L18
                r2 = r1
                goto L19
            L18:
                r2 = r3
            L19:
                S.e$k r4 = S.C2057e.f18731a
                if (r2 != 0) goto L42
                int r0 = r13.length
                r2 = r3
                r4 = r2
                r5 = r4
                r6 = r5
            L22:
                if (r2 >= r0) goto L63
                r5 = r13[r2]
                int r7 = r6 + 1
                int r8 = r12 - r5
                int r4 = java.lang.Math.min(r4, r8)
                r15[r6] = r4
                int r4 = r12 - r4
                int r4 = r4 - r5
                int r4 = java.lang.Math.min(r11, r4)
                r6 = r15[r6]
                int r6 = r6 + r5
                int r5 = r6 + r4
                int r2 = r2 + r1
                r6 = r5
                r5 = r4
                r4 = r6
                r6 = r7
                goto L22
            L42:
                int r2 = r13.length
                int r2 = r2 - r1
                r4 = r3
                r5 = r4
            L46:
                if (r0 >= r2) goto L63
                r5 = r13[r2]
                int r6 = r12 - r5
                int r4 = java.lang.Math.min(r4, r6)
                r15[r2] = r4
                int r4 = r12 - r4
                int r4 = r4 - r5
                int r4 = java.lang.Math.min(r11, r4)
                r6 = r15[r2]
                int r6 = r6 + r5
                int r5 = r6 + r4
                int r2 = r2 + r0
                r9 = r5
                r5 = r4
                r4 = r9
                goto L46
            L63:
                int r4 = r4 - r5
                oi.p<java.lang.Integer, O1.n, java.lang.Integer> r10 = r10.f18746c
                if (r10 == 0) goto L83
                if (r4 >= r12) goto L83
                int r12 = r12 - r4
                java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
                java.lang.Object r10 = r10.invoke(r11, r14)
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                int r11 = r15.length
            L7a:
                if (r3 >= r11) goto L83
                r12 = r15[r3]
                int r12 = r12 + r10
                r15[r3] = r12
                int r3 = r3 + r1
                goto L7a
            L83:
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L28
            L3:
                boolean r0 = r3 instanceof S.C2057e.j
                if (r0 != 0) goto L8
                goto L26
            L8:
                S.e$j r3 = (S.C2057e.j) r3
                float r0 = r3.f18744a
                float r1 = r2.f18744a
                boolean r0 = O1.f.e(r1, r0)
                if (r0 != 0) goto L15
                goto L26
            L15:
                boolean r0 = r2.f18745b
                boolean r1 = r3.f18745b
                if (r0 == r1) goto L1c
                goto L26
            L1c:
                oi.p<java.lang.Integer, O1.n, java.lang.Integer> r2 = r2.f18746c
                oi.p<java.lang.Integer, O1.n, java.lang.Integer> r3 = r3.f18746c
                boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
                if (r2 != 0) goto L28
            L26:
                r2 = 0
                return r2
            L28:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                float r0 = r3.f18744a
                int r0 = java.lang.Float.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.f18745b
                int r0 = F9.j.b(r0, r1, r2)
                oi.p<java.lang.Integer, O1.n, java.lang.Integer> r3 = r3.f18746c
                if (r3 != 0) goto L15
                r3 = 0
                goto L19
            L15:
                int r3 = r3.hashCode()
            L19:
                int r0 = r0 + r3
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                boolean r1 = r3.f18745b
                if (r1 == 0) goto Lc
                java.lang.String r1 = ""
                goto Le
            Lc:
                java.lang.String r1 = "Absolute"
            Le:
                r0.append(r1)
                java.lang.String r1 = "Arrangement#spacedAligned("
                r0.append(r1)
                float r1 = r3.f18744a
                java.lang.String r2 = ", "
                J3.C1358q.e(r1, r2, r0)
                oi.p<java.lang.Integer, O1.n, java.lang.Integer> r3 = r3.f18746c
                r0.append(r3)
                r3 = 41
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    /* JADX INFO: renamed from: S.e$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements S.C2057e.InterfaceC0196e {
        @Override // S.C2057e.InterfaceC0196e
        public final void c(O1.c r1, int r2, int[] r3, O1.n r4, int[] r5) {
                r0 = this;
                O1.n r0 = O1.n.Ltr
                if (r4 != r0) goto L9
                r0 = 0
                S.C2057e.b(r3, r5, r0)
                return
            L9:
                r0 = 1
                S.C2057e.c(r2, r3, r5, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#Start"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements S.C2057e.m {
        @Override // S.C2057e.m
        public final void b(O1.c r1, int r2, int[] r3, int[] r4) {
                r0 = this;
                r0 = 0
                S.C2057e.b(r3, r4, r0)
                return
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Arrangement#Top"
                return r0
        }
    }

    /* JADX INFO: renamed from: S.e$m */
    /* JADX INFO: compiled from: MusicApp */
    public interface m {
        default float a() {
                r0 = this;
                r0 = 0
                float r0 = (float) r0
                return r0
        }

        void b(O1.c r1, int r2, int[] r3, int[] r4);
    }

    static {
            S.e$k r0 = new S.e$k
            r0.<init>()
            S.C2057e.f18731a = r0
            S.e$d r0 = new S.e$d
            r0.<init>()
            S.C2057e.f18732b = r0
            S.e$l r0 = new S.e$l
            r0.<init>()
            S.C2057e.f18733c = r0
            S.e$b r0 = new S.e$b
            r0.<init>()
            S.C2057e.f18734d = r0
            S.e$c r0 = new S.e$c
            r0.<init>()
            S.C2057e.f18735e = r0
            S.e$i r0 = new S.e$i
            r0.<init>()
            S.C2057e.f18736f = r0
            S.e$h r0 = new S.e$h
            r0.<init>()
            S.C2057e.f18737g = r0
            S.e$g r0 = new S.e$g
            r0.<init>()
            return
    }

    public static void a(int r5, int[] r6, int[] r7, boolean r8) {
            int r0 = r6.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r6[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r5 = r5 - r3
            float r5 = (float) r5
            r0 = 2
            float r0 = (float) r0
            float r5 = r5 / r0
            if (r8 != 0) goto L27
            int r8 = r6.length
            r0 = r1
        L15:
            if (r1 >= r8) goto L3a
            r2 = r6[r1]
            int r3 = r0 + 1
            int r4 = java.lang.Math.round(r5)
            r7[r0] = r4
            float r0 = (float) r2
            float r5 = r5 + r0
            int r1 = r1 + 1
            r0 = r3
            goto L15
        L27:
            int r8 = r6.length
            int r8 = r8 + (-1)
        L2a:
            r0 = -1
            if (r0 >= r8) goto L3a
            r0 = r6[r8]
            int r1 = java.lang.Math.round(r5)
            r7[r8] = r1
            float r0 = (float) r0
            float r5 = r5 + r0
            int r8 = r8 + (-1)
            goto L2a
        L3a:
            return
    }

    public static void b(int[] r5, int[] r6, boolean r7) {
            r0 = 0
            if (r7 != 0) goto L13
            int r7 = r5.length
            r1 = r0
            r2 = r1
        L6:
            if (r0 >= r7) goto L21
            r3 = r5[r0]
            int r4 = r1 + 1
            r6[r1] = r2
            int r2 = r2 + r3
            int r0 = r0 + 1
            r1 = r4
            goto L6
        L13:
            int r7 = r5.length
            int r7 = r7 + (-1)
        L16:
            r1 = -1
            if (r1 >= r7) goto L21
            r1 = r5[r7]
            r6[r7] = r0
            int r0 = r0 + r1
            int r7 = r7 + (-1)
            goto L16
        L21:
            return
    }

    public static void c(int r5, int[] r6, int[] r7, boolean r8) {
            int r0 = r6.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r6[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r5 = r5 - r3
            if (r8 != 0) goto L1e
            int r8 = r6.length
            r0 = r1
        L11:
            if (r1 >= r8) goto L2c
            r2 = r6[r1]
            int r3 = r0 + 1
            r7[r0] = r5
            int r5 = r5 + r2
            int r1 = r1 + 1
            r0 = r3
            goto L11
        L1e:
            int r8 = r6.length
            int r8 = r8 + (-1)
        L21:
            r0 = -1
            if (r0 >= r8) goto L2c
            r0 = r6[r8]
            r7[r8] = r5
            int r5 = r5 + r0
            int r8 = r8 + (-1)
            goto L21
        L2c:
            return
    }

    public static void d(int r6, int[] r7, int[] r8, boolean r9) {
            int r0 = r7.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r7[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r0 = r7.length
            if (r0 != 0) goto L11
            r6 = 0
            goto L16
        L11:
            int r6 = r6 - r3
            float r6 = (float) r6
            int r0 = r7.length
            float r0 = (float) r0
            float r6 = r6 / r0
        L16:
            r0 = 2
            float r0 = (float) r0
            float r0 = r6 / r0
            if (r9 != 0) goto L31
            int r9 = r7.length
            r2 = r1
        L1e:
            if (r1 >= r9) goto L45
            r3 = r7[r1]
            int r4 = r2 + 1
            int r5 = java.lang.Math.round(r0)
            r8[r2] = r5
            float r2 = (float) r3
            float r2 = r2 + r6
            float r0 = r0 + r2
            int r1 = r1 + 1
            r2 = r4
            goto L1e
        L31:
            int r9 = r7.length
            int r9 = r9 + (-1)
        L34:
            r1 = -1
            if (r1 >= r9) goto L45
            r1 = r7[r9]
            int r2 = java.lang.Math.round(r0)
            r8[r9] = r2
            float r1 = (float) r1
            float r1 = r1 + r6
            float r0 = r0 + r1
            int r9 = r9 + (-1)
            goto L34
        L45:
            return
    }

    public static void e(int r6, int[] r7, int[] r8, boolean r9) {
            int r0 = r7.length
            if (r0 != 0) goto L4
            goto L4d
        L4:
            int r0 = r7.length
            r1 = 0
            r2 = r1
            r3 = r2
        L8:
            if (r2 >= r0) goto L10
            r4 = r7[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L8
        L10:
            int r0 = r7.length
            r2 = 1
            int r0 = r0 - r2
            int r0 = java.lang.Math.max(r0, r2)
            int r6 = r6 - r3
            float r6 = (float) r6
            float r0 = (float) r0
            float r6 = r6 / r0
            if (r9 == 0) goto L22
            int r0 = r7.length
            if (r0 != r2) goto L22
            r0 = r6
            goto L23
        L22:
            r0 = 0
        L23:
            if (r9 != 0) goto L3a
            int r9 = r7.length
            r2 = r1
        L27:
            if (r1 >= r9) goto L4d
            r3 = r7[r1]
            int r4 = r2 + 1
            int r5 = java.lang.Math.round(r0)
            r8[r2] = r5
            float r2 = (float) r3
            float r2 = r2 + r6
            float r0 = r0 + r2
            int r1 = r1 + 1
            r2 = r4
            goto L27
        L3a:
            int r9 = r7.length
            int r9 = r9 - r2
        L3c:
            r1 = -1
            if (r1 >= r9) goto L4d
            r1 = r7[r9]
            int r2 = java.lang.Math.round(r0)
            r8[r9] = r2
            float r1 = (float) r1
            float r1 = r1 + r6
            float r0 = r0 + r1
            int r9 = r9 + (-1)
            goto L3c
        L4d:
            return
    }

    public static void f(int r6, int[] r7, int[] r8, boolean r9) {
            int r0 = r7.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto Lc
            r4 = r7[r2]
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        Lc:
            int r6 = r6 - r3
            float r6 = (float) r6
            int r0 = r7.length
            int r0 = r0 + 1
            float r0 = (float) r0
            float r6 = r6 / r0
            if (r9 != 0) goto L2b
            int r9 = r7.length
            r2 = r6
            r0 = r1
        L18:
            if (r1 >= r9) goto L40
            r3 = r7[r1]
            int r4 = r0 + 1
            int r5 = java.lang.Math.round(r2)
            r8[r0] = r5
            float r0 = (float) r3
            float r0 = r0 + r6
            float r2 = r2 + r0
            int r1 = r1 + 1
            r0 = r4
            goto L18
        L2b:
            int r9 = r7.length
            int r9 = r9 + (-1)
            r0 = r6
        L2f:
            r1 = -1
            if (r1 >= r9) goto L40
            r1 = r7[r9]
            int r2 = java.lang.Math.round(r0)
            r8[r9] = r2
            float r1 = (float) r1
            float r1 = r1 + r6
            float r0 = r0 + r1
            int r9 = r9 + (-1)
            goto L2f
        L40:
            return
    }

    public static S.C2057e.j g(float r3) {
            S.e$j r0 = new S.e$j
            Ck.g0 r1 = new Ck.g0
            r2 = 1
            r1.<init>(r2)
            r2 = 1
            r0.<init>(r3, r2, r1)
            return r0
    }
}
