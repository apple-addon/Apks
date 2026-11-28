package p153h0;

import Nj.C1699g;
import Nj.I;
import Nj.J0;
import R.d;
import p172i0.i;
import p172i0.j;
import p291o1.C5567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f59005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f59006b = p.Uninitialized;

    public final void a() {
        J0 j10;
        o oVar = this.f59005a;
        if (oVar == null || (j10 = oVar.f59002W) == null) {
            return;
        }
        j10.a(null);
        oVar.f59002W = null;
    }

    public final void b() {
        i iVar;
        if (this.f59006b == p.Uninitialized) {
            d.c("ToolbarRequester is not initialized.");
        }
        o oVar = this.f59005a;
        if (oVar == null || !oVar.f14366H) {
            return;
        }
        J0 j10 = oVar.f59002W;
        if ((j10 == null || !j10.isActive()) && (iVar = (i) C5567i.a(oVar, j.f59407b)) != null) {
            oVar.f59002W = C1699g.c(oVar.f2(), null, I.UNDISPATCHED, new n(oVar, iVar, null), 1);
        }
    }
}
