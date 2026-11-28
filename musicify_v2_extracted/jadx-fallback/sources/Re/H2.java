package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.D2 f17287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.D2 f17288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f17290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.F2 f17291e;

    public H2(Re.F2 r1, Re.D2 r2, Re.D2 r3, long r4, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f17287a = r2
            r0.f17288b = r3
            r0.f17289c = r4
            r0.f17290d = r6
            r0.f17291e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.D2 r1 = r7.f17287a
            long r3 = r7.f17289c
            boolean r5 = r7.f17290d
            Re.F2 r0 = r7.f17291e
            Re.D2 r2 = r7.f17288b
            r6 = 0
            r0.q(r1, r2, r3, r5, r6)
            return
    }
}
