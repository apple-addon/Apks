package Me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f12469b;

    public l(m mVar) {
        this.f12469b = mVar;
    }

    @Override // Me.e
    public final void b() {
        n nVar = this.f12469b.f12470a;
        nVar.f12473b.c("unlinkToDeath", new Object[0]);
        nVar.f12483m.asBinder().unlinkToDeath(nVar.f12481j, 0);
        nVar.f12483m = null;
        nVar.f12478g = false;
    }
}
