package Pe;

import android.os.RemoteException;
import p245le.C5403h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5403h f15420b;

    public h(C1817a c1817a, C5403h c5403h) {
        this.f15420b = c5403h;
        this.f15424a = true;
    }

    @Override // p245le.InterfaceC5409n
    public final void accept(Le.o oVar, Ve.l<Boolean> lVar) throws RemoteException {
        Le.o oVar2 = oVar;
        Ve.l<Boolean> lVar2 = lVar;
        if (this.f15424a) {
            i iVar = new i(lVar2);
            try {
                C5403h.a aVar = this.f15420b.f64425c;
                if (aVar != null) {
                    oVar2.I(aVar, iVar);
                }
            } catch (RuntimeException e10) {
                lVar2.c(e10);
            }
        }
    }
}
