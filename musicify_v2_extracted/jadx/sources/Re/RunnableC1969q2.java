package Re;

/* JADX INFO: renamed from: Re.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1969q2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2007y1 f18069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f18071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I1 f18072d;

    public RunnableC1969q2(I1 i10, C2007y1 c2007y1, long j10, boolean z10) {
        this.f18069a = c2007y1;
        this.f18070b = j10;
        this.f18071c = z10;
        this.f18072d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18072d.s(this.f18069a);
        I1.u(this.f18072d, this.f18069a, this.f18070b, true, this.f18071c);
    }
}
