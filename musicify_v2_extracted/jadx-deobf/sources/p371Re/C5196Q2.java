package p371Re;

/* JADX INFO: renamed from: Re.Q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5196Q2 extends AbstractC5368v {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5166K2 f17795e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5196Q2(C5166K2 c5166k2, C5198R0 c5198r0) {
        super(c5198r0);
        this.f17795e = c5166k2;
    }

    @Override // p371Re.AbstractC5368v
    /* JADX INFO: renamed from: c */
    public final void mo7454c() {
        C5166K2 c5166k2 = this.f17795e;
        c5166k2.mo7517g();
        if (c5166k2.m7497w()) {
            c5166k2.mo7589j().f18220H.m7868b("Inactivity, disconnecting from the service");
            c5166k2.m7496v();
        }
    }
}
