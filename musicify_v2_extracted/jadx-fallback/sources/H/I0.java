package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I0 extends kotlin.jvm.internal.n implements p308oi.l<O1.l, O1.j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, java.lang.Integer> f5626a;

    public I0(p308oi.l<? super java.lang.Integer, java.lang.Integer> r1) {
            r0 = this;
            r0.f5626a = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final O1.j invoke(O1.l r5) {
            r4 = this;
            O1.l r5 = (O1.l) r5
            long r0 = r5.f14406a
            r5 = 32
            long r0 = r0 >> r5
            int r0 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            oi.l<java.lang.Integer, java.lang.Integer> r4 = r4.f5626a
            java.lang.Object r4 = r4.invoke(r0)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            long r0 = (long) r4
            long r4 = r0 << r5
            r0 = 0
            long r0 = (long) r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            long r4 = r4 | r0
            O1.j r0 = new O1.j
            r0.<init>(r4)
            return r0
    }
}
