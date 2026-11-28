package p371Re;

/* JADX INFO: renamed from: Re.j3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5300j3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5307k4 f18141a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f18142b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5290i f18143c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5166K2 f18144d;

    public RunnableC5300j3(C5166K2 c5166k2, C5307k4 c5307k4, boolean z10, C5290i c5290i, C5290i c5290i2) {
        this.f18141a = c5307k4;
        this.f18142b = z10;
        this.f18143c = c5290i;
        this.f18144d = c5166k2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C5166K2 c5166k2 = this.f18144d;
        InterfaceC5212U interfaceC5212U = c5166k2.f17671d;
        if (interfaceC5212U == null) {
            c5166k2.mo7589j().f18224f.m7868b("Discarding data. Failed to send conditional user property to service");
            return;
        }
        c5166k2.m7491q(interfaceC5212U, this.f18142b ? null : this.f18143c, this.f18141a);
        c5166k2.m7488A();
    }
}
