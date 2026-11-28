package p371Re;

/* JADX INFO: renamed from: Re.W1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5224W1 extends AbstractC5368v {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5155I1 f17893e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5224W1(C5155I1 c5155i1, InterfaceC5376w1 interfaceC5376w1) {
        super(interfaceC5376w1);
        this.f17893e = c5155i1;
    }

    @Override // p371Re.AbstractC5368v
    /* JADX INFO: renamed from: c */
    public final void mo7454c() {
        C5155I1 c5155i1M7518h = this.f17893e.m7518h();
        RunnableC5219V1 runnableC5219V1 = new RunnableC5219V1();
        runnableC5219V1.f17886a = c5155i1M7518h;
        new Thread(runnableC5219V1).start();
    }
}
