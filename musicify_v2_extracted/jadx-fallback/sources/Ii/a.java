package Ii;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Ei.q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ii.a f7826d = null;

    static {
            Ii.a r0 = new Ii.a
            java.lang.String r1 = "package"
            r2 = 0
            r0.<init>(r1, r2)
            Ii.a.f7826d = r0
            return
    }

    @Override // Ei.q0
    public final java.lang.Integer b(Ei.q0 r2) {
            r1 = this;
            java.lang.String r0 = "visibility"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r1 != r2) goto Ld
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        Ld:
            ci.c r1 = Ei.p0.f3442a
            Ei.p0$e r1 = Ei.p0.e.f3447d
            if (r2 == r1) goto L1e
            Ei.p0$f r1 = Ei.p0.f.f3448d
            if (r2 != r1) goto L18
            goto L1e
        L18:
            r1 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L1e:
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }

    @Override // Ei.q0
    public final java.lang.String s() {
            r0 = this;
            java.lang.String r0 = "public/*package*/"
            return r0
    }

    @Override // Ei.q0
    public final Ei.q0 u() {
            r0 = this;
            Ei.p0$g r0 = Ei.p0.g.f3449d
            return r0
    }
}
