package R4;

import Ei.S;
import F.c0;
import F.f0;
import O4.G;
import O4.H;
import java.util.ArrayList;
import java.util.Iterator;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f16924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0<G> f16925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16927d;

    public q(H graph) {
        kotlin.jvm.internal.l.g(graph, "graph");
        this.f16924a = graph;
        this.f16925b = new c0<>(0);
    }

    public final void a(G node) {
        kotlin.jvm.internal.l.g(node, "node");
        o oVar = node.f14633b;
        int i10 = oVar.f16919e;
        String str = oVar.f16920f;
        if (i10 == 0 && str == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        H h3 = this.f16924a;
        String str2 = h3.f14633b.f16920f;
        if (str2 != null && kotlin.jvm.internal.l.c(str, str2)) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + h3).toString());
        }
        if (i10 == h3.f14633b.f16919e) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + h3).toString());
        }
        c0<G> c0Var = this.f16925b;
        G gE = c0Var.e(i10);
        if (gE == node) {
            return;
        }
        if (node.f14634c != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (gE != null) {
            gE.f14634c = null;
        }
        node.f14634c = h3;
        c0Var.g(oVar.f16919e, node);
    }

    public final G b(int i10, G g10, G g11, boolean z10) {
        c0<G> c0Var = this.f16925b;
        G gE = c0Var.e(i10);
        if (g11 != null) {
            if (kotlin.jvm.internal.l.c(gE, g11) && kotlin.jvm.internal.l.c(gE.f14634c, g11.f14634c)) {
                return gE;
            }
            gE = null;
        } else if (gE != null) {
            return gE;
        }
        H h3 = this.f16924a;
        if (z10) {
            Iterator it = ((Fj.a) Fj.p.t(new f0(c0Var))).iterator();
            do {
                if (!it.hasNext()) {
                    gE = null;
                    break;
                }
                G g12 = (G) it.next();
                gE = (!(g12 instanceof H) || kotlin.jvm.internal.l.c(g12, g10)) ? null : ((H) g12).f14644g.b(i10, h3, g11, true);
            } while (gE == null);
        }
        if (gE != null) {
            return gE;
        }
        H h10 = h3.f14634c;
        if (h10 == null || h10.equals(g10)) {
            return null;
        }
        H h11 = h3.f14634c;
        kotlin.jvm.internal.l.d(h11);
        return h11.f14644g.b(i10, h3, g11, z10);
    }

    public final G.b c(G.b bVar, S s10, boolean z10, G lastVisited) {
        G.b bVarA;
        kotlin.jvm.internal.l.g(lastVisited, "lastVisited");
        ArrayList arrayList = new ArrayList();
        H h3 = this.f16924a;
        Iterator<G> it = h3.iterator();
        while (true) {
            p pVar = (p) it;
            bVarA = null;
            if (!pVar.hasNext()) {
                break;
            }
            G g10 = (G) pVar.next();
            bVarA = kotlin.jvm.internal.l.c(g10, lastVisited) ? null : g10.q(s10);
            if (bVarA != null) {
                arrayList.add(bVarA);
            }
        }
        G.b bVar2 = (G.b) v.n0(arrayList);
        H h10 = h3.f14634c;
        if (h10 != null && z10 && !h10.equals(lastVisited)) {
            bVarA = h10.A(s10, h3);
        }
        return (G.b) v.n0(p042bi.n.P(new G.b[]{bVar, bVar2, bVarA}));
    }

    public final void d(int i10) {
        H h3 = this.f16924a;
        if (i10 != h3.f14633b.f16919e) {
            this.f16926c = i10;
            this.f16927d = null;
        } else {
            throw new IllegalArgumentException(("Start destination " + i10 + " cannot use the same id as the graph " + h3).toString());
        }
    }
}
