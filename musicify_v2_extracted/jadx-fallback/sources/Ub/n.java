package Ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p507z1.C7015c> f22598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, p024b0.L0> f22601d;

    public n(java.util.List<p507z1.C7015c> r1, int r2, int r3, java.util.Map<java.lang.String, p024b0.L0> r4) {
            r0 = this;
            r0.<init>()
            r0.f22598a = r1
            r0.f22599b = r2
            r0.f22600c = r3
            r0.f22601d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
            r6 = this;
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r8 = (java.lang.Number) r8
            int r7 = r8.intValue()
            r7 = r7 & 3
            r8 = 2
            if (r7 != r8) goto L19
            boolean r7 = r4.j()
            if (r7 != 0) goto L15
            goto L19
        L15:
            r4.I()
            goto L25
        L19:
            int r1 = r6.f22599b
            int r2 = r6.f22600c
            java.util.List<z1.c> r0 = r6.f22598a
            java.util.Map<java.lang.String, b0.L0> r3 = r6.f22601d
            r5 = 0
            Ub.p.f(r0, r1, r2, r3, r4, r5)
        L25:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
