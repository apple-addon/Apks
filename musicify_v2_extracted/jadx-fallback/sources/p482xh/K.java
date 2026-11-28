package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends kotlin.jvm.internal.n implements p308oi.l<O1.l, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<java.lang.Object> f83951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, p482xh.Y<java.lang.Object>> f83952b;

    public K(p482xh.Q<java.lang.Object> r1, p308oi.l<? super java.lang.Integer, ? extends p482xh.Y<java.lang.Object>> r2) {
            r0 = this;
            r0.f83951a = r1
            r0.f83952b = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(O1.l r5) {
            r4 = this;
            O1.l r5 = (O1.l) r5
            long r0 = r5.f14406a
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r5 = (int) r0
            xh.Q<java.lang.Object> r0 = r4.f83951a
            z0.A0 r1 = r0.f83972f
            r1.f(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            oi.l<java.lang.Integer, xh.Y<java.lang.Object>> r4 = r4.f83952b
            java.lang.Object r4 = r4.invoke(r5)
            xh.Y r4 = (p482xh.Y) r4
            xh.o<T> r5 = r0.f83967a
            z0.M r0 = r5.f84073h
            java.lang.Object r0 = r0.getValue()
            r5.j(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
