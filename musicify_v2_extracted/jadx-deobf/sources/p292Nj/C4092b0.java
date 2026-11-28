package p292Nj;

/* JADX INFO: renamed from: Nj.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4092b0 implements InterfaceC4105i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4090a0 f13775a;

    public C4092b0(InterfaceC4090a0 interfaceC4090a0) {
        this.f13775a = interfaceC4090a0;
    }

    @Override // p292Nj.InterfaceC4105i
    /* JADX INFO: renamed from: a */
    public final void mo6206a(Throwable th2) {
        this.f13775a.dispose();
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f13775a + ']';
    }
}
