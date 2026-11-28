package p252m1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0 extends kotlin.jvm.internal.n implements p308oi.p<m1.y0.a, java.lang.Float, java.lang.Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p252m1.T0[] f64902a;

    public R0(p252m1.T0[] r1) {
            r0 = this;
            r0.f64902a = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // p308oi.p
    public final java.lang.Float invoke(m1.y0.a r2, java.lang.Float r3) {
            r1 = this;
            m1.y0$a r2 = (m1.y0.a) r2
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r0 = 1
            m1.T0[] r1 = r1.f64902a
            float r1 = p252m1.G0.a(r2, r0, r1, r3)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            return r1
    }
}
