package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D2 f17287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D2 f17288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f17290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F2 f17291e;

    public H2(F2 f10, D2 d10, D2 d11, long j10, boolean z10) {
        this.f17287a = d10;
        this.f17288b = d11;
        this.f17289c = j10;
        this.f17290d = z10;
        this.f17291e = f10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17291e.q(this.f17287a, this.f17288b, this.f17289c, this.f17290d, null);
    }
}
