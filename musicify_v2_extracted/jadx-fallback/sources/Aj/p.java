package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements Aj.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Aj.p f529a = null;

    static {
            Aj.p r0 = new Aj.p
            r0.<init>()
            Aj.p.f529a = r0
            return
    }

    @Override // Aj.f
    public final java.lang.String a(Pi.e r1) {
            r0 = this;
            java.lang.String r0 = Aj.f.a.a(r0, r1)
            return r0
    }

    @Override // Aj.f
    public final boolean b(Pi.e r2) {
            r1 = this;
            java.util.List r1 = r2.g()
            java.lang.String r2 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L19
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L19
            goto L3b
        L19:
            java.util.Iterator r1 = r1.iterator()
        L1d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r1.next()
            Ei.n0 r2 = (Ei.n0) r2
            kotlin.jvm.internal.l.d(r2)
            boolean r0 = p232kj.d.a(r2)
            if (r0 != 0) goto L39
            uj.z r2 = r2.t0()
            if (r2 != 0) goto L39
            goto L1d
        L39:
            r1 = 0
            return r1
        L3b:
            r1 = 1
            return r1
    }

    @Override // Aj.f
    public final java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = "should not have varargs or parameters with default values"
            return r0
    }
}
