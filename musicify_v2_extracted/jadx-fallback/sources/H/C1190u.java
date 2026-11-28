package H;

/* JADX INFO: renamed from: H.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1190u extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Integer, java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, java.lang.Integer> f5887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.r<java.lang.Object> f5888b;

    public C1190u(H.r r1, p308oi.l r2) {
            r0 = this;
            r0.f5887a = r2
            r0.f5888b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Integer invoke(java.lang.Integer r10) {
            r9 = this;
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            H.r<java.lang.Object> r0 = r9.f5888b
            long r1 = H.r.h(r0)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r1 = (int) r1
            long r5 = (long) r10
            r10 = 32
            long r7 = r5 << r10
            long r5 = r5 & r3
            long r5 = r5 | r7
            long r7 = H.r.h(r0)
            long r5 = H.r.g(r0, r5, r7)
            long r2 = r5 & r3
            int r10 = (int) r2
            int r1 = r1 - r10
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            oi.l<java.lang.Integer, java.lang.Integer> r9 = r9.f5887a
            java.lang.Object r9 = r9.invoke(r10)
            java.lang.Integer r9 = (java.lang.Integer) r9
            return r9
    }
}
