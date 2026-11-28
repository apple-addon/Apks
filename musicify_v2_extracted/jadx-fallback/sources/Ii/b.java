package Ii;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Ei.q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ii.b f7827d = null;

    static {
            Ii.b r0 = new Ii.b
            java.lang.String r1 = "protected_and_package"
            r2 = 1
            r0.<init>(r1, r2)
            Ii.b.f7827d = r0
            return
    }

    @Override // Ei.q0
    public final java.lang.Integer b(Ei.q0 r3) {
            r2 = this;
            java.lang.String r0 = "visibility"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r2 = r2.equals(r3)
            r0 = 0
            if (r2 == 0) goto L11
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            return r2
        L11:
            Ei.p0$b r2 = Ei.p0.b.f3444d
            if (r3 != r2) goto L17
            r2 = 0
            return r2
        L17:
            ci.c r2 = Ei.p0.f3442a
            Ei.p0$e r2 = Ei.p0.e.f3447d
            r1 = 1
            if (r3 == r2) goto L22
            Ei.p0$f r2 = Ei.p0.f.f3448d
            if (r3 != r2) goto L23
        L22:
            r0 = r1
        L23:
            if (r0 == 0) goto L2a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            return r2
        L2a:
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }

    @Override // Ei.q0
    public final java.lang.String s() {
            r0 = this;
            java.lang.String r0 = "protected/*protected and package*/"
            return r0
    }

    @Override // Ei.q0
    public final Ei.q0 u() {
            r0 = this;
            Ei.p0$g r0 = Ei.p0.g.f3449d
            return r0
    }
}
