package O;

import Ve.InterfaceC2602e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f13692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13693b;

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k kVar) {
        Pf.p pVar = (Pf.p) this.f13692a;
        Ve.l lVar = (Ve.l) this.f13693b;
        synchronized (pVar.f15451f) {
            pVar.f15450e.remove(lVar);
        }
    }
}
