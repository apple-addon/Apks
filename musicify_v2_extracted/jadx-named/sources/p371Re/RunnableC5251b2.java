package p371Re;

/* JADX INFO: renamed from: Re.b2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5251b2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f17957a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5155I1 f17958b;

    public RunnableC5251b2(C5155I1 c5155i1, long j10) {
        this.f17957a = j10;
        this.f17958b = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5155I1 c5155i1 = this.f17958b;
        C5386y0 c5386y0 = c5155i1.m7964d().f18441x;
        long j10 = this.f17957a;
        c5386y0.m8000b(j10);
        C5315m0 c5315m0Mo7589j = c5155i1.mo7589j();
        c5315m0Mo7589j.f18231y.m7867a(Long.valueOf(j10), "Session timeout duration set");
    }
}
