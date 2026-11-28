package p371Re;

/* JADX INFO: renamed from: Re.p2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5335p2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5387y1 f18287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f18288b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f18289c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5155I1 f18290d;

    public RunnableC5335p2(C5155I1 c5155i1, C5387y1 c5387y1, long j10, boolean z10) {
        this.f18287a = c5387y1;
        this.f18288b = j10;
        this.f18289c = z10;
        this.f18290d = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18290d.m7473s(this.f18287a);
        C5155I1.m7458u(this.f18290d, this.f18287a, this.f18288b, false, this.f18289c);
    }
}
