package H;

/* JADX INFO: renamed from: H.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1192v extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Integer, java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, java.lang.Integer> f5892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.r<java.lang.Object> f5893b;

    public C1192v(H.r r1, p308oi.l r2) {
            r0 = this;
            r0.f5892a = r2
            r0.f5893b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Integer invoke(java.lang.Integer r9) {
            r8 = this;
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            long r0 = (long) r9
            r2 = 32
            long r2 = r0 << r2
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            H.r<java.lang.Object> r2 = r8.f5893b
            long r6 = H.r.h(r2)
            long r0 = H.r.g(r2, r0, r6)
            long r0 = r0 & r4
            int r0 = (int) r0
            int r0 = -r0
            int r0 = r0 - r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            oi.l<java.lang.Integer, java.lang.Integer> r8 = r8.f5892a
            java.lang.Object r8 = r8.invoke(r9)
            java.lang.Integer r8 = (java.lang.Integer) r8
            return r8
    }
}
