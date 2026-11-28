package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.T f77015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ei.f0 f77016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<p426uj.d0> f77017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Map<Ei.g0, p426uj.d0> f77018d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p426uj.T a(p426uj.T r3, Ei.f0 r4, java.util.List r5) {
                java.lang.String r0 = "typeAliasDescriptor"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "arguments"
                kotlin.jvm.internal.l.g(r5, r0)
                uj.Y r0 = r4.i()
                java.util.List r0 = r0.getParameters()
                java.lang.String r1 = "getParameters(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r2 = 10
                int r2 = p042bi.p.A(r0, r2)
                r1.<init>(r2)
                java.util.Iterator r0 = r0.iterator()
            L28:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L3c
                java.lang.Object r2 = r0.next()
                Ei.g0 r2 = (Ei.g0) r2
                Ei.g0 r2 = r2.a()
                r1.add(r2)
                goto L28
            L3c:
                r0 = r5
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                java.util.ArrayList r0 = p042bi.v.U0(r1, r0)
                java.util.Map r0 = p042bi.H.y(r0)
                uj.T r1 = new uj.T
                r1.<init>(r3, r4, r5, r0)
                return r1
        }
    }

    public T(p426uj.T r1, Ei.f0 r2, java.util.List r3, java.util.Map r4) {
            r0 = this;
            r0.<init>()
            r0.f77015a = r1
            r0.f77016b = r2
            r0.f77017c = r3
            r0.f77018d = r4
            return
    }

    public final boolean a(Ei.f0 r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.f0 r0 = r1.f77016b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L1c
            r0 = 0
            uj.T r1 = r1.f77015a
            if (r1 == 0) goto L17
            boolean r1 = r1.a(r2)
            goto L18
        L17:
            r1 = r0
        L18:
            if (r1 == 0) goto L1b
            goto L1c
        L1b:
            return r0
        L1c:
            r1 = 1
            return r1
    }
}
