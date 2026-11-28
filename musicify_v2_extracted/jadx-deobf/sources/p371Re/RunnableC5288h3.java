package p371Re;

/* JADX INFO: renamed from: Re.h3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5288h3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18085a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f18086b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5143G f18087c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5166K2 f18088d;

    public RunnableC5288h3(C5166K2 c5166k2, C5307k4 c5307k4, boolean z10, C5143G c5143g) {
        this.f18085a = c5307k4;
        this.f18086b = z10;
        this.f18087c = c5143g;
        this.f18088d = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C5166K2 c5166k2 = this.f18088d;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Discarding data. Failed to send event to service");
            return;
        }
        C5143G c5143g = this.f18087c;
        C5307k4 c5307k4 = this.f18085a;
        if (this.f18086b) {
            c5143g = null;
        }
        c5166k2.m7491q(interfaceC5212U, c5143g, c5307k4);
        c5166k2.m7488A();
    }
}
