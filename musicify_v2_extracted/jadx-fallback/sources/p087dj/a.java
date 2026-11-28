package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f56891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p087dj.f f56892b;

    static {
            dj.f r0 = p087dj.h.f56914f
            dj.c r1 = p087dj.c.f56896c
            dj.c.a.a(r0)
            return
    }

    public a(p087dj.c r2, p087dj.f r3) {
            r1 = this;
            java.lang.String r0 = "packageName"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f56891a = r2
            r1.f56892b = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1e
        L3:
            boolean r0 = r3 instanceof p087dj.a
            if (r0 != 0) goto L8
            goto L20
        L8:
            dj.a r3 = (p087dj.a) r3
            dj.c r0 = r3.f56891a
            dj.c r1 = r2.f56891a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L20
            dj.f r2 = r2.f56892b
            dj.f r3 = r3.f56892b
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L20
        L1e:
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            dj.c r0 = r1.f56891a
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            int r0 = r0 * 961
            dj.f r1 = r1.f56892b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            dj.c r1 = r4.f56891a
            dj.d r1 = r1.f56897a
            java.lang.String r1 = r1.f56900a
            r2 = 46
            r3 = 47
            java.lang.String r1 = Gj.w.C(r1, r2, r3)
            r0.append(r1)
            java.lang.String r1 = "/"
            r0.append(r1)
            dj.f r4 = r4.f56892b
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
    }
}
