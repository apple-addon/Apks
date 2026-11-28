package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p087dj.c f56896c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.d f56897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient p087dj.c f56898b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p087dj.c a(p087dj.f r4) {
                java.lang.String r0 = "shortName"
                kotlin.jvm.internal.l.g(r4, r0)
                dj.c r0 = new dj.c
                dj.d r1 = new dj.d
                java.lang.String r2 = r4.e()
                java.lang.String r3 = "asString(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                dj.c r3 = p087dj.c.f56896c
                dj.d r3 = r3.f56897a
                r1.<init>(r2, r3, r4)
                r0.<init>(r1)
                return r0
        }
    }

    static {
            dj.c r0 = new dj.c
            java.lang.String r1 = ""
            r0.<init>(r1)
            p087dj.c.f56896c = r0
            return
    }

    public c(p087dj.d r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f56897a = r2
            return
    }

    public c(p087dj.d r1, p087dj.c r2) {
            r0 = this;
            r0.<init>()
            r0.f56897a = r1
            r0.f56898b = r2
            return
    }

    public c(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            dj.d r0 = new dj.d
            r0.<init>(r1, r2)
            r1.f56897a = r0
            return
    }

    public final p087dj.c a(p087dj.f r3) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.c r0 = new dj.c
            dj.d r1 = r2.f56897a
            dj.d r3 = r1.a(r3)
            r0.<init>(r3, r2)
            return r0
    }

    public final p087dj.c b() {
            r4 = this;
            dj.c r0 = r4.f56898b
            if (r0 == 0) goto L5
            return r0
        L5:
            dj.d r0 = r4.f56897a
            boolean r1 = r0.c()
            java.lang.String r2 = "root"
            if (r1 != 0) goto L30
            dj.c r1 = new dj.c
            dj.d r3 = r0.f56902c
            if (r3 == 0) goto L16
            goto L24
        L16:
            boolean r3 = r0.c()
            if (r3 != 0) goto L2a
            r0.b()
            dj.d r3 = r0.f56902c
            kotlin.jvm.internal.l.d(r3)
        L24:
            r1.<init>(r3)
            r4.f56898b = r1
            return r1
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r2)
            throw r4
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r2)
            throw r4
    }

    public final boolean c(p087dj.f r9) {
            r8 = this;
            java.lang.String r0 = "segment"
            kotlin.jvm.internal.l.g(r9, r0)
            dj.d r8 = r8.f56897a
            r8.getClass()
            boolean r0 = r8.c()
            r1 = 0
            if (r0 == 0) goto L12
            goto L3f
        L12:
            r0 = 46
            r2 = 6
            java.lang.String r3 = r8.f56900a
            int r0 = Gj.A.N(r3, r0, r1, r2)
            r2 = -1
            if (r0 != r2) goto L22
            int r0 = r3.length()
        L22:
            r4 = r0
            java.lang.String r6 = r9.e()
            java.lang.String r9 = "asString(...)"
            kotlin.jvm.internal.l.f(r6, r9)
            int r9 = r6.length()
            if (r4 != r9) goto L3f
            r2 = 0
            r3 = 0
            java.lang.String r5 = r8.f56900a
            r7 = 0
            boolean r8 = Gj.w.z(r2, r3, r4, r5, r6, r7)
            if (r8 == 0) goto L3f
            r8 = 1
            return r8
        L3f:
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p087dj.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            dj.c r4 = (p087dj.c) r4
            dj.d r4 = r4.f56897a
            dj.d r3 = r3.f56897a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.f56900a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            dj.d r0 = r0.f56897a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
