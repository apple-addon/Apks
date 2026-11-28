package p267Me;

/* JADX INFO: renamed from: Me.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3716l extends AbstractRunnableC3709e {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceConnectionC3717m f12621b;

    public C3716l(ServiceConnectionC3717m serviceConnectionC3717m) {
        this.f12621b = serviceConnectionC3717m;
    }

    @Override // p267Me.AbstractRunnableC3709e
    /* JADX INFO: renamed from: b */
    public final void mo5196b() {
        C3718n c3718n = this.f12621b.f12622a;
        c3718n.f12625b.m5730c("unlinkToDeath", new Object[0]);
        c3718n.f12636m.asBinder().unlinkToDeath(c3718n.f12633j, 0);
        c3718n.f12636m = null;
        c3718n.f12630g = false;
    }
}
