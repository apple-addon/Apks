package Nj;

/* JADX INFO: renamed from: Nj.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1690b0 implements InterfaceC1703i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1688a0 f13601a;

    public C1690b0(InterfaceC1688a0 interfaceC1688a0) {
        this.f13601a = interfaceC1688a0;
    }

    @Override // Nj.InterfaceC1703i
    public final void a(Throwable th2) {
        this.f13601a.dispose();
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f13601a + ']';
    }
}
