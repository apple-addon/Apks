package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O3.u f14499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I3.C1281b0 f14500b;

    public /* synthetic */ t(O3.u r1, I3.C1281b0 r2) {
            r0 = this;
            r0.<init>()
            r0.f14499a = r1
            r0.f14500b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            O3.u r0 = r4.f14499a
            java.util.concurrent.atomic.AtomicInteger r1 = r0.f14544f0
            H3.f r2 = r0.f14532Z
            r3 = 0
            I3.b0 r4 = r4.f14500b
            int r4 = r0.y(r4, r2, r3)
            r1.set(r4)
            return
    }
}
