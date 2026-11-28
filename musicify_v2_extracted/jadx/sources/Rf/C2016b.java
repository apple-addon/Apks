package Rf;

/* JADX INFO: renamed from: Rf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2016b extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ServiceConnectionC2017c f18256b;

    public C2016b(ServiceConnectionC2017c serviceConnectionC2017c) {
        this.f18256b = serviceConnectionC2017c;
    }

    @Override // Rf.C
    public final void b() {
        C2018d c2018d = this.f18256b.f18257a;
        c2018d.f18260b.b("unlinkToDeath", new Object[0]);
        c2018d.f18271n.asBinder().unlinkToDeath(c2018d.f18269k, 0);
        c2018d.f18271n = null;
        c2018d.f18265g = false;
    }
}
