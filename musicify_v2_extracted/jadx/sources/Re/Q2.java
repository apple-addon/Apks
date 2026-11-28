package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q2 extends AbstractC1990v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ K2 f17567e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q2(K2 k10, R0 r10) {
        super(r10);
        this.f17567e = k10;
    }

    @Override // Re.AbstractC1990v
    public final void c() {
        K2 k10 = this.f17567e;
        k10.g();
        if (k10.w()) {
            k10.j().f17987H.b("Inactivity, disconnecting from the service");
            k10.v();
        }
    }
}
