package Ub;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<p507z1.C7015c> f22593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f22595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, p024b0.L0> f22596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6996r0 f22597e;

    public m(java.util.List<p507z1.C7015c> r1, int r2, int r3, java.util.Map<java.lang.String, p024b0.L0> r4, p506z0.InterfaceC6996r0 r5) {
            r0 = this;
            r0.<init>()
            r0.f22593a = r1
            r0.f22594b = r2
            r0.f22595c = r3
            r0.f22596d = r4
            r0.f22597e = r5
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
            r7 = this;
            r5 = r8
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r9 = (java.lang.Number) r9
            int r8 = r9.intValue()
            r8 = r8 & 3
            r9 = 2
            if (r8 != r9) goto L19
            boolean r8 = r5.j()
            if (r8 != 0) goto L15
            goto L19
        L15:
            r5.I()
            goto L2b
        L19:
            z0.r0 r8 = r7.f22597e
            int r1 = r8.p()
            int r2 = r7.f22594b
            int r3 = r7.f22595c
            java.util.List<z1.c> r0 = r7.f22593a
            java.util.Map<java.lang.String, b0.L0> r4 = r7.f22596d
            r6 = 0
            Ub.p.d(r0, r1, r2, r3, r4, r5, r6)
        L2b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
