package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f17688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1 f17689b;

    public Z1(I1 i10, boolean z10) {
        this.f17688a = z10;
        this.f17689b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17689b;
        boolean zI = i10.f18141a.i();
        R0 r10 = i10.f18141a;
        boolean z10 = false;
        boolean z11 = r10.f17590d0 != null && r10.f17590d0.booleanValue();
        R0 r11 = i10.f18141a;
        boolean z12 = this.f17688a;
        r11.f17590d0 = Boolean.valueOf(z12);
        if (z11 == z12) {
            C1947m0 c1947m0 = i10.f18141a.f17600j;
            R0.h(c1947m0);
            c1947m0.f17987H.a(Boolean.valueOf(z12), "Default data collection state already set to");
        }
        if (i10.f18141a.i() != zI) {
            boolean zI2 = i10.f18141a.i();
            R0 r12 = i10.f18141a;
            if (r12.f17590d0 != null && r12.f17590d0.booleanValue()) {
                z10 = true;
            }
            if (zI2 != z10) {
                C1947m0 c1947m1 = i10.f18141a.f17600j;
                R0.h(c1947m1);
                c1947m1.l.c("Default data collection is different than actual status", Boolean.valueOf(z12), Boolean.valueOf(zI));
            }
        } else {
            C1947m0 c1947m2 = i10.f18141a.f17600j;
            R0.h(c1947m2);
            c1947m2.l.c("Default data collection is different than actual status", Boolean.valueOf(z12), Boolean.valueOf(zI));
        }
        i10.I();
    }
}
