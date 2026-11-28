package H;

/* JADX INFO: renamed from: H.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1188t extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Integer, java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, java.lang.Integer> f5883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.r<java.lang.Object> f5884b;

    public C1188t(H.r r1, p308oi.l r2) {
            r0 = this;
            r0.f5883a = r2
            r0.f5884b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Integer invoke(java.lang.Integer r8) {
            r7 = this;
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            long r0 = (long) r8
            r2 = 32
            long r3 = r0 << r2
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r5
            long r0 = r0 | r3
            H.r<java.lang.Object> r3 = r7.f5884b
            long r4 = H.r.h(r3)
            long r0 = H.r.g(r3, r0, r4)
            long r0 = r0 >> r2
            int r0 = (int) r0
            int r0 = -r0
            int r0 = r0 - r8
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            oi.l<java.lang.Integer, java.lang.Integer> r7 = r7.f5883a
            java.lang.Object r7 = r7.invoke(r8)
            java.lang.Integer r7 = (java.lang.Integer) r7
            return r7
    }
}
