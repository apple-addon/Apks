package p371Re;

/* JADX INFO: renamed from: Re.W2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5225W2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f17894a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f17895b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5295i4 f17896c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5166K2 f17897d;

    public RunnableC5225W2(C5166K2 c5166k2, C5307k4 c5307k4, boolean z10, C5295i4 c5295i4) {
        this.f17894a = c5307k4;
        this.f17895b = z10;
        this.f17896c = c5295i4;
        this.f17897d = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C5166K2 c5166k2 = this.f17897d;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Discarding data. Failed to set user property");
            return;
        }
        c5166k2.m7491q(interfaceC5212U, this.f17895b ? null : this.f17896c, this.f17894a);
        c5166k2.m7488A();
    }
}
