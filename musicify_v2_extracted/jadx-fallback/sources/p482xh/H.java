package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends kotlin.jvm.internal.n implements p308oi.l<p506z0.S, p506z0.Q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<java.lang.Object> f83943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, p482xh.Y<java.lang.Object>> f83944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f83945c;

    public H(Nj.G r1, p308oi.l r2, p482xh.Q r3) {
            r0 = this;
            r0.f83943a = r3
            r0.f83944b = r2
            r0.f83945c = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final p506z0.Q invoke(p506z0.S r3) {
            r2 = this;
            z0.S r3 = (p506z0.S) r3
            java.lang.String r0 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r3, r0)
            xh.G r3 = new xh.G
            Nj.G r0 = r2.f83945c
            oi.l<java.lang.Integer, xh.Y<java.lang.Object>> r1 = r2.f83944b
            xh.Q<java.lang.Object> r2 = r2.f83943a
            r3.<init>(r0, r1, r2)
            java.util.LinkedHashSet r0 = r2.f83970d
            r0.add(r3)
            xh.F r0 = new xh.F
            r0.<init>(r2, r3)
            return r0
    }
}
