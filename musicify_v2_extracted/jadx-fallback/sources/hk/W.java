package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Set<p088dk.e> f59326a = null;

    static {
            r0 = 4
            dk.e[] r0 = new p088dk.e[r0]
            fk.F r1 = fk.u0.f58359b
            r2 = 0
            r0[r2] = r1
            fk.F r1 = fk.x0.f58374b
            r2 = 1
            r0[r2] = r1
            fk.F r1 = fk.r0.f58349b
            r2 = 2
            r0[r2] = r1
            fk.F r1 = fk.A0.f58259b
            r2 = 3
            r0[r2] = r1
            java.util.Set r0 = p042bi.n.q0(r0)
            hk.W.f59326a = r0
            return
    }

    public static final boolean a(p088dk.e r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = r1.isInline()
            if (r0 == 0) goto L15
            java.util.Set<dk.e> r0 = hk.W.f59326a
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L15
            r1 = 1
            return r1
        L15:
            r1 = 0
            return r1
    }
}
