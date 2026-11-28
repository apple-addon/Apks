package Re;

/* JADX INFO: renamed from: Re.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1964p2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2007y1 f18052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f18054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I1 f18055d;

    public RunnableC1964p2(I1 i10, C2007y1 c2007y1, long j10, boolean z10) {
        this.f18052a = c2007y1;
        this.f18053b = j10;
        this.f18054c = z10;
        this.f18055d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18055d.s(this.f18052a);
        I1.u(this.f18055d, this.f18052a, this.f18053b, false, this.f18054c);
    }
}
