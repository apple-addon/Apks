package L0;

import F.K;
import O4.C1808s;
import O4.G;
import O4.L;
import O4.S;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11330d;

    public /* synthetic */ i(Object obj, Object obj2, Object obj3, int i10) {
        this.f11327a = i10;
        this.f11328b = obj;
        this.f11329c = obj2;
        this.f11330d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f11327a) {
            case 0:
                l lVar = (l) this.f11328b;
                K<Object, n> k10 = lVar.f11340b;
                Object obj2 = this.f11329c;
                if (k10.a(obj2)) {
                    throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
                }
                lVar.f11339a.remove(obj2);
                K<Object, n> k11 = lVar.f11340b;
                r rVar = (r) this.f11330d;
                k11.m(obj2, rVar);
                return new k(lVar, obj2, rVar);
            default:
                C1808s backStackEntry = (C1808s) obj;
                kotlin.jvm.internal.l.g(backStackEntry, "backStackEntry");
                G g10 = backStackEntry.f14721b;
                if (g10 == null) {
                    g10 = null;
                }
                if (g10 != null) {
                    R4.c cVar = backStackEntry.f14727h;
                    Bundle bundleA = cVar.a();
                    L l = (L) this.f11329c;
                    S.a aVar = (S.a) this.f11330d;
                    S s10 = (S) this.f11328b;
                    G gC = s10.c(g10, bundleA, l, aVar);
                    if (gC != null) {
                        return gC.equals(g10) ? backStackEntry : s10.b().a(gC, gC.d(cVar.a()));
                    }
                }
                return null;
        }
    }
}
