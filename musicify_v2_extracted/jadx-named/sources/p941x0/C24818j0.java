package p941x0;

import p294O0.InterfaceC4280i;
import p786o1.InterfaceC20961G0;
import p786o1.InterfaceC20971L0;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: x0.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24818j0 extends InterfaceC4280i.c implements InterfaceC20971L0, InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public C24849z f84465L;

    /* JADX INFO: renamed from: M */
    public boolean f84466M;

    /* JADX INFO: renamed from: Q */
    public final C24822l0 f84467Q = C24822l0.f84477a;

    public C24818j0(C24849z c24849z) {
        this.f84465L = c24849z;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        if (this.f84466M) {
            return;
        }
        this.f84465L.invoke(interfaceC24253L);
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: X1 */
    public final boolean mo4828X1() {
        return true;
    }

    @Override // p786o1.InterfaceC20971L0
    /* JADX INFO: renamed from: x */
    public final Object mo4831x() {
        return this.f84467Q;
    }
}
