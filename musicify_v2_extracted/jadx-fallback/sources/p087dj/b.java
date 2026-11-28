package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f56893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p087dj.c f56894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f56895c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p087dj.b a(java.lang.String r7, boolean r8) {
                java.lang.String r0 = "string"
                kotlin.jvm.internal.l.g(r7, r0)
                r0 = 96
                r1 = 0
                r2 = 6
                int r0 = Gj.A.N(r7, r0, r1, r2)
                r2 = -1
                if (r0 != r2) goto L14
                int r0 = r7.length()
            L14:
                r3 = 4
                java.lang.String r4 = "/"
                int r0 = Gj.A.S(r7, r4, r0, r3)
                java.lang.String r3 = "`"
                java.lang.String r4 = ""
                if (r0 != r2) goto L26
                java.lang.String r7 = Gj.w.B(r7, r3, r4)
                goto L45
            L26:
                java.lang.String r1 = r7.substring(r1, r0)
                java.lang.String r2 = "substring(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                r5 = 47
                r6 = 46
                java.lang.String r1 = Gj.w.C(r1, r5, r6)
                int r0 = r0 + 1
                java.lang.String r7 = r7.substring(r0)
                kotlin.jvm.internal.l.f(r7, r2)
                java.lang.String r7 = Gj.w.B(r7, r3, r4)
                r4 = r1
            L45:
                dj.b r0 = new dj.b
                dj.c r1 = new dj.c
                r1.<init>(r4)
                dj.c r2 = new dj.c
                r2.<init>(r7)
                r0.<init>(r1, r2, r8)
                return r0
        }

        public static p087dj.b b(p087dj.c r2) {
                java.lang.String r0 = "topLevelFqName"
                kotlin.jvm.internal.l.g(r2, r0)
                dj.b r0 = new dj.b
                dj.c r1 = r2.b()
                dj.d r2 = r2.f56897a
                dj.f r2 = r2.f()
                r0.<init>(r1, r2)
                return r0
        }
    }

    public b(p087dj.c r2, p087dj.c r3, boolean r4) {
            r1 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "relativeClassName"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f56893a = r2
            r1.f56894b = r3
            r1.f56895c = r4
            dj.d r1 = r3.f56897a
            r1.c()
            return
    }

    public b(p087dj.c r2, p087dj.f r3) {
            r1 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "topLevelName"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.c r0 = p087dj.c.f56896c
            dj.c r3 = dj.c.a.a(r3)
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public static final java.lang.String c(p087dj.c r2) {
            dj.d r2 = r2.f56897a
            java.lang.String r2 = r2.f56900a
            r0 = 47
            boolean r0 = Gj.A.G(r2, r0)
            if (r0 == 0) goto L14
            java.lang.String r0 = "`"
            r1 = 96
            java.lang.String r2 = J3.J.c(r1, r0, r2)
        L14:
            return r2
    }

    public final p087dj.c a() {
            r3 = this;
            dj.c r0 = r3.f56893a
            dj.d r1 = r0.f56897a
            boolean r1 = r1.c()
            dj.c r3 = r3.f56894b
            if (r1 == 0) goto Ld
            return r3
        Ld:
            dj.c r1 = new dj.c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.f56900a
            r2.append(r0)
            r0 = 46
            r2.append(r0)
            dj.d r3 = r3.f56897a
            java.lang.String r3 = r3.f56900a
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            r1.<init>(r3)
            return r1
    }

    public final java.lang.String b() {
            r4 = this;
            dj.c r0 = r4.f56893a
            dj.d r1 = r0.f56897a
            boolean r1 = r1.c()
            dj.c r4 = r4.f56894b
            if (r1 == 0) goto L11
            java.lang.String r4 = c(r4)
            return r4
        L11:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.f56900a
            r2 = 46
            r3 = 47
            java.lang.String r0 = Gj.w.C(r0, r2, r3)
            r1.append(r0)
            java.lang.String r0 = "/"
            r1.append(r0)
            java.lang.String r4 = c(r4)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            return r4
    }

    public final p087dj.b d(p087dj.f r3) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.b r0 = new dj.b
            dj.c r1 = r2.f56894b
            dj.c r3 = r1.a(r3)
            boolean r1 = r2.f56895c
            dj.c r2 = r2.f56893a
            r0.<init>(r2, r3, r1)
            return r0
    }

    public final p087dj.b e() {
            r3 = this;
            dj.c r0 = r3.f56894b
            dj.c r0 = r0.b()
            dj.d r1 = r0.f56897a
            boolean r1 = r1.c()
            if (r1 != 0) goto L18
            dj.b r1 = new dj.b
            dj.c r2 = r3.f56893a
            boolean r3 = r3.f56895c
            r1.<init>(r2, r0, r3)
            return r1
        L18:
            r3 = 0
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p087dj.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            dj.b r5 = (p087dj.b) r5
            dj.c r1 = r5.f56893a
            dj.c r3 = r4.f56893a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            dj.c r1 = r4.f56894b
            dj.c r3 = r5.f56894b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r4 = r4.f56895c
            boolean r5 = r5.f56895c
            if (r4 == r5) goto L29
            return r2
        L29:
            return r0
    }

    public final p087dj.f f() {
            r0 = this;
            dj.c r0 = r0.f56894b
            dj.d r0 = r0.f56897a
            dj.f r0 = r0.f()
            return r0
    }

    public final boolean g() {
            r0 = this;
            dj.c r0 = r0.f56894b
            dj.c r0 = r0.b()
            dj.d r0 = r0.f56897a
            boolean r0 = r0.c()
            r0 = r0 ^ 1
            return r0
    }

    public final int hashCode() {
            r2 = this;
            dj.c r0 = r2.f56893a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            dj.c r1 = r2.f56894b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r2 = r2.f56895c
            int r2 = java.lang.Boolean.hashCode(r2)
            int r2 = r2 + r1
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            dj.c r0 = r2.f56893a
            dj.d r0 = r0.f56897a
            boolean r0 = r0.c()
            if (r0 == 0) goto L1d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "/"
            r0.<init>(r1)
            java.lang.String r2 = r2.b()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
        L1d:
            java.lang.String r2 = r2.b()
            return r2
    }
}
