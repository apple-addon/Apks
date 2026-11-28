package H;

/* JADX INFO: renamed from: H.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1186s extends kotlin.jvm.internal.n implements p308oi.l<java.lang.Integer, java.lang.Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, java.lang.Integer> f5878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H.r<java.lang.Object> f5879b;

    public C1186s(H.r r1, p308oi.l r2) {
            r0 = this;
            r0.f5878a = r2
            r0.f5879b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Integer invoke(java.lang.Integer r11) {
            r10 = this;
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            H.r<java.lang.Object> r0 = r10.f5879b
            long r1 = H.r.h(r0)
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            long r4 = (long) r11
            long r6 = r4 << r3
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r8
            long r4 = r4 | r6
            long r6 = H.r.h(r0)
            long r4 = H.r.g(r0, r4, r6)
            long r2 = r4 >> r3
            int r11 = (int) r2
            int r1 = r1 - r11
            java.lang.Integer r11 = java.lang.Integer.valueOf(r1)
            oi.l<java.lang.Integer, java.lang.Integer> r10 = r10.f5878a
            java.lang.Object r10 = r10.invoke(r11)
            java.lang.Integer r10 = (java.lang.Integer) r10
            return r10
    }
}
