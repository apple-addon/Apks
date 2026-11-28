package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C implements p308oi.q<S.InterfaceC2050b1, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit>> f19372a;

    public C(java.util.List<? extends p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit>> r1) {
            r0 = this;
            r0.<init>()
            r0.f19372a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2050b1 r2, p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
            r1 = this;
            S.b1 r2 = (S.InterfaceC2050b1) r2
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.String r0 = "$this$TopAppBar"
            kotlin.jvm.internal.l.g(r2, r0)
            r2 = r4 & 17
            r4 = 16
            if (r2 != r4) goto L20
            boolean r2 = r3.j()
            if (r2 != 0) goto L1c
            goto L20
        L1c:
            r3.I()
            goto L3d
        L20:
            java.util.List<oi.p<z0.n, java.lang.Integer, kotlin.Unit>> r1 = r1.f19372a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r1.next()
            oi.p r2 = (p308oi.p) r2
            r4 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.invoke(r3, r4)
            goto L28
        L3d:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
