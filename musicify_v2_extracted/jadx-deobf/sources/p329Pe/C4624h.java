package p329Pe;

import android.os.RemoteException;
import p247Le.C3518o;
import p452Ve.C7202l;
import p750le.C20366h;

/* JADX INFO: renamed from: Pe.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4624h extends AbstractC4627k {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20366h f15611b;

    public C4624h(C4617a c4617a, C20366h c20366h) {
        this.f15611b = c20366h;
        this.f15615a = true;
    }

    @Override // p750le.InterfaceC20374n
    public final void accept(C3518o c3518o, C7202l<Boolean> c7202l) throws RemoteException {
        C3518o c3518o2 = c3518o;
        C7202l<Boolean> c7202l2 = c7202l;
        if (this.f15615a) {
            BinderC4625i binderC4625i = new BinderC4625i(c7202l2);
            try {
                C20366h.a aVar = this.f15611b.f66069c;
                if (aVar != null) {
                    c3518o2.m5454I(aVar, binderC4625i);
                }
            } catch (RuntimeException e10) {
                c7202l2.m9687c(e10);
            }
        }
    }
}
