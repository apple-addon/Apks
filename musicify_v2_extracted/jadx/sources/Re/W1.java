package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W1 extends AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I1 f17664e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W1(I1 i10, InterfaceC1997w1 interfaceC1997w1) {
        super(interfaceC1997w1);
        this.f17664e = i10;
    }

    @Override // Re.AbstractC1990v
    public final void c() {
        I1 i1H = this.f17664e.h();
        V1 v9 = new V1();
        v9.f17657a = i1H;
        new Thread(v9).start();
    }
}
