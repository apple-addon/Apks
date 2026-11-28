package R4;

import F.c0;
import F.d0;
import F7.C1131j;
import Fj.t;
import Fj.w;
import H.C1151a;
import I.a1;
import I.c1;
import I.e1;
import J3.B;
import J3.C1334e;
import O4.C1808s;
import O4.C1809t;
import O4.C1812w;
import O4.G;
import O4.H;
import O4.InterfaceC1800j;
import O4.L;
import O4.M;
import O4.S;
import O4.T;
import Qj.l0;
import Qj.o0;
import Qj.q0;
import Qj.y0;
import Qj.z0;
import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.navigation.NavControllerViewModel;
import com.apple.android.music.library3.Q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.J;
import p042bi.C3148l;
import p042bi.s;
import p042bi.v;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1812w f16889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1131j f16890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f16891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f16892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle[] f16893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3148l<C1808s> f16894f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y0 f16895g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l0 f16896h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y0 f16897i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f16898j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f16899k;
    public final LinkedHashMap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f16900m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C f16901n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public NavControllerViewModel f16902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f16903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AbstractC2922u.b f16904q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final g f16905r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final T f16906s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinkedHashMap f16907t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p308oi.l<? super C1808s, Unit> f16908u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f16909v;
    public final LinkedHashMap w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16910x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f16911y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final o0 f16912z;

    /* JADX WARN: Type inference failed for: r3v10, types: [R4.g] */
    public m(C1812w navController, C1131j c1131j) {
        kotlin.jvm.internal.l.g(navController, "navController");
        this.f16889a = navController;
        this.f16890b = c1131j;
        this.f16894f = new C3148l<>();
        x xVar = x.f36258a;
        y0 y0VarA = z0.a(xVar);
        this.f16895g = y0VarA;
        this.f16896h = Q0.f(y0VarA);
        this.f16897i = z0.a(xVar);
        this.f16898j = new LinkedHashMap();
        this.f16899k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.f16900m = new LinkedHashMap();
        this.f16903p = new ArrayList();
        this.f16904q = AbstractC2922u.b.INITIALIZED;
        this.f16905r = new A() { // from class: R4.g
            @Override // androidx.lifecycle.A
            public final void i(C c10, AbstractC2922u.a aVar) {
                AbstractC2922u.b bVarA = aVar.a();
                m mVar = this.f16872a;
                mVar.f16904q = bVarA;
                if (mVar.f16891c != null) {
                    for (C1808s c1808s : v.O0(mVar.f16894f)) {
                        c1808s.getClass();
                        c cVar = c1808s.f14727h;
                        cVar.getClass();
                        AbstractC2922u.b bVarA2 = aVar.a();
                        C1808s c1808s2 = cVar.f16849a;
                        c1808s2.getClass();
                        kotlin.jvm.internal.l.g(bVarA2, "<set-?>");
                        c1808s2.f14723d = bVarA2;
                        cVar.f16852d = aVar.a();
                        cVar.b();
                    }
                }
            }
        };
        this.f16906s = new T();
        this.f16907t = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.f16911y = new ArrayList();
        this.f16912z = q0.b(1, 0, Pj.a.DROP_OLDEST, 2);
    }

    public static G d(int i10, G g10, G g11, boolean z10) {
        if (g10.f14633b.f16919e == i10 && (g11 == null || (g10.equals(g11) && kotlin.jvm.internal.l.c(g10.f14634c, g11.f14634c)))) {
            return g10;
        }
        H h3 = g10 instanceof H ? (H) g10 : null;
        if (h3 == null) {
            h3 = g10.f14634c;
            kotlin.jvm.internal.l.d(h3);
        }
        return h3.f14644g.b(i10, h3, g11, z10);
    }

    public static /* synthetic */ void o(m mVar, C1808s c1808s) {
        mVar.n(c1808s, false, new C3148l<>());
    }

    public final void a(G g10, Bundle bundle, C1808s c1808s, List<C1808s> list) {
        C1808s c1808sPrevious;
        C1808s c1808sPrevious2;
        G g11 = c1808s.f14721b;
        boolean z10 = g11 instanceof InterfaceC1800j;
        C3148l<C1808s> c3148l = this.f16894f;
        if (!z10) {
            while (!c3148l.isEmpty() && (c3148l.last().f14721b instanceof InterfaceC1800j) && m(c3148l.last().f14721b.f14633b.f16919e, true, false)) {
            }
        }
        C3148l<C1808s> c3148l2 = new C3148l();
        boolean z11 = g10 instanceof H;
        C1812w c1812w = this.f16889a;
        C1808s c1808s2 = null;
        if (z11) {
            G g12 = g11;
            do {
                kotlin.jvm.internal.l.d(g12);
                g12 = g12.f14634c;
                if (g12 != null) {
                    ListIterator<C1808s> listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            c1808sPrevious2 = null;
                            break;
                        }
                        c1808sPrevious2 = listIterator.previous();
                    } while (!kotlin.jvm.internal.l.c(c1808sPrevious2.f14721b, g12));
                    C1808s c1808sA = c1808sPrevious2;
                    if (c1808sA == null) {
                        c1808sA = C1808s.a.a(c1812w.f14736c, g12, bundle, h(), this.f16902o);
                    }
                    c3148l2.addFirst(c1808sA);
                    if (!c3148l.isEmpty() && c3148l.last().f14721b == g12) {
                        o(this, c3148l.last());
                    }
                }
                if (g12 == null) {
                    break;
                }
            } while (g12 != g10);
        }
        G g13 = c3148l2.isEmpty() ? g11 : ((C1808s) c3148l2.first()).f14721b;
        while (g13 != null && c(g13.f14633b.f16919e, g13) != g13) {
            g13 = g13.f14634c;
            if (g13 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator<C1808s> listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        c1808sPrevious = null;
                        break;
                    }
                    c1808sPrevious = listIterator2.previous();
                } while (!kotlin.jvm.internal.l.c(c1808sPrevious.f14721b, g13));
                C1808s c1808sA2 = c1808sPrevious;
                if (c1808sA2 == null) {
                    c1808sA2 = C1808s.a.a(c1812w.f14736c, g13, g13.d(bundle2), h(), this.f16902o);
                }
                c3148l2.addFirst(c1808sA2);
            }
        }
        if (!c3148l2.isEmpty()) {
            g11 = ((C1808s) c3148l2.first()).f14721b;
        }
        while (!c3148l.isEmpty() && (c3148l.last().f14721b instanceof H)) {
            G g14 = c3148l.last().f14721b;
            kotlin.jvm.internal.l.e(g14, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((H) g14).f14644g.f16925b.e(g11.f14633b.f16919e) != null) {
                break;
            } else {
                o(this, c3148l.last());
            }
        }
        C1808s c1808sQ = c3148l.q();
        if (c1808sQ == null) {
            c1808sQ = (C1808s) c3148l2.q();
        }
        if (!kotlin.jvm.internal.l.c(c1808sQ != null ? c1808sQ.f14721b : null, this.f16891c)) {
            ListIterator<C1808s> listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                C1808s c1808sPrevious3 = listIterator3.previous();
                G g15 = c1808sPrevious3.f14721b;
                H h3 = this.f16891c;
                kotlin.jvm.internal.l.d(h3);
                if (kotlin.jvm.internal.l.c(g15, h3)) {
                    c1808s2 = c1808sPrevious3;
                    break;
                }
            }
            C1808s c1808sA3 = c1808s2;
            if (c1808sA3 == null) {
                e eVar = c1812w.f14736c;
                H h10 = this.f16891c;
                kotlin.jvm.internal.l.d(h10);
                H h11 = this.f16891c;
                kotlin.jvm.internal.l.d(h11);
                c1808sA3 = C1808s.a.a(eVar, h10, h11.d(bundle), h(), this.f16902o);
            }
            c3148l2.addFirst(c1808sA3);
        }
        for (C1808s c1808s3 : c3148l2) {
            Object obj = this.f16907t.get(this.f16906s.b(c1808s3.f14721b.f14632a));
            if (obj == null) {
                throw new IllegalStateException(B.a(new StringBuilder("NavigatorBackStack for "), g10.f14632a, " should already be created").toString());
            }
            ((C1812w.a) obj).j(c1808s3);
        }
        c3148l.addAll(c3148l2);
        c3148l.addLast(c1808s);
        for (C1808s c1808s4 : v.v0(c1808s, c3148l2)) {
            H h12 = c1808s4.f14721b.f14634c;
            if (h12 != null) {
                j(c1808s4, e(h12.f14633b.f16919e));
            }
        }
    }

    public final boolean b() {
        C3148l<C1808s> c3148l;
        while (true) {
            c3148l = this.f16894f;
            if (c3148l.isEmpty() || !(c3148l.last().f14721b instanceof H)) {
                break;
            }
            o(this, c3148l.last());
        }
        C1808s c1808sU = c3148l.u();
        ArrayList arrayList = this.f16911y;
        if (c1808sU != null) {
            arrayList.add(c1808sU);
        }
        this.f16910x++;
        t();
        int i10 = this.f16910x - 1;
        this.f16910x = i10;
        if (i10 == 0) {
            ArrayList<C1808s> arrayListO0 = v.O0(arrayList);
            arrayList.clear();
            for (C1808s c1808s : arrayListO0) {
                Iterator it = v.M0(this.f16903p).iterator();
                while (it.hasNext()) {
                    ((C1812w.b) it.next()).a(this.f16889a, c1808s.f14721b, c1808s.f14727h.a());
                }
                this.f16912z.a(c1808s);
            }
            ArrayList arrayListO1 = v.O0(c3148l);
            y0 y0Var = this.f16895g;
            y0Var.getClass();
            y0Var.j(null, arrayListO1);
            ArrayList arrayListP = p();
            y0 y0Var2 = this.f16897i;
            y0Var2.getClass();
            y0Var2.j(null, arrayListP);
        }
        return c1808sU != null;
    }

    public final G c(int i10, G g10) {
        G g11;
        H h3 = this.f16891c;
        if (h3 == null) {
            return null;
        }
        if (h3.f14633b.f16919e == i10) {
            if (g10 == null) {
                return h3;
            }
            if (kotlin.jvm.internal.l.c(h3, g10) && g10.f14634c == null) {
                return this.f16891c;
            }
        }
        C1808s c1808sU = this.f16894f.u();
        if (c1808sU == null || (g11 = c1808sU.f14721b) == null) {
            g11 = this.f16891c;
            kotlin.jvm.internal.l.d(g11);
        }
        return d(i10, g11, g10, false);
    }

    public final C1808s e(int i10) {
        C1808s c1808sPrevious;
        C3148l<C1808s> c3148l = this.f16894f;
        ListIterator<C1808s> listIterator = c3148l.listIterator(c3148l.size());
        do {
            if (!listIterator.hasPrevious()) {
                c1808sPrevious = null;
                break;
            }
            c1808sPrevious = listIterator.previous();
        } while (c1808sPrevious.f14721b.f14633b.f16919e != i10);
        C1808s c1808s = c1808sPrevious;
        if (c1808s != null) {
            return c1808s;
        }
        StringBuilder sbC = C1334e.c(i10, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        sbC.append(f());
        throw new IllegalArgumentException(sbC.toString().toString());
    }

    public final G f() {
        C1808s c1808sU = this.f16894f.u();
        if (c1808sU != null) {
            return c1808sU.f14721b;
        }
        return null;
    }

    public final H g() {
        H h3 = this.f16891c;
        if (h3 == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        kotlin.jvm.internal.l.e(h3, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return h3;
    }

    public final AbstractC2922u.b h() {
        return this.f16901n == null ? AbstractC2922u.b.CREATED : this.f16904q;
    }

    public final H i() {
        G g10;
        C1808s c1808sU = this.f16894f.u();
        if (c1808sU == null || (g10 = c1808sU.f14721b) == null) {
            g10 = this.f16891c;
            kotlin.jvm.internal.l.d(g10);
        }
        H h3 = g10 instanceof H ? (H) g10 : null;
        if (h3 != null) {
            return h3;
        }
        H h10 = g10.f14634c;
        kotlin.jvm.internal.l.d(h10);
        return h10;
    }

    public final void j(C1808s c1808s, C1808s c1808s2) {
        this.f16898j.put(c1808s, c1808s2);
        LinkedHashMap linkedHashMap = this.f16899k;
        if (linkedHashMap.get(c1808s2) == null) {
            linkedHashMap.put(c1808s2, new a());
        }
        Object obj = linkedHashMap.get(c1808s2);
        kotlin.jvm.internal.l.d(obj);
        ((a) obj).f16847a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118 A[LOOP:4: B:50:0x0112->B:52:0x0118, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x018b  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a4 A[LOOP:6: B:61:0x019e->B:63:0x01a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0196 A[SYNTHETIC] */
    public final void k(G node, Bundle bundle, L l, S.a aVar) {
        kotlin.jvm.internal.B b10;
        LinkedHashMap linkedHashMap;
        boolean z10;
        int iNextIndex;
        G g10;
        C3148l<C1808s> c3148l;
        H h3;
        int i10;
        int i11 = 1;
        kotlin.jvm.internal.l.g(node, "node");
        LinkedHashMap linkedHashMap2 = this.f16907t;
        Iterator it = linkedHashMap2.values().iterator();
        while (it.hasNext()) {
            ((C1812w.a) it.next()).f14701d = true;
        }
        kotlin.jvm.internal.B b11 = new kotlin.jvm.internal.B();
        boolean zM = (l == null || (i10 = l.f14651c) == -1) ? false : m(i10, l.f14652d, l.f14653e);
        Bundle bundleD = node.d(bundle);
        o oVar = node.f14633b;
        if (l != null && l.f14650b && this.l.containsKey(Integer.valueOf(oVar.f16919e))) {
            b11.f62965a = q(oVar.f16919e, bundleD, l, aVar);
            linkedHashMap = linkedHashMap2;
            z10 = false;
        } else {
            T t9 = this.f16906s;
            if (l == null || !l.f14649a) {
                b10 = b11;
                linkedHashMap = linkedHashMap2;
                z10 = false;
            } else {
                C3148l<C1808s> c3148l2 = this.f16894f;
                C1808s c1808sU = c3148l2.u();
                ListIterator<C1808s> listIterator = c3148l2.listIterator(c3148l2.d());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().f14721b == node) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    b10 = b11;
                    linkedHashMap = linkedHashMap2;
                    z10 = false;
                } else if (node instanceof H) {
                    int i12 = H.f14643h;
                    List listM = t.M(t.H(Fj.p.x(new a1(i11), (H) node), new e1(i11)));
                    if (c3148l2.f36250c - iNextIndex == listM.size()) {
                        List<C1808s> listSubList = c3148l2.subList(iNextIndex, c3148l2.f36250c);
                        ArrayList arrayList = new ArrayList(p042bi.p.A(listSubList, 10));
                        Iterator<T> it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((C1808s) it2.next()).f14721b.f14633b.f16919e));
                        }
                        if (arrayList.equals(listM)) {
                            c3148l = new C3148l();
                            while (p042bi.o.s(c3148l2) >= iNextIndex) {
                                C1808s c1808s = (C1808s) s.M(c3148l2);
                                s(c1808s);
                                C1808s c1808s2 = new C1808s(c1808s.f14720a, c1808s.f14721b, c1808s.f14721b.d(bundle), c1808s.f14723d, c1808s.f14724e, c1808s.f14725f, c1808s.f14726g);
                                AbstractC2922u.b bVar = c1808s.f14723d;
                                kotlin.jvm.internal.B b12 = b11;
                                c cVar = c1808s2.f14727h;
                                cVar.getClass();
                                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                kotlin.jvm.internal.l.g(bVar, "<set-?>");
                                cVar.f16852d = bVar;
                                AbstractC2922u.b maxState = c1808s.f14727h.f16859k;
                                kotlin.jvm.internal.l.g(maxState, "maxState");
                                cVar.f16859k = maxState;
                                cVar.b();
                                c3148l.addFirst(c1808s2);
                                b11 = b12;
                                linkedHashMap2 = linkedHashMap3;
                            }
                            b10 = b11;
                            linkedHashMap = linkedHashMap2;
                            for (C1808s c1808s3 : c3148l) {
                                h3 = c1808s3.f14721b.f14634c;
                                if (h3 != null) {
                                    j(c1808s3, e(h3.f14633b.f16919e));
                                }
                                c3148l2.addLast(c1808s3);
                            }
                            for (C1808s c1808s4 : c3148l) {
                                t9.b(c1808s4.f14721b.f14632a).f(c1808s4);
                            }
                            z10 = true;
                        }
                    }
                    b10 = b11;
                    linkedHashMap = linkedHashMap2;
                    z10 = false;
                } else if (c1808sU == null || (g10 = c1808sU.f14721b) == null || oVar.f16919e != g10.f14633b.f16919e) {
                    b10 = b11;
                    linkedHashMap = linkedHashMap2;
                    z10 = false;
                } else {
                    c3148l = new C3148l();
                    while (p042bi.o.s(c3148l2) >= iNextIndex) {
                        C1808s c1808s5 = (C1808s) s.M(c3148l2);
                        s(c1808s5);
                        C1808s c1808s6 = new C1808s(c1808s5.f14720a, c1808s5.f14721b, c1808s5.f14721b.d(bundle), c1808s5.f14723d, c1808s5.f14724e, c1808s5.f14725f, c1808s5.f14726g);
                        AbstractC2922u.b bVar2 = c1808s5.f14723d;
                        kotlin.jvm.internal.B b13 = b11;
                        c cVar2 = c1808s6.f14727h;
                        cVar2.getClass();
                        LinkedHashMap linkedHashMap4 = linkedHashMap2;
                        kotlin.jvm.internal.l.g(bVar2, "<set-?>");
                        cVar2.f16852d = bVar2;
                        AbstractC2922u.b maxState2 = c1808s5.f14727h.f16859k;
                        kotlin.jvm.internal.l.g(maxState2, "maxState");
                        cVar2.f16859k = maxState2;
                        cVar2.b();
                        c3148l.addFirst(c1808s6);
                        b11 = b13;
                        linkedHashMap2 = linkedHashMap4;
                    }
                    b10 = b11;
                    linkedHashMap = linkedHashMap2;
                    while (r0.hasNext()) {
                        h3 = c1808s3.f14721b.f14634c;
                        if (h3 != null) {
                            j(c1808s3, e(h3.f14633b.f16919e));
                        }
                        c3148l2.addLast(c1808s3);
                    }
                    while (r0.hasNext()) {
                        t9.b(c1808s4.f14721b.f14632a).f(c1808s4);
                    }
                    z10 = true;
                }
            }
            if (z10) {
                b11 = b10;
            } else {
                C1808s c1808sA = C1808s.a.a(this.f16889a.f14736c, node, bundleD, h(), this.f16902o);
                S sB = t9.b(node.f14632a);
                List<C1808s> listL = Bd.c.l(c1808sA);
                b11 = b10;
                this.f16908u = new f(b11, this, node, bundleD, 0);
                sB.d(listL, l, aVar);
                this.f16908u = null;
            }
        }
        this.f16890b.invoke();
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((C1812w.a) it3.next()).f14701d = false;
        }
        if (zM || b11.f62965a || z10) {
            b();
        } else {
            t();
        }
    }

    public final boolean l(int i10, boolean z10) {
        return m(i10, z10, false) && b();
    }

    public final boolean m(int i10, boolean z10, boolean z11) {
        G g10;
        m mVar;
        boolean z12;
        d dVar;
        o oVar;
        C3148l<C1808s> c3148l = this.f16894f;
        int i11 = 0;
        if (c3148l.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = v.x0(c3148l).iterator();
        do {
            if (!it.hasNext()) {
                g10 = null;
                break;
            }
            g10 = ((C1808s) it.next()).f14721b;
            S sB = this.f16906s.b(g10.f14632a);
            oVar = g10.f14633b;
            if (z10 || oVar.f16919e != i10) {
                arrayList.add(sB);
            }
        } while (oVar.f16919e != i10);
        if (g10 == null) {
            int i12 = G.f14631f;
            String message = "Ignoring popBackStack to destination " + G.a.a(this.f16889a.f14736c, i10) + " as it was not found on the current back stack";
            kotlin.jvm.internal.l.g(message, "message");
            return false;
        }
        kotlin.jvm.internal.B b10 = new kotlin.jvm.internal.B();
        C3148l c3148l2 = new C3148l();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                mVar = this;
                z12 = z11;
                break;
            }
            S navigator = (S) it2.next();
            kotlin.jvm.internal.B b11 = new kotlin.jvm.internal.B();
            C1808s popUpTo = c3148l.last();
            mVar = this;
            z12 = z11;
            h hVar = new h(b11, b10, mVar, z12, c3148l2);
            kotlin.jvm.internal.l.g(navigator, "navigator");
            kotlin.jvm.internal.l.g(popUpTo, "popUpTo");
            mVar.f16909v = hVar;
            navigator.i(popUpTo, z12);
            mVar.f16909v = null;
            if (!b11.f62965a) {
                break;
            }
            this = mVar;
            z11 = z12;
        }
        if (z12) {
            LinkedHashMap linkedHashMap = mVar.l;
            if (!z10) {
                w.a aVar = new w.a(new w(Fj.p.x(new a1(2), g10), new i(mVar, i11)));
                while (aVar.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((G) aVar.next()).f14633b.f16919e);
                    C1809t c1809t = (C1809t) c3148l2.q();
                    linkedHashMap.put(numValueOf, c1809t != null ? c1809t.f14728a.f16862a : null);
                }
            }
            if (!c3148l2.isEmpty()) {
                C1809t c1809t2 = (C1809t) c3148l2.first();
                w.a aVar2 = new w.a(new w(Fj.p.x(new c1(1), mVar.c(c1809t2.f14728a.f16863b, null)), new j(mVar, i11)));
                while (true) {
                    boolean zHasNext = aVar2.hasNext();
                    dVar = c1809t2.f14728a;
                    if (!zHasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((G) aVar2.next()).f14633b.f16919e), dVar.f16862a);
                }
                if (linkedHashMap.values().contains(dVar.f16862a)) {
                    mVar.f16900m.put(dVar.f16862a, c3148l2);
                }
            }
        }
        mVar.f16890b.invoke();
        return b10.f62965a;
    }

    public final void n(C1808s popUpTo, boolean z10, C3148l<C1809t> c3148l) {
        NavControllerViewModel navControllerViewModel;
        l0 l0Var;
        Set set;
        kotlin.jvm.internal.l.g(popUpTo, "popUpTo");
        C3148l<C1808s> c3148l2 = this.f16894f;
        C1808s c1808sLast = c3148l2.last();
        if (!kotlin.jvm.internal.l.c(c1808sLast, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.f14721b + ", which is not the top of the back stack (" + c1808sLast.f14721b + ')').toString());
        }
        s.M(c3148l2);
        C1812w.a aVar = (C1812w.a) this.f16907t.get(this.f16906s.b(c1808sLast.f14721b.f14632a));
        boolean z11 = true;
        if ((aVar == null || (l0Var = aVar.f14703f) == null || (set = (Set) l0Var.f16135a.getValue()) == null || !set.contains(c1808sLast)) && !this.f16899k.containsKey(c1808sLast)) {
            z11 = false;
        }
        AbstractC2922u.b bVar = c1808sLast.f14727h.f16858j.f31431d;
        AbstractC2922u.b bVar2 = AbstractC2922u.b.CREATED;
        if (bVar.a(bVar2)) {
            if (z10) {
                c1808sLast.a(bVar2);
                c3148l.addFirst(new C1809t(c1808sLast));
            }
            if (z11) {
                c1808sLast.a(bVar2);
            } else {
                c1808sLast.a(AbstractC2922u.b.DESTROYED);
                s(c1808sLast);
            }
        }
        if (z10 || z11 || (navControllerViewModel = this.f16902o) == null) {
            return;
        }
        navControllerViewModel.clear(c1808sLast.f14725f);
    }

    public final ArrayList p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f16907t.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((C1812w.a) it.next()).f14703f.f16135a.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C1808s c1808s = (C1808s) obj;
                if (!arrayList.contains(c1808s) && !c1808s.f14727h.f16859k.a(AbstractC2922u.b.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            s.D(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (C1808s c1808s2 : this.f16894f) {
            C1808s c1808s3 = c1808s2;
            if (!arrayList.contains(c1808s3) && c1808s3.f14727h.f16859k.a(AbstractC2922u.b.STARTED)) {
                arrayList3.add(c1808s2);
            }
        }
        s.D(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!(((C1808s) obj2).f14721b instanceof H)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    public final boolean q(int i10, final Bundle bundle, L l, S.a aVar) {
        G g10;
        C1808s c1808s;
        G g11;
        Bundle bundle2;
        LinkedHashMap linkedHashMap = this.l;
        if (!linkedHashMap.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i10));
        s.J(linkedHashMap.values(), new k(str, 0));
        C3148l<C1809t> c3148l = (C3148l) J.b(this.f16900m).remove(str);
        final ArrayList arrayList = new ArrayList();
        C1808s c1808sU = this.f16894f.u();
        if (c1808sU == null || (g10 = c1808sU.f14721b) == null) {
            g10 = g();
        }
        if (c3148l != null) {
            for (C1809t c1809t : c3148l) {
                G gD = d(c1809t.f14728a.f16863b, g10, null, true);
                d dVar = c1809t.f14728a;
                C1812w c1812w = this.f16889a;
                if (gD == null) {
                    int i11 = G.f14631f;
                    throw new IllegalStateException(("Restore State failed: destination " + G.a.a(c1812w.f14736c, dVar.f16863b) + " cannot be found from the current destination " + g10).toString());
                }
                e context = c1812w.f14736c;
                AbstractC2922u.b hostLifecycleState = h();
                NavControllerViewModel navControllerViewModel = this.f16902o;
                kotlin.jvm.internal.l.g(context, "context");
                kotlin.jvm.internal.l.g(hostLifecycleState, "hostLifecycleState");
                Bundle bundle3 = dVar.f16864c;
                if (bundle3 != null) {
                    bundle3.setClassLoader(context.f16866a.getClassLoader());
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                String id2 = dVar.f16862a;
                kotlin.jvm.internal.l.g(id2, "id");
                arrayList.add(new C1808s(context, gD, bundle2, hostLifecycleState, navControllerViewModel, id2, dVar.f16865d));
                g10 = gD;
            }
        }
        ArrayList<List<C1808s>> arrayList2 = new ArrayList();
        ArrayList<C1808s> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((C1808s) obj).f14721b instanceof H)) {
                arrayList3.add(obj);
            }
        }
        for (C1808s c1808s2 : arrayList3) {
            List list = (List) v.m0(arrayList2);
            if (kotlin.jvm.internal.l.c((list == null || (c1808s = (C1808s) v.l0(list)) == null || (g11 = c1808s.f14721b) == null) ? null : g11.f14632a, c1808s2.f14721b.f14632a)) {
                list.add(c1808s2);
            } else {
                arrayList2.add(p042bi.o.v(c1808s2));
            }
        }
        final kotlin.jvm.internal.B b10 = new kotlin.jvm.internal.B();
        for (List<C1808s> list2 : arrayList2) {
            S sB = this.f16906s.b(((C1808s) v.b0(list2)).f14721b.f14632a);
            final D d10 = new D();
            this.f16908u = new p308oi.l() { // from class: R4.l
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    List<C1808s> listSubList;
                    C1808s entry = (C1808s) obj2;
                    kotlin.jvm.internal.l.g(entry, "entry");
                    b10.f62965a = true;
                    ArrayList arrayList4 = arrayList;
                    int iIndexOf = arrayList4.indexOf(entry);
                    if (iIndexOf != -1) {
                        D d11 = d10;
                        int i12 = iIndexOf + 1;
                        listSubList = arrayList4.subList(d11.f62967a, i12);
                        d11.f62967a = i12;
                    } else {
                        listSubList = x.f36258a;
                    }
                    this.a(entry.f14721b, bundle, entry, listSubList);
                    return Unit.f62964a;
                }
            };
            sB.d(list2, l, aVar);
            this.f16908u = null;
        }
        return b10.f62965a;
    }

    public final void r(H h3, Bundle bundle) {
        Activity activity;
        C3148l<C1808s> c3148l = this.f16894f;
        if (!c3148l.isEmpty() && h() == AbstractC2922u.b.DESTROYED) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        int i10 = 0;
        if (kotlin.jvm.internal.l.c(this.f16891c, h3)) {
            q qVar = h3.f14644g;
            int iH = qVar.f16925b.h();
            while (i10 < iH) {
                G gI = qVar.f16925b.i(i10);
                H h10 = this.f16891c;
                kotlin.jvm.internal.l.d(h10);
                int iF = h10.f14644g.f16925b.f(i10);
                H h11 = this.f16891c;
                kotlin.jvm.internal.l.d(h11);
                c0<G> c0Var = h11.f14644g.f16925b;
                if (c0Var.f3595a) {
                    d0.a(c0Var);
                }
                int iA = G.a.a(c0Var.f3598d, iF, c0Var.f3596b);
                if (iA >= 0) {
                    Object[] objArr = c0Var.f3597c;
                    Object obj = objArr[iA];
                    objArr[iA] = gI;
                }
                i10++;
            }
            for (C1808s c1808s : c3148l) {
                int i11 = G.f14631f;
                p042bi.J jF = s.F(t.M(G.a.b(c1808s.f14721b)));
                G gY = this.f16891c;
                kotlin.jvm.internal.l.d(gY);
                Iterator it = jF.iterator();
                while (true) {
                    ListIterator<T> listIterator = ((bi.J.a) it).f36218a;
                    if (listIterator.hasPrevious()) {
                        G g10 = (G) listIterator.previous();
                        if (!kotlin.jvm.internal.l.c(g10, this.f16891c) || !kotlin.jvm.internal.l.c(gY, h3)) {
                            if (gY instanceof H) {
                                gY = ((H) gY).y(g10.f14633b.f16919e);
                                kotlin.jvm.internal.l.d(gY);
                            }
                        }
                    }
                }
                kotlin.jvm.internal.l.g(gY, "<set-?>");
                c1808s.f14721b = gY;
            }
            return;
        }
        H h12 = this.f16891c;
        LinkedHashMap linkedHashMap = this.f16907t;
        if (h12 != null) {
            for (Integer num : new ArrayList(this.l.keySet())) {
                kotlin.jvm.internal.l.d(num);
                int iIntValue = num.intValue();
                Iterator it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((C1812w.a) it2.next()).f14701d = true;
                }
                M m10 = new M();
                m10.f14669c = true;
                Unit unit = Unit.f62964a;
                boolean z10 = m10.f14668b;
                L.a aVar = m10.f14667a;
                aVar.f14658a = z10;
                aVar.f14659b = m10.f14669c;
                int i12 = m10.f14670d;
                boolean z11 = m10.f14671e;
                aVar.f14660c = i12;
                aVar.f14661d = false;
                aVar.f14662e = z11;
                boolean zQ = q(iIntValue, null, aVar.a(), null);
                Iterator it3 = linkedHashMap.values().iterator();
                while (it3.hasNext()) {
                    ((C1812w.a) it3.next()).f14701d = false;
                }
                if (zQ) {
                    m(iIntValue, true, false);
                }
            }
            m(h12.f14633b.f16919e, true, false);
        }
        this.f16891c = h3;
        Bundle bundle2 = this.f16892d;
        T t9 = this.f16906s;
        if (bundle2 != null && bundle2.containsKey("android-support-nav:controller:navigatorState:names")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names");
            if (stringArrayList == null) {
                B3.h.n("android-support-nav:controller:navigatorState:names");
                throw null;
            }
            for (String str : stringArrayList) {
                S sB = t9.b(str);
                if (bundle2.containsKey(str)) {
                    sB.g(p218k5.b.b(str, bundle2));
                }
            }
        }
        Bundle[] bundleArr = this.f16893e;
        C1812w c1812w = this.f16889a;
        if (bundleArr != null) {
            int length = bundleArr.length;
            while (i10 < length) {
                Bundle state = bundleArr[i10];
                kotlin.jvm.internal.l.g(state, "state");
                state.setClassLoader(C1809t.class.getClassLoader());
                String string = state.getString("nav-entry-state:id");
                if (string == null) {
                    B3.h.n("nav-entry-state:id");
                    throw null;
                }
                int iA2 = p218k5.b.a("nav-entry-state:destination-id", state);
                Bundle bundleB = p218k5.b.b("nav-entry-state:args", state);
                Bundle bundleB2 = p218k5.b.b("nav-entry-state:saved-state", state);
                G gC = c(iA2, null);
                if (gC == null) {
                    int i13 = G.f14631f;
                    StringBuilder sbH = C1151a.h("Restoring the Navigation back stack failed: destination ", G.a.a(c1812w.f14736c, iA2), " cannot be found from the current destination ");
                    sbH.append(f());
                    throw new IllegalStateException(sbH.toString());
                }
                e context = c1812w.f14736c;
                AbstractC2922u.b hostLifecycleState = h();
                NavControllerViewModel navControllerViewModel = this.f16902o;
                kotlin.jvm.internal.l.g(context, "context");
                kotlin.jvm.internal.l.g(hostLifecycleState, "hostLifecycleState");
                bundleB.setClassLoader(context.f16866a.getClassLoader());
                C1808s c1808s2 = new C1808s(context, gC, bundleB, hostLifecycleState, navControllerViewModel, string, bundleB2);
                S sB2 = t9.b(gC.f14632a);
                Object aVar2 = linkedHashMap.get(sB2);
                if (aVar2 == null) {
                    aVar2 = new C1812w.a(c1812w, sB2);
                    linkedHashMap.put(sB2, aVar2);
                }
                c3148l.addLast(c1808s2);
                ((C1812w.a) aVar2).j(c1808s2);
                H h13 = c1808s2.f14721b.f14634c;
                if (h13 != null) {
                    j(c1808s2, e(h13.f14633b.f16919e));
                }
                i10++;
            }
            this.f16890b.invoke();
            this.f16893e = null;
        }
        Collection collectionValues = p042bi.H.z(t9.f14697a).values();
        ArrayList<S> arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!((S) obj2).f14695b) {
                arrayList.add(obj2);
            }
        }
        for (S navigator : arrayList) {
            Object aVar3 = linkedHashMap.get(navigator);
            if (aVar3 == null) {
                c1812w.getClass();
                kotlin.jvm.internal.l.g(navigator, "navigator");
                aVar3 = new C1812w.a(c1812w, navigator);
                linkedHashMap.put(navigator, aVar3);
            }
            navigator.e((C1812w.a) aVar3);
        }
        if (this.f16891c == null || !c3148l.isEmpty()) {
            b();
            return;
        }
        if (c1812w.f14738e || (activity = c1812w.f14737d) == null || !c1812w.d(activity.getIntent())) {
            H h14 = this.f16891c;
            kotlin.jvm.internal.l.d(h14);
            k(h14, bundle, null, null);
        }
    }

    public final void s(C1808s child) {
        kotlin.jvm.internal.l.g(child, "child");
        C1808s c1808s = (C1808s) this.f16898j.remove(child);
        if (c1808s == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f16899k;
        a aVar = (a) linkedHashMap.get(c1808s);
        Integer numValueOf = aVar != null ? Integer.valueOf(aVar.f16847a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            C1812w.a aVar2 = (C1812w.a) this.f16907t.get(this.f16906s.b(c1808s.f14721b.f14632a));
            if (aVar2 != null) {
                aVar2.b(c1808s);
            }
            linkedHashMap.remove(c1808s);
        }
    }

    public final void t() {
        a aVar;
        l0 l0Var;
        Set set;
        ArrayList<C1808s> arrayListO0 = v.O0(this.f16894f);
        if (arrayListO0.isEmpty()) {
            return;
        }
        ArrayList arrayListV = p042bi.o.v(((C1808s) v.l0(arrayListO0)).f14721b);
        ArrayList arrayList = new ArrayList();
        if (v.l0(arrayListV) instanceof InterfaceC1800j) {
            Iterator it = v.x0(arrayListO0).iterator();
            while (it.hasNext()) {
                G g10 = ((C1808s) it.next()).f14721b;
                arrayList.add(g10);
                if (!(g10 instanceof InterfaceC1800j) && !(g10 instanceof H)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (C1808s c1808s : v.x0(arrayListO0)) {
            AbstractC2922u.b bVar = c1808s.f14727h.f16859k;
            G g11 = c1808s.f14721b;
            G g12 = (G) v.d0(arrayListV);
            if (g12 != null && g12.f14633b.f16919e == g11.f14633b.f16919e) {
                AbstractC2922u.b bVar2 = AbstractC2922u.b.RESUMED;
                if (bVar != bVar2) {
                    C1812w.a aVar2 = (C1812w.a) this.f16907t.get(this.f16906s.b(c1808s.f14721b.f14632a));
                    if (kotlin.jvm.internal.l.c((aVar2 == null || (l0Var = aVar2.f14703f) == null || (set = (Set) l0Var.f16135a.getValue()) == null) ? null : Boolean.valueOf(set.contains(c1808s)), Boolean.TRUE) || ((aVar = (a) this.f16899k.get(c1808s)) != null && aVar.f16847a.get() == 0)) {
                        map.put(c1808s, AbstractC2922u.b.STARTED);
                    } else {
                        map.put(c1808s, bVar2);
                    }
                }
                G g13 = (G) v.d0(arrayList);
                if (g13 != null && g13.f14633b.f16919e == g11.f14633b.f16919e) {
                    s.L(arrayList);
                }
                s.L(arrayListV);
                H h3 = g11.f14634c;
                if (h3 != null) {
                    arrayListV.add(h3);
                }
            } else if (arrayList.isEmpty() || g11.f14633b.f16919e != ((G) v.b0(arrayList)).f14633b.f16919e) {
                c1808s.a(AbstractC2922u.b.CREATED);
            } else {
                G g14 = (G) s.L(arrayList);
                if (bVar == AbstractC2922u.b.RESUMED) {
                    c1808s.a(AbstractC2922u.b.STARTED);
                } else {
                    AbstractC2922u.b bVar3 = AbstractC2922u.b.STARTED;
                    if (bVar != bVar3) {
                        map.put(c1808s, bVar3);
                    }
                }
                H h10 = g14.f14634c;
                if (h10 != null && !arrayList.contains(h10)) {
                    arrayList.add(h10);
                }
            }
        }
        for (C1808s c1808s2 : arrayListO0) {
            AbstractC2922u.b bVar4 = (AbstractC2922u.b) map.get(c1808s2);
            if (bVar4 != null) {
                c1808s2.a(bVar4);
            } else {
                c1808s2.f14727h.b();
            }
        }
    }
}
