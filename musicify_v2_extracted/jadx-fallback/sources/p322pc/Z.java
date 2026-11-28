package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z implements p308oi.q<p135g3.k, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<java.lang.Object, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f68455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f68456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O1.f f68457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List<java.lang.Object> f68459e;

    public Z(p308oi.q<java.lang.Object, ? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r1, java.lang.Object r2, O1.f r3, int r4, java.util.List<java.lang.Object> r5) {
            r0 = this;
            r0.<init>()
            r0.f68455a = r1
            r0.f68456b = r2
            r0.f68457c = r3
            r0.f68458d = r4
            r0.f68459e = r5
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p135g3.k r3, p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
            r2 = this;
            g3.k r3 = (p135g3.k) r3
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            r5.intValue()
            java.lang.String r5 = "$this$Column"
            kotlin.jvm.internal.l.g(r3, r5)
            r3 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            oi.q<java.lang.Object, z0.n, java.lang.Integer, kotlin.Unit> r0 = r2.f68455a
            java.lang.Object r1 = r2.f68456b
            r0.invoke(r1, r4, r5)
            O1.f r5 = r2.f68457c
            if (r5 == 0) goto L3a
            float r0 = (float) r3
            float r5 = r5.f14397a
            int r0 = O1.f.a(r5, r0)
            if (r0 <= 0) goto L3a
            java.util.List<java.lang.Object> r0 = r2.f68459e
            int r0 = p042bi.o.s(r0)
            int r2 = r2.f68458d
            if (r2 >= r0) goto L3a
            X2.s$a r2 = X2.s.a.f25535a
            X2.s r2 = p135g3.B.d(r2, r5)
            p135g3.D.a(r2, r4, r3)
        L3a:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
