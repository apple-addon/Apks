package p371Re;

/* JADX INFO: renamed from: Re.H2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5151H2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5131D2 f17508a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5131D2 f17509b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f17510c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f17511d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5141F2 f17512e;

    public RunnableC5151H2(C5141F2 c5141f2, C5131D2 c5131d2, C5131D2 c5131d3, long j10, boolean z10) {
        this.f17508a = c5131d2;
        this.f17509b = c5131d3;
        this.f17510c = j10;
        this.f17511d = z10;
        this.f17512e = c5141f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17512e.m7429q(this.f17508a, this.f17509b, this.f17510c, this.f17511d, null);
    }
}
