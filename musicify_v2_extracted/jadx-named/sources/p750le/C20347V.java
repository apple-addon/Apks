package p750le;

import android.os.RemoteException;
import je.C19514d;
import p452Ve.C7202l;

/* JADX INFO: renamed from: le.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20347V extends AbstractC20345T {

    /* JADX INFO: renamed from: c */
    public final C20336J f66019c;

    public C20347V(C20336J c20336j, C7202l c7202l) {
        super(3, c7202l);
        this.f66019c = c20336j;
    }

    @Override // p750le.AbstractC20334H
    /* JADX INFO: renamed from: f */
    public final C19514d[] mo26804f(C20385y c20385y) {
        return this.f66019c.f66001a.f66078b;
    }

    @Override // p750le.AbstractC20334H
    /* JADX INFO: renamed from: g */
    public final boolean mo26805g(C20385y c20385y) {
        return true;
    }

    @Override // p750le.AbstractC20345T
    /* JADX INFO: renamed from: h */
    public final void mo26812h(C20385y c20385y) throws RemoteException {
        C20336J c20336j = this.f66019c;
        C20337K c20337k = c20336j.f66001a;
        c20337k.f66003d.f66082a.accept(c20385y.f66104g, this.f66017b);
        C20366h.a aVar = c20337k.f66077a.f66069c;
        if (aVar != null) {
            c20385y.f66108k.put(aVar, c20336j);
        }
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void mo26813c(C20378r c20378r, boolean z10) {
    }
}
