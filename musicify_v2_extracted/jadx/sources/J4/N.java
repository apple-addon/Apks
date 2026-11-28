package J4;

import C3.InterfaceC0997o;
import android.os.RemoteException;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import java.util.List;
import p509z3.BinderC7046i;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements C1391e1.c, InterfaceC0997o, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8193b;

    public /* synthetic */ N(Object obj, Object obj2) {
        this.f8192a = obj;
        this.f8193b = obj2;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        n4 n4Var = (n4) obj;
        i4 i4Var = (i4) this.f8192a;
        i4Var.getClass();
        p509z3.P pB = (p509z3.P) this.f8193b;
        Uf.G<p509z3.N, p509z3.O> g10 = pB.f86605H;
        if (!g10.isEmpty()) {
            z3.P.b bVarC = pB.a().c();
            Uf.z0<p509z3.O> it = g10.values().iterator();
            while (it.hasNext()) {
                p509z3.O next = it.next();
                p509z3.N n10 = (p509z3.N) i4Var.f8628j.f22819h.get(next.f86557a.f86551b);
                if (n10 == null || next.f86557a.f86550a != n10.f86550a) {
                    bVarC.a(next);
                } else {
                    bVarC.a(new p509z3.O(n10, next.f86558b));
                }
            }
            pB = bVarC.b();
        }
        n4Var.M(pB);
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f8193b;
        BaseProfileEpoxyController.addViewHeader$lambda$13$lambda$11((String) this.f8192a, baseProfileEpoxyController, (com.apple.android.music.F0) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        C1391e1 c1391e1 = (C1391e1) this.f8192a;
        c1391e1.getClass();
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.E.a aVar = new Uf.E.a();
        int i11 = 0;
        while (true) {
            List list = (List) this.f8193b;
            if (i11 >= list.size()) {
                rVar.Y(c1391e1.f8499c, i10, new BinderC7046i(aVar.g()));
                return;
            } else {
                aVar.c(((C7059w) list.get(i11)).d(c1391e1.x0(), true));
                i11++;
            }
        }
    }
}
