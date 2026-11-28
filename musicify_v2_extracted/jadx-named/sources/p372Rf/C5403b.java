package p372Rf;

/* JADX INFO: renamed from: Rf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5403b extends AbstractRunnableC5397C {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceConnectionC5404c f18492b;

    public C5403b(ServiceConnectionC5404c serviceConnectionC5404c) {
        this.f18492b = serviceConnectionC5404c;
    }

    @Override // p372Rf.AbstractRunnableC5397C
    /* JADX INFO: renamed from: b */
    public final void mo5747b() {
        C5405d c5405d = this.f18492b.f18493a;
        c5405d.f18496b.m8026b("unlinkToDeath", new Object[0]);
        c5405d.f18508n.asBinder().unlinkToDeath(c5405d.f18505k, 0);
        c5405d.f18508n = null;
        c5405d.f18501g = false;
    }
}
