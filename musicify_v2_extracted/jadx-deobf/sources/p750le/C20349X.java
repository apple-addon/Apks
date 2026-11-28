package p750le;

import android.os.RemoteException;
import je.C19514d;
import p452Ve.C7202l;

/* JADX INFO: renamed from: le.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20349X extends AbstractC20345T {

    /* JADX INFO: renamed from: c */
    public final C20366h.a f66023c;

    public C20349X(C20366h.a aVar, C7202l c7202l) {
        super(4, c7202l);
        this.f66023c = aVar;
    }

    @Override // p750le.AbstractC20334H
    /* JADX INFO: renamed from: f */
    public final C19514d[] mo26804f(C20385y c20385y) {
        C20336J c20336j = (C20336J) c20385y.f66108k.get(this.f66023c);
        if (c20336j == null) {
            return null;
        }
        return c20336j.f66001a.f66078b;
    }

    @Override // p750le.AbstractC20334H
    /* JADX INFO: renamed from: g */
    public final boolean mo26805g(C20385y c20385y) {
        return ((C20336J) c20385y.f66108k.get(this.f66023c)) != null;
    }

    @Override // p750le.AbstractC20345T
    /* JADX INFO: renamed from: h */
    public final void mo26812h(C20385y c20385y) throws RemoteException {
        C20336J c20336j = (C20336J) c20385y.f66108k.remove(this.f66023c);
        C7202l c7202l = this.f66017b;
        if (c20336j == null) {
            c7202l.m9688d(Boolean.FALSE);
            return;
        }
        c20336j.f66002b.f66004b.f66083b.accept(c20385y.f66104g, c7202l);
        C20366h c20366h = c20336j.f66001a.f66077a;
        c20366h.f66068b = null;
        c20366h.f66069c = null;
    }

    @Override // p750le.AbstractC20350Y
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void mo26813c(C20378r c20378r, boolean z10) {
    }
}
