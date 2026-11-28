package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final O4.Q f14693a = null;

    static {
            O4.Q r0 = new O4.Q
            r0.<init>()
            O4.Q.f14693a = r0
            return
    }

    public Q() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final O4.C1812w a(android.view.View r3) {
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            O4.Q r0 = O4.Q.f14693a
            r0.getClass()
            E1.K r0 = new E1.K
            r1 = 2
            r0.<init>(r1)
            Fj.i r0 = Fj.p.x(r0, r3)
            I.d1 r1 = new I.d1
            r2 = 2
            r1.<init>(r2)
            Fj.e r0 = Fj.t.I(r0, r1)
            java.lang.Object r0 = Fj.t.E(r0)
            O4.w r0 = (O4.C1812w) r0
            if (r0 == 0) goto L27
            return r0
        L27:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "View "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " does not have a NavController set"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }
}
