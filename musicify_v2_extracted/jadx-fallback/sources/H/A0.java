package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 extends kotlin.jvm.internal.n implements p308oi.l<O1.l, O1.l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, java.lang.Integer> f5579a;

    public A0(p308oi.l<? super java.lang.Integer, java.lang.Integer> r1) {
            r0 = this;
            r0.f5579a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final O1.l invoke(O1.l r7) {
            r6 = this;
            O1.l r7 = (O1.l) r7
            long r0 = r7.f14406a
            r7 = 32
            long r2 = r0 >> r7
            int r2 = (int) r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            oi.l<java.lang.Integer, java.lang.Integer> r6 = r6.f5579a
            java.lang.Object r6 = r6.invoke(r2)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            long r4 = (long) r6
            long r6 = r4 << r7
            long r0 = (long) r0
            long r0 = r0 & r2
            long r6 = r6 | r0
            O1.l r0 = new O1.l
            r0.<init>(r6)
            return r0
    }
}
