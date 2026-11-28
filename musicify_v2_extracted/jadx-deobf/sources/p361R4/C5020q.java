package p361R4;

import bi.C10075n;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1122S;
import p108F.C1204c0;
import p108F.C1210f0;
import p128Fj.C1452a;
import p128Fj.C1467p;
import p298O4.C4350G;
import p298O4.C4351H;

/* JADX INFO: renamed from: R4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5020q {

    /* JADX INFO: renamed from: a */
    public final C4351H f17140a;

    /* JADX INFO: renamed from: b */
    public final C1204c0<C4350G> f17141b;

    /* JADX INFO: renamed from: c */
    public int f17142c;

    /* JADX INFO: renamed from: d */
    public String f17143d;

    public C5020q(C4351H graph) {
        C19981l.m26525g(graph, "graph");
        this.f17140a = graph;
        this.f17141b = new C1204c0<>(0);
    }

    /* JADX INFO: renamed from: a */
    public final void m7321a(C4350G node) {
        C19981l.m26525g(node, "node");
        C5018o c5018o = node.f14820b;
        int i10 = c5018o.f17135e;
        String str = c5018o.f17136f;
        if (i10 == 0 && str == null) {
            throw new IllegalArgumentException("Destinations must have an id or route. Call setId(), setRoute(), or include an android:id or app:route in your navigation XML.");
        }
        C4351H c4351h = this.f17140a;
        String str2 = c4351h.f14820b.f17136f;
        if (str2 != null && C19981l.m26521c(str, str2)) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same route as graph " + c4351h).toString());
        }
        if (i10 == c4351h.f14820b.f17135e) {
            throw new IllegalArgumentException(("Destination " + node + " cannot have the same id as graph " + c4351h).toString());
        }
        C1204c0<C4350G> c1204c0 = this.f17141b;
        C4350G c4350gM2104e = c1204c0.m2104e(i10);
        if (c4350gM2104e == node) {
            return;
        }
        if (node.f14821c != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (c4350gM2104e != null) {
            c4350gM2104e.f14821c = null;
        }
        node.f14821c = c4351h;
        c1204c0.m2106g(c5018o.f17135e, node);
    }

    /* JADX INFO: renamed from: b */
    public final C4350G m7322b(int i10, C4350G c4350g, C4350G c4350g2, boolean z10) {
        C1204c0<C4350G> c1204c0 = this.f17141b;
        C4350G c4350gM2104e = c1204c0.m2104e(i10);
        if (c4350g2 != null) {
            if (C19981l.m26521c(c4350gM2104e, c4350g2) && C19981l.m26521c(c4350gM2104e.f14821c, c4350g2.f14821c)) {
                return c4350gM2104e;
            }
            c4350gM2104e = null;
        } else if (c4350gM2104e != null) {
            return c4350gM2104e;
        }
        C4351H c4351h = this.f17140a;
        if (z10) {
            Iterator it = ((C1452a) C1467p.m2504t(new C1210f0(c1204c0))).iterator();
            do {
                if (!it.hasNext()) {
                    c4350gM2104e = null;
                    break;
                }
                C4350G c4350g3 = (C4350G) it.next();
                c4350gM2104e = (!(c4350g3 instanceof C4351H) || C19981l.m26521c(c4350g3, c4350g)) ? null : ((C4351H) c4350g3).f14831g.m7322b(i10, c4351h, c4350g2, true);
            } while (c4350gM2104e == null);
        }
        if (c4350gM2104e != null) {
            return c4350gM2104e;
        }
        C4351H c4351h2 = c4351h.f14821c;
        if (c4351h2 == null || c4351h2.equals(c4350g)) {
            return null;
        }
        C4351H c4351h3 = c4351h.f14821c;
        C19981l.m26522d(c4351h3);
        return c4351h3.f14831g.m7322b(i10, c4351h, c4350g2, z10);
    }

    /* JADX INFO: renamed from: c */
    public final C4350G.b m7323c(C4350G.b bVar, C1122S c1122s, boolean z10, C4350G lastVisited) {
        C4350G.b bVarM6671A;
        C19981l.m26525g(lastVisited, "lastVisited");
        ArrayList arrayList = new ArrayList();
        C4351H c4351h = this.f17140a;
        Iterator<C4350G> it = c4351h.iterator();
        while (true) {
            C5019p c5019p = (C5019p) it;
            bVarM6671A = null;
            if (!c5019p.hasNext()) {
                break;
            }
            C4350G c4350g = (C4350G) c5019p.next();
            bVarM6671A = C19981l.m26521c(c4350g, lastVisited) ? null : c4350g.mo6666q(c1122s);
            if (bVarM6671A != null) {
                arrayList.add(bVarM6671A);
            }
        }
        C4350G.b bVar2 = (C4350G.b) C10083v.m14458n0(arrayList);
        C4351H c4351h2 = c4351h.f14821c;
        if (c4351h2 != null && z10 && !c4351h2.equals(lastVisited)) {
            bVarM6671A = c4351h2.m6671A(c1122s, c4351h);
        }
        return (C4350G.b) C10083v.m14458n0(C10075n.m14356P(new C4350G.b[]{bVar, bVar2, bVarM6671A}));
    }

    /* JADX INFO: renamed from: d */
    public final void m7324d(int i10) {
        C4351H c4351h = this.f17140a;
        if (i10 != c4351h.f14820b.f17135e) {
            this.f17142c = i10;
            this.f17143d = null;
        } else {
            throw new IllegalArgumentException(("Start destination " + i10 + " cannot use the same id as the graph " + c4351h).toString());
        }
    }
}
