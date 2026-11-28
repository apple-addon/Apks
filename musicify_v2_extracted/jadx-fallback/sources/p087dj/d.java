package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p087dj.f f56899e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f56900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient p087dj.c f56901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient p087dj.d f56902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient p087dj.f f56903d;

    static {
            java.lang.String r0 = "<root>"
            dj.f r0 = p087dj.f.q(r0)
            p087dj.d.f56899e = r0
            java.lang.String r0 = "\\."
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r1 = "compile(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public d(p087dj.c r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "safe"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f56900a = r3
            r1.f56901b = r2
            return
    }

    public d(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f56900a = r1
            return
    }

    public d(java.lang.String r1, p087dj.d r2, p087dj.f r3) {
            r0 = this;
            r0.<init>()
            r0.f56900a = r1
            r0.f56902c = r2
            r0.f56903d = r3
            return
    }

    public static final java.util.List<p087dj.f> e(p087dj.d r1) {
            boolean r0 = r1.c()
            if (r0 == 0) goto Lc
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            return r1
        Lc:
            dj.d r0 = r1.f56902c
            if (r0 == 0) goto L11
            goto L1f
        L11:
            boolean r0 = r1.c()
            if (r0 != 0) goto L2b
            r1.b()
            dj.d r0 = r1.f56902c
            kotlin.jvm.internal.l.d(r0)
        L1f:
            java.util.List r0 = e(r0)
            dj.f r1 = r1.f()
            r0.add(r1)
            return r0
        L2b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "root"
            r1.<init>(r0)
            throw r1
    }

    public final p087dj.d a(p087dj.f r3) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r2.c()
            if (r0 == 0) goto L10
            java.lang.String r0 = r3.e()
            goto L2a
        L10:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.f56900a
            r0.append(r1)
            r1 = 46
            r0.append(r1)
            java.lang.String r1 = r3.e()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L2a:
            kotlin.jvm.internal.l.d(r0)
            dj.d r1 = new dj.d
            r1.<init>(r0, r2, r3)
            return r1
    }

    public final void b() {
            r7 = this;
            java.lang.String r0 = r7.f56900a
            int r1 = r0.length()
            int r1 = r1 + (-1)
            r2 = 0
            r3 = r2
        La:
            r4 = -1
            if (r1 < 0) goto L27
            char r5 = r0.charAt(r1)
            r6 = 46
            if (r5 != r6) goto L18
            if (r3 != 0) goto L18
            goto L28
        L18:
            r6 = 96
            if (r5 != r6) goto L1f
            r3 = r3 ^ 1
            goto L25
        L1f:
            r6 = 92
            if (r5 != r6) goto L25
            int r1 = r1 + (-1)
        L25:
            int r1 = r1 + r4
            goto La
        L27:
            r1 = r4
        L28:
            if (r1 < 0) goto L4a
            int r3 = r1 + 1
            java.lang.String r3 = r0.substring(r3)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            dj.f r3 = p087dj.f.n(r3)
            r7.f56903d = r3
            dj.d r3 = new dj.d
            java.lang.String r0 = r0.substring(r2, r1)
            kotlin.jvm.internal.l.f(r0, r4)
            r3.<init>(r0)
            r7.f56902c = r3
            return
        L4a:
            dj.f r0 = p087dj.f.n(r0)
            r7.f56903d = r0
            dj.c r0 = p087dj.c.f56896c
            dj.d r0 = r0.f56897a
            r7.f56902c = r0
            return
    }

    public final boolean c() {
            r0 = this;
            java.lang.String r0 = r0.f56900a
            int r0 = r0.length()
            if (r0 != 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public final boolean d() {
            r3 = this;
            dj.c r0 = r3.f56901b
            if (r0 != 0) goto L12
            java.lang.String r3 = r3.f56900a
            r0 = 60
            r1 = 0
            r2 = 6
            int r3 = Gj.A.N(r3, r0, r1, r2)
            if (r3 >= 0) goto L11
            goto L12
        L11:
            return r1
        L12:
            r3 = 1
            return r3
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p087dj.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            dj.d r4 = (p087dj.d) r4
            java.lang.String r4 = r4.f56900a
            java.lang.String r3 = r3.f56900a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final p087dj.f f() {
            r1 = this;
            dj.f r0 = r1.f56903d
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = r1.c()
            if (r0 != 0) goto L14
            r1.b()
            dj.f r1 = r1.f56903d
            kotlin.jvm.internal.l.d(r1)
            return r1
        L14:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "root"
            r1.<init>(r0)
            throw r1
    }

    public final p087dj.c g() {
            r1 = this;
            dj.c r0 = r1.f56901b
            if (r0 != 0) goto Lb
            dj.c r0 = new dj.c
            r0.<init>(r1)
            r1.f56901b = r0
        Lb:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f56900a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            boolean r0 = r1.c()
            if (r0 == 0) goto L12
            dj.f r1 = p087dj.d.f56899e
            java.lang.String r1 = r1.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        L12:
            java.lang.String r1 = r1.f56900a
            return r1
    }
}
