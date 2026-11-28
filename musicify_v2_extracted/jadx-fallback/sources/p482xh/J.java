package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Float, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Nj.G f83949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<java.lang.Object> f83950b;

    public J(Nj.G r1, p482xh.Q<java.lang.Object> r2) {
            r0 = this;
            r0.f83949a = r1
            r0.f83950b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Float r4) {
            r3 = this;
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            xh.I r0 = new xh.I
            xh.Q<java.lang.Object> r1 = r3.f83950b
            r2 = 0
            r0.<init>(r1, r4, r2)
            Nj.G r3 = r3.f83949a
            r4 = 3
            Nj.C1699g.c(r3, r2, r2, r0, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
