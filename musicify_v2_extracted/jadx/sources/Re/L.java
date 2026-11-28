package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1995w f17468b;

    public L(C1995w c1995w, long j10) {
        this.f17467a = j10;
        this.f17468b = c1995w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17468b.q(this.f17467a);
    }
}
