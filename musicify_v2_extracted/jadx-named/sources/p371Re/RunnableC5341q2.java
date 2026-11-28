package p371Re;

/* JADX INFO: renamed from: Re.q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5341q2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5387y1 f18304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f18305b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f18306c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5155I1 f18307d;

    public RunnableC5341q2(C5155I1 c5155i1, C5387y1 c5387y1, long j10, boolean z10) {
        this.f18304a = c5387y1;
        this.f18305b = j10;
        this.f18306c = z10;
        this.f18307d = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18307d.m7473s(this.f18304a);
        C5155I1.m7458u(this.f18307d, this.f18304a, this.f18305b, true, this.f18306c);
    }
}
