package p371Re;

/* JADX INFO: renamed from: Re.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5239Z1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f17917a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5155I1 f17918b;

    public RunnableC5239Z1(C5155I1 c5155i1, boolean z10) {
        this.f17917a = z10;
        this.f17918b = c5155i1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f17918b;
        boolean zM7588i = c5155i1.f18376a.m7588i();
        C5198R0 c5198r0 = c5155i1.f18376a;
        boolean z10 = false;
        boolean z11 = c5198r0.f17818d0 != null && c5198r0.f17818d0.booleanValue();
        C5198R0 c5198r1 = c5155i1.f18376a;
        boolean z12 = this.f17917a;
        c5198r1.f17818d0 = Boolean.valueOf(z12);
        if (z11 == z12) {
            C5315m0 c5315m0 = c5155i1.f18376a.f17828j;
            C5198R0.m7584h(c5315m0);
            c5315m0.f18220H.m7867a(Boolean.valueOf(z12), "Default data collection state already set to");
        }
        if (c5155i1.f18376a.m7588i() != zM7588i) {
            boolean zM7588i2 = c5155i1.f18376a.m7588i();
            C5198R0 c5198r2 = c5155i1.f18376a;
            if (c5198r2.f17818d0 != null && c5198r2.f17818d0.booleanValue()) {
                z10 = true;
            }
            if (zM7588i2 != z10) {
                C5315m0 c5315m1 = c5155i1.f18376a.f17828j;
                C5198R0.m7584h(c5315m1);
                c5315m1.f18229l.m7869c("Default data collection is different than actual status", Boolean.valueOf(z12), Boolean.valueOf(zM7588i));
            }
        } else {
            C5315m0 c5315m2 = c5155i1.f18376a.f17828j;
            C5198R0.m7584h(c5315m2);
            c5315m2.f18229l.m7869c("Default data collection is different than actual status", Boolean.valueOf(z12), Boolean.valueOf(zM7588i));
        }
        c5155i1.m7467I();
    }
}
