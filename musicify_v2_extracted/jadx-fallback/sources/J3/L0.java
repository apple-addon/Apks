package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7891c;

    public /* synthetic */ L0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f7889a = r2
            r0.f7890b = r1
            r0.f7891c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f7889a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f7890b
            R3.F r0 = (R3.F) r0
            java.lang.Object r1 = r1.f7891c
            Z3.F r1 = (Z3.F) r1
            r0.t(r1)
            return
        L11:
            java.lang.Object r0 = r1.f7891c
            android.media.metrics.NetworkEvent r0 = (android.media.metrics.NetworkEvent) r0
            java.lang.Object r1 = r1.f7890b
            J3.O0 r1 = (J3.O0) r1
            android.media.metrics.PlaybackSession r1 = r1.f7918d
            J3.v0.a(r1, r0)
            return
    }
}
