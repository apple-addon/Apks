package Re;

/* JADX INFO: renamed from: Re.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1894b2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f17727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1 f17728b;

    public RunnableC1894b2(I1 i10, long j10) {
        this.f17727a = j10;
        this.f17728b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17728b;
        C2006y0 c2006y0 = i10.d().f18205x;
        long j10 = this.f17727a;
        c2006y0.b(j10);
        C1947m0 c1947m0J = i10.j();
        c1947m0J.f17997y.a(Long.valueOf(j10), "Session timeout duration set");
    }
}
