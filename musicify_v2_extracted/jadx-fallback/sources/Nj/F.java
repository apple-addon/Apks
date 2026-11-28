package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F extends p108ei.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Nj.F.a f13563b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f13564a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<Nj.F> {
    }

    static {
            Nj.F$a r0 = new Nj.F$a
            r0.<init>()
            Nj.F.f13563b = r0
            return
    }

    public F(java.lang.String r2) {
            r1 = this;
            Nj.F$a r0 = Nj.F.f13563b
            r1.<init>(r0)
            r1.f13564a = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Nj.F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Nj.F r4 = (Nj.F) r4
            java.lang.String r3 = r3.f13564a
            java.lang.String r4 = r4.f13564a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f13564a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CoroutineName("
            r0.<init>(r1)
            java.lang.String r2 = r2.f13564a
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
