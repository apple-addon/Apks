package p361R4;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import androidx.navigation.NavControllerViewModel;
import bi.C10056H;
import bi.C10058J;
import bi.C10073l;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.library3.C12947Q0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p035Bd.C0354c;
import p108F.C1204c0;
import p108F.C1206d0;
import p116F7.C1327j;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p128Fj.C1474w;
import p129G.C1476a;
import p150H.C1787a;
import p170I.C2094a1;
import p170I.C2100c1;
import p170I.C2106e1;
import p195J3.C2446B;
import p195J3.C2495e;
import p298O4.AbstractC4361S;
import p298O4.C4350G;
import p298O4.C4351H;
import p298O4.C4355L;
import p298O4.C4356M;
import p298O4.C4362T;
import p298O4.C4386s;
import p298O4.C4387t;
import p298O4.C4390w;
import p298O4.InterfaceC4377j;
import p334Pj.EnumC4675a;
import p355Qj.C4875l0;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p728k5.C19676b;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R4.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5016m {

    /* JADX INFO: renamed from: a */
    public final C4390w f17103a;

    /* JADX INFO: renamed from: b */
    public final C1327j f17104b;

    /* JADX INFO: renamed from: c */
    public C4351H f17105c;

    /* JADX INFO: renamed from: d */
    public Bundle f17106d;

    /* JADX INFO: renamed from: e */
    public Bundle[] f17107e;

    /* JADX INFO: renamed from: f */
    public final C10073l<C4386s> f17108f;

    /* JADX INFO: renamed from: g */
    public final C4901y0 f17109g;

    /* JADX INFO: renamed from: h */
    public final C4875l0 f17110h;

    /* JADX INFO: renamed from: i */
    public final C4901y0 f17111i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f17112j;

    /* JADX INFO: renamed from: k */
    public final LinkedHashMap f17113k;

    /* JADX INFO: renamed from: l */
    public final LinkedHashMap f17114l;

    /* JADX INFO: renamed from: m */
    public final LinkedHashMap f17115m;

    /* JADX INFO: renamed from: n */
    public InterfaceC9131C f17116n;

    /* JADX INFO: renamed from: o */
    public NavControllerViewModel f17117o;

    /* JADX INFO: renamed from: p */
    public final ArrayList f17118p;

    /* JADX INFO: renamed from: q */
    public AbstractC9187u.b f17119q;

    /* JADX INFO: renamed from: r */
    public final C5010g f17120r;

    /* JADX INFO: renamed from: s */
    public final C4362T f17121s;

    /* JADX INFO: renamed from: t */
    public final LinkedHashMap f17122t;

    /* JADX INFO: renamed from: u */
    public InterfaceC21233l<? super C4386s, Unit> f17123u;

    /* JADX INFO: renamed from: v */
    public C5011h f17124v;

    /* JADX INFO: renamed from: w */
    public final LinkedHashMap f17125w;

    /* JADX INFO: renamed from: x */
    public int f17126x;

    /* JADX INFO: renamed from: y */
    public final ArrayList f17127y;

    /* JADX INFO: renamed from: z */
    public final C4881o0 f17128z;

    /* JADX WARN: Type inference failed for: r3v10, types: [R4.g] */
    public C5016m(C4390w navController, C1327j c1327j) {
        C19981l.m26525g(navController, "navController");
        this.f17103a = navController;
        this.f17104b = c1327j;
        this.f17108f = new C10073l<>();
        C10085x c10085x = C10085x.f36819a;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(c10085x);
        this.f17109g = c4901y0M7132a;
        this.f17110h = C12947Q0.m16676f(c4901y0M7132a);
        this.f17111i = C4903z0.m7132a(c10085x);
        this.f17112j = new LinkedHashMap();
        this.f17113k = new LinkedHashMap();
        this.f17114l = new LinkedHashMap();
        this.f17115m = new LinkedHashMap();
        this.f17118p = new ArrayList();
        this.f17119q = AbstractC9187u.b.INITIALIZED;
        this.f17120r = new InterfaceC9129A() { // from class: R4.g
            @Override // androidx.lifecycle.InterfaceC9129A
            /* JADX INFO: renamed from: i */
            public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                AbstractC9187u.b bVarM12823a = aVar.m12823a();
                C5016m c5016m = this.f17086a;
                c5016m.f17119q = bVarM12823a;
                if (c5016m.f17105c != null) {
                    for (C4386s c4386s : C10083v.m14428O0(c5016m.f17108f)) {
                        c4386s.getClass();
                        C5006c c5006c = c4386s.f14915h;
                        c5006c.getClass();
                        AbstractC9187u.b bVarM12823a2 = aVar.m12823a();
                        C4386s c4386s2 = c5006c.f17062a;
                        c4386s2.getClass();
                        C19981l.m26525g(bVarM12823a2, "<set-?>");
                        c4386s2.f14911d = bVarM12823a2;
                        c5006c.f17065d = aVar.m12823a();
                        c5006c.m7300b();
                    }
                }
            }
        };
        this.f17121s = new C4362T();
        this.f17122t = new LinkedHashMap();
        this.f17125w = new LinkedHashMap();
        this.f17127y = new ArrayList();
        this.f17128z = C4885q0.m7125b(1, 0, EnumC4675a.DROP_OLDEST, 2);
    }

    /* JADX INFO: renamed from: d */
    public static C4350G m7301d(int i10, C4350G c4350g, C4350G c4350g2, boolean z10) {
        if (c4350g.f14820b.f17135e == i10 && (c4350g2 == null || (c4350g.equals(c4350g2) && C19981l.m26521c(c4350g.f14821c, c4350g2.f14821c)))) {
            return c4350g;
        }
        C4351H c4351h = c4350g instanceof C4351H ? (C4351H) c4350g : null;
        if (c4351h == null) {
            c4351h = c4350g.f14821c;
            C19981l.m26522d(c4351h);
        }
        return c4351h.f14831g.m7322b(i10, c4351h, c4350g2, z10);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m7302o(C5016m c5016m, C4386s c4386s) {
        c5016m.m7315n(c4386s, false, new C10073l<>());
    }

    /* JADX INFO: renamed from: a */
    public final void m7303a(C4350G c4350g, Bundle bundle, C4386s c4386s, List<C4386s> list) {
        C4386s c4386sPrevious;
        C4386s c4386sPrevious2;
        C4350G c4350g2 = c4386s.f14909b;
        boolean z10 = c4350g2 instanceof InterfaceC4377j;
        C10073l<C4386s> c10073l = this.f17108f;
        if (!z10) {
            while (!c10073l.isEmpty() && (c10073l.last().f14909b instanceof InterfaceC4377j) && m7314m(c10073l.last().f14909b.f14820b.f17135e, true, false)) {
            }
        }
        C10073l<C4386s> c10073l2 = new C10073l();
        boolean z11 = c4350g instanceof C4351H;
        C4390w c4390w = this.f17103a;
        C4386s c4386s2 = null;
        if (z11) {
            C4350G c4350g3 = c4350g2;
            do {
                C19981l.m26522d(c4350g3);
                c4350g3 = c4350g3.f14821c;
                if (c4350g3 != null) {
                    ListIterator<C4386s> listIterator = list.listIterator(list.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            c4386sPrevious2 = null;
                            break;
                        }
                        c4386sPrevious2 = listIterator.previous();
                    } while (!C19981l.m26521c(c4386sPrevious2.f14909b, c4350g3));
                    C4386s c4386sM6715a = c4386sPrevious2;
                    if (c4386sM6715a == null) {
                        c4386sM6715a = C4386s.a.m6715a(c4390w.f14924c, c4350g3, bundle, m7309h(), this.f17117o);
                    }
                    c10073l2.addFirst(c4386sM6715a);
                    if (!c10073l.isEmpty() && c10073l.last().f14909b == c4350g3) {
                        m7302o(this, c10073l.last());
                    }
                }
                if (c4350g3 == null) {
                    break;
                }
            } while (c4350g3 != c4350g);
        }
        C4350G c4350g4 = c10073l2.isEmpty() ? c4350g2 : ((C4386s) c10073l2.first()).f14909b;
        while (c4350g4 != null && m7305c(c4350g4.f14820b.f17135e, c4350g4) != c4350g4) {
            c4350g4 = c4350g4.f14821c;
            if (c4350g4 != null) {
                Bundle bundle2 = (bundle == null || !bundle.isEmpty()) ? bundle : null;
                ListIterator<C4386s> listIterator2 = list.listIterator(list.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        c4386sPrevious = null;
                        break;
                    }
                    c4386sPrevious = listIterator2.previous();
                } while (!C19981l.m26521c(c4386sPrevious.f14909b, c4350g4));
                C4386s c4386sM6715a2 = c4386sPrevious;
                if (c4386sM6715a2 == null) {
                    c4386sM6715a2 = C4386s.a.m6715a(c4390w.f14924c, c4350g4, c4350g4.m6662d(bundle2), m7309h(), this.f17117o);
                }
                c10073l2.addFirst(c4386sM6715a2);
            }
        }
        if (!c10073l2.isEmpty()) {
            c4350g2 = ((C4386s) c10073l2.first()).f14909b;
        }
        while (!c10073l.isEmpty() && (c10073l.last().f14909b instanceof C4351H)) {
            C4350G c4350g5 = c10073l.last().f14909b;
            C19981l.m26523e(c4350g5, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((C4351H) c4350g5).f14831g.f17141b.m2104e(c4350g2.f14820b.f17135e) != null) {
                break;
            } else {
                m7302o(this, c10073l.last());
            }
        }
        C4386s c4386sM14347q = c10073l.m14347q();
        if (c4386sM14347q == null) {
            c4386sM14347q = (C4386s) c10073l2.m14347q();
        }
        if (!C19981l.m26521c(c4386sM14347q != null ? c4386sM14347q.f14909b : null, this.f17105c)) {
            ListIterator<C4386s> listIterator3 = list.listIterator(list.size());
            while (listIterator3.hasPrevious()) {
                C4386s c4386sPrevious3 = listIterator3.previous();
                C4350G c4350g6 = c4386sPrevious3.f14909b;
                C4351H c4351h = this.f17105c;
                C19981l.m26522d(c4351h);
                if (C19981l.m26521c(c4350g6, c4351h)) {
                    c4386s2 = c4386sPrevious3;
                    break;
                }
            }
            C4386s c4386sM6715a3 = c4386s2;
            if (c4386sM6715a3 == null) {
                C5008e c5008e = c4390w.f14924c;
                C4351H c4351h2 = this.f17105c;
                C19981l.m26522d(c4351h2);
                C4351H c4351h3 = this.f17105c;
                C19981l.m26522d(c4351h3);
                c4386sM6715a3 = C4386s.a.m6715a(c5008e, c4351h2, c4351h3.m6662d(bundle), m7309h(), this.f17117o);
            }
            c10073l2.addFirst(c4386sM6715a3);
        }
        for (C4386s c4386s3 : c10073l2) {
            Object obj = this.f17122t.get(this.f17121s.m6697b(c4386s3.f14909b.f14819a));
            if (obj == null) {
                throw new IllegalStateException(C2446B.m3847a(new StringBuilder("NavigatorBackStack for "), c4350g.f14819a, " should already be created").toString());
            }
            ((C4390w.a) obj).m6724j(c4386s3);
        }
        c10073l.addAll(c10073l2);
        c10073l.addLast(c4386s);
        for (C4386s c4386s4 : C10083v.m14466v0(c4386s, c10073l2)) {
            C4351H c4351h4 = c4386s4.f14909b.f14821c;
            if (c4351h4 != null) {
                m7311j(c4386s4, m7306e(c4351h4.f14820b.f17135e));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7304b() {
        C10073l<C4386s> c10073l;
        while (true) {
            c10073l = this.f17108f;
            if (c10073l.isEmpty() || !(c10073l.last().f14909b instanceof C4351H)) {
                break;
            }
            m7302o(this, c10073l.last());
        }
        C4386s c4386sM14349u = c10073l.m14349u();
        ArrayList arrayList = this.f17127y;
        if (c4386sM14349u != null) {
            arrayList.add(c4386sM14349u);
        }
        this.f17126x++;
        m7320t();
        int i10 = this.f17126x - 1;
        this.f17126x = i10;
        if (i10 == 0) {
            ArrayList<C4386s> arrayListM14428O0 = C10083v.m14428O0(arrayList);
            arrayList.clear();
            for (C4386s c4386s : arrayListM14428O0) {
                Iterator it = C10083v.m14426M0(this.f17118p).iterator();
                while (it.hasNext()) {
                    ((C4390w.b) it.next()).mo5659a(this.f17103a, c4386s.f14909b, c4386s.f14915h.m7299a());
                }
                this.f17128z.mo7104a(c4386s);
            }
            ArrayList arrayListM14428O1 = C10083v.m14428O0(c10073l);
            C4901y0 c4901y0 = this.f17109g;
            c4901y0.getClass();
            c4901y0.m7131j(null, arrayListM14428O1);
            ArrayList arrayListM7316p = m7316p();
            C4901y0 c4901y1 = this.f17111i;
            c4901y1.getClass();
            c4901y1.m7131j(null, arrayListM7316p);
        }
        return c4386sM14349u != null;
    }

    /* JADX INFO: renamed from: c */
    public final C4350G m7305c(int i10, C4350G c4350g) {
        C4350G c4350g2;
        C4351H c4351h = this.f17105c;
        if (c4351h == null) {
            return null;
        }
        if (c4351h.f14820b.f17135e == i10) {
            if (c4350g == null) {
                return c4351h;
            }
            if (C19981l.m26521c(c4351h, c4350g) && c4350g.f14821c == null) {
                return this.f17105c;
            }
        }
        C4386s c4386sM14349u = this.f17108f.m14349u();
        if (c4386sM14349u == null || (c4350g2 = c4386sM14349u.f14909b) == null) {
            c4350g2 = this.f17105c;
            C19981l.m26522d(c4350g2);
        }
        return m7301d(i10, c4350g2, c4350g, false);
    }

    /* JADX INFO: renamed from: e */
    public final C4386s m7306e(int i10) {
        C4386s c4386sPrevious;
        C10073l<C4386s> c10073l = this.f17108f;
        ListIterator<C4386s> listIterator = c10073l.listIterator(c10073l.size());
        do {
            if (!listIterator.hasPrevious()) {
                c4386sPrevious = null;
                break;
            }
            c4386sPrevious = listIterator.previous();
        } while (c4386sPrevious.f14909b.f14820b.f17135e != i10);
        C4386s c4386s = c4386sPrevious;
        if (c4386s != null) {
            return c4386s;
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "No destination with ID ", " is on the NavController's back stack. The current destination is ");
        sbM3981c.append(m7307f());
        throw new IllegalArgumentException(sbM3981c.toString().toString());
    }

    /* JADX INFO: renamed from: f */
    public final C4350G m7307f() {
        C4386s c4386sM14349u = this.f17108f.m14349u();
        if (c4386sM14349u != null) {
            return c4386sM14349u.f14909b;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final C4351H m7308g() {
        C4351H c4351h = this.f17105c;
        if (c4351h == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        C19981l.m26523e(c4351h, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return c4351h;
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC9187u.b m7309h() {
        return this.f17116n == null ? AbstractC9187u.b.CREATED : this.f17119q;
    }

    /* JADX INFO: renamed from: i */
    public final C4351H m7310i() {
        C4350G c4350g;
        C4386s c4386sM14349u = this.f17108f.m14349u();
        if (c4386sM14349u == null || (c4350g = c4386sM14349u.f14909b) == null) {
            c4350g = this.f17105c;
            C19981l.m26522d(c4350g);
        }
        C4351H c4351h = c4350g instanceof C4351H ? (C4351H) c4350g : null;
        if (c4351h != null) {
            return c4351h;
        }
        C4351H c4351h2 = c4350g.f14821c;
        C19981l.m26522d(c4351h2);
        return c4351h2;
    }

    /* JADX INFO: renamed from: j */
    public final void m7311j(C4386s c4386s, C4386s c4386s2) {
        this.f17112j.put(c4386s, c4386s2);
        LinkedHashMap linkedHashMap = this.f17113k;
        if (linkedHashMap.get(c4386s2) == null) {
            linkedHashMap.put(c4386s2, new C5004a());
        }
        Object obj = linkedHashMap.get(c4386s2);
        C19981l.m26522d(obj);
        ((C5004a) obj).f17060a.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118 A[LOOP:4: B:50:0x0112->B:52:0x0118, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x018b  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a4 A[LOOP:6: B:61:0x019e->B:63:0x01a4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0196 A[SYNTHETIC] */
    /* JADX INFO: renamed from: k */
    public final void m7312k(C4350G node, Bundle bundle, C4355L c4355l, AbstractC4361S.a aVar) {
        C19960B c19960b;
        LinkedHashMap linkedHashMap;
        boolean z10;
        int iNextIndex;
        C4350G c4350g;
        C10073l<C4386s> c10073l;
        C4351H c4351h;
        int i10;
        int i11 = 1;
        C19981l.m26525g(node, "node");
        LinkedHashMap linkedHashMap2 = this.f17122t;
        Iterator it = linkedHashMap2.values().iterator();
        while (it.hasNext()) {
            ((C4390w.a) it.next()).f14889d = true;
        }
        C19960B c19960b2 = new C19960B();
        boolean zM7314m = (c4355l == null || (i10 = c4355l.f14838c) == -1) ? false : m7314m(i10, c4355l.f14839d, c4355l.f14840e);
        Bundle bundleM6662d = node.m6662d(bundle);
        C5018o c5018o = node.f14820b;
        if (c4355l != null && c4355l.f14837b && this.f17114l.containsKey(Integer.valueOf(c5018o.f17135e))) {
            c19960b2.f64583a = m7317q(c5018o.f17135e, bundleM6662d, c4355l, aVar);
            linkedHashMap = linkedHashMap2;
            z10 = false;
        } else {
            C4362T c4362t = this.f17121s;
            if (c4355l == null || !c4355l.f14836a) {
                c19960b = c19960b2;
                linkedHashMap = linkedHashMap2;
                z10 = false;
            } else {
                C10073l<C4386s> c10073l2 = this.f17108f;
                C4386s c4386sM14349u = c10073l2.m14349u();
                ListIterator<C4386s> listIterator = c10073l2.listIterator(c10073l2.mo1339d());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (listIterator.previous().f14909b == node) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex == -1) {
                    c19960b = c19960b2;
                    linkedHashMap = linkedHashMap2;
                    z10 = false;
                } else if (node instanceof C4351H) {
                    int i12 = C4351H.f14830h;
                    List listM2521M = C1471t.m2521M(C1471t.m2516H(C1467p.m2508x(new C2094a1(i11), (C4351H) node), new C2106e1(i11)));
                    if (c10073l2.f36811c - iNextIndex == listM2521M.size()) {
                        List<C4386s> listSubList = c10073l2.subList(iNextIndex, c10073l2.f36811c);
                        ArrayList arrayList = new ArrayList(C10077p.m14397A(listSubList, 10));
                        Iterator<T> it2 = listSubList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(Integer.valueOf(((C4386s) it2.next()).f14909b.f14820b.f17135e));
                        }
                        if (arrayList.equals(listM2521M)) {
                            c10073l = new C10073l();
                            while (C10076o.m14389s(c10073l2) >= iNextIndex) {
                                C4386s c4386s = (C4386s) C10080s.m14409M(c10073l2);
                                m7319s(c4386s);
                                C4386s c4386s2 = new C4386s(c4386s.f14908a, c4386s.f14909b, c4386s.f14909b.m6662d(bundle), c4386s.f14911d, c4386s.f14912e, c4386s.f14913f, c4386s.f14914g);
                                AbstractC9187u.b bVar = c4386s.f14911d;
                                C19960B c19960b3 = c19960b2;
                                C5006c c5006c = c4386s2.f14915h;
                                c5006c.getClass();
                                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                                C19981l.m26525g(bVar, "<set-?>");
                                c5006c.f17065d = bVar;
                                AbstractC9187u.b maxState = c4386s.f14915h.f17072k;
                                C19981l.m26525g(maxState, "maxState");
                                c5006c.f17072k = maxState;
                                c5006c.m7300b();
                                c10073l.addFirst(c4386s2);
                                c19960b2 = c19960b3;
                                linkedHashMap2 = linkedHashMap3;
                            }
                            c19960b = c19960b2;
                            linkedHashMap = linkedHashMap2;
                            for (C4386s c4386s3 : c10073l) {
                                c4351h = c4386s3.f14909b.f14821c;
                                if (c4351h != null) {
                                    m7311j(c4386s3, m7306e(c4351h.f14820b.f17135e));
                                }
                                c10073l2.addLast(c4386s3);
                            }
                            for (C4386s c4386s4 : c10073l) {
                                c4362t.m6697b(c4386s4.f14909b.f14819a).mo5674f(c4386s4);
                            }
                            z10 = true;
                        }
                    }
                    c19960b = c19960b2;
                    linkedHashMap = linkedHashMap2;
                    z10 = false;
                } else if (c4386sM14349u == null || (c4350g = c4386sM14349u.f14909b) == null || c5018o.f17135e != c4350g.f14820b.f17135e) {
                    c19960b = c19960b2;
                    linkedHashMap = linkedHashMap2;
                    z10 = false;
                } else {
                    c10073l = new C10073l();
                    while (C10076o.m14389s(c10073l2) >= iNextIndex) {
                        C4386s c4386s5 = (C4386s) C10080s.m14409M(c10073l2);
                        m7319s(c4386s5);
                        C4386s c4386s6 = new C4386s(c4386s5.f14908a, c4386s5.f14909b, c4386s5.f14909b.m6662d(bundle), c4386s5.f14911d, c4386s5.f14912e, c4386s5.f14913f, c4386s5.f14914g);
                        AbstractC9187u.b bVar2 = c4386s5.f14911d;
                        C19960B c19960b4 = c19960b2;
                        C5006c c5006c2 = c4386s6.f14915h;
                        c5006c2.getClass();
                        LinkedHashMap linkedHashMap4 = linkedHashMap2;
                        C19981l.m26525g(bVar2, "<set-?>");
                        c5006c2.f17065d = bVar2;
                        AbstractC9187u.b maxState2 = c4386s5.f14915h.f17072k;
                        C19981l.m26525g(maxState2, "maxState");
                        c5006c2.f17072k = maxState2;
                        c5006c2.m7300b();
                        c10073l.addFirst(c4386s6);
                        c19960b2 = c19960b4;
                        linkedHashMap2 = linkedHashMap4;
                    }
                    c19960b = c19960b2;
                    linkedHashMap = linkedHashMap2;
                    while (r0.hasNext()) {
                        c4351h = c4386s3.f14909b.f14821c;
                        if (c4351h != null) {
                            m7311j(c4386s3, m7306e(c4351h.f14820b.f17135e));
                        }
                        c10073l2.addLast(c4386s3);
                    }
                    while (r0.hasNext()) {
                        c4362t.m6697b(c4386s4.f14909b.f14819a).mo5674f(c4386s4);
                    }
                    z10 = true;
                }
            }
            if (z10) {
                c19960b2 = c19960b;
            } else {
                C4386s c4386sM6715a = C4386s.a.m6715a(this.f17103a.f14924c, node, bundleM6662d, m7309h(), this.f17117o);
                AbstractC4361S abstractC4361SM6697b = c4362t.m6697b(node.f14819a);
                List<C4386s> listM568l = C0354c.m568l(c4386sM6715a);
                c19960b2 = c19960b;
                this.f17123u = new C5009f(c19960b2, this, node, bundleM6662d, 0);
                abstractC4361SM6697b.mo5672d(listM568l, c4355l, aVar);
                this.f17123u = null;
            }
        }
        this.f17104b.invoke();
        Iterator it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            ((C4390w.a) it3.next()).f14889d = false;
        }
        if (zM7314m || c19960b2.f64583a || z10) {
            m7304b();
        } else {
            m7320t();
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m7313l(int i10, boolean z10) {
        return m7314m(i10, z10, false) && m7304b();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7314m(int i10, boolean z10, boolean z11) {
        C4350G c4350g;
        C5016m c5016m;
        boolean z12;
        C5007d c5007d;
        C5018o c5018o;
        C10073l<C4386s> c10073l = this.f17108f;
        int i11 = 0;
        if (c10073l.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = C10083v.m14468x0(c10073l).iterator();
        do {
            if (!it.hasNext()) {
                c4350g = null;
                break;
            }
            c4350g = ((C4386s) it.next()).f14909b;
            AbstractC4361S abstractC4361SM6697b = this.f17121s.m6697b(c4350g.f14819a);
            c5018o = c4350g.f14820b;
            if (z10 || c5018o.f17135e != i10) {
                arrayList.add(abstractC4361SM6697b);
            }
        } while (c5018o.f17135e != i10);
        if (c4350g == null) {
            int i12 = C4350G.f14818f;
            String message = "Ignoring popBackStack to destination " + C4350G.a.m6668a(this.f17103a.f14924c, i10) + " as it was not found on the current back stack";
            C19981l.m26525g(message, "message");
            return false;
        }
        C19960B c19960b = new C19960B();
        C10073l c10073l2 = new C10073l();
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                c5016m = this;
                z12 = z11;
                break;
            }
            AbstractC4361S navigator = (AbstractC4361S) it2.next();
            C19960B c19960b2 = new C19960B();
            C4386s popUpTo = c10073l.last();
            c5016m = this;
            z12 = z11;
            C5011h c5011h = new C5011h(c19960b2, c19960b, c5016m, z12, c10073l2);
            C19981l.m26525g(navigator, "navigator");
            C19981l.m26525g(popUpTo, "popUpTo");
            c5016m.f17124v = c5011h;
            navigator.mo5675i(popUpTo, z12);
            c5016m.f17124v = null;
            if (!c19960b2.f64583a) {
                break;
            }
            this = c5016m;
            z11 = z12;
        }
        if (z12) {
            LinkedHashMap linkedHashMap = c5016m.f17114l;
            if (!z10) {
                C1474w.a aVar = new C1474w.a(new C1474w(C1467p.m2508x(new C2094a1(2), c4350g), new C5012i(c5016m, i11)));
                while (aVar.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((C4350G) aVar.next()).f14820b.f17135e);
                    C4387t c4387t = (C4387t) c10073l2.m14347q();
                    linkedHashMap.put(numValueOf, c4387t != null ? c4387t.f14916a.f17076a : null);
                }
            }
            if (!c10073l2.isEmpty()) {
                C4387t c4387t2 = (C4387t) c10073l2.first();
                C1474w.a aVar2 = new C1474w.a(new C1474w(C1467p.m2508x(new C2100c1(1), c5016m.m7305c(c4387t2.f14916a.f17077b, null)), new C5013j(c5016m, i11)));
                while (true) {
                    boolean zHasNext = aVar2.hasNext();
                    c5007d = c4387t2.f14916a;
                    if (!zHasNext) {
                        break;
                    }
                    linkedHashMap.put(Integer.valueOf(((C4350G) aVar2.next()).f14820b.f17135e), c5007d.f17076a);
                }
                if (linkedHashMap.values().contains(c5007d.f17076a)) {
                    c5016m.f17115m.put(c5007d.f17076a, c10073l2);
                }
            }
        }
        c5016m.f17104b.invoke();
        return c19960b.f64583a;
    }

    /* JADX INFO: renamed from: n */
    public final void m7315n(C4386s popUpTo, boolean z10, C10073l<C4387t> c10073l) {
        NavControllerViewModel navControllerViewModel;
        C4875l0 c4875l0;
        Set set;
        C19981l.m26525g(popUpTo, "popUpTo");
        C10073l<C4386s> c10073l2 = this.f17108f;
        C4386s c4386sLast = c10073l2.last();
        if (!C19981l.m26521c(c4386sLast, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.f14909b + ", which is not the top of the back stack (" + c4386sLast.f14909b + ')').toString());
        }
        C10080s.m14409M(c10073l2);
        C4390w.a aVar = (C4390w.a) this.f17122t.get(this.f17121s.m6697b(c4386sLast.f14909b.f14819a));
        boolean z11 = true;
        if ((aVar == null || (c4875l0 = aVar.f14891f) == null || (set = (Set) c4875l0.f16334a.getValue()) == null || !set.contains(c4386sLast)) && !this.f17113k.containsKey(c4386sLast)) {
            z11 = false;
        }
        AbstractC9187u.b bVar = c4386sLast.f14915h.f17071j.f31896d;
        AbstractC9187u.b bVar2 = AbstractC9187u.b.CREATED;
        if (bVar.m12827a(bVar2)) {
            if (z10) {
                c4386sLast.m6714a(bVar2);
                c10073l.addFirst(new C4387t(c4386sLast));
            }
            if (z11) {
                c4386sLast.m6714a(bVar2);
            } else {
                c4386sLast.m6714a(AbstractC9187u.b.DESTROYED);
                m7319s(c4386sLast);
            }
        }
        if (z10 || z11 || (navControllerViewModel = this.f17117o) == null) {
            return;
        }
        navControllerViewModel.clear(c4386sLast.f14913f);
    }

    /* JADX INFO: renamed from: p */
    public final ArrayList m7316p() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f17122t.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((C4390w.a) it.next()).f14891f.f16334a.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                C4386s c4386s = (C4386s) obj;
                if (!arrayList.contains(c4386s) && !c4386s.f14915h.f17072k.m12827a(AbstractC9187u.b.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            C10080s.m14400D(arrayList2, arrayList);
        }
        ArrayList arrayList3 = new ArrayList();
        for (C4386s c4386s2 : this.f17108f) {
            C4386s c4386s3 = c4386s2;
            if (!arrayList.contains(c4386s3) && c4386s3.f14915h.f17072k.m12827a(AbstractC9187u.b.STARTED)) {
                arrayList3.add(c4386s2);
            }
        }
        C10080s.m14400D(arrayList3, arrayList);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!(((C4386s) obj2).f14909b instanceof C4351H)) {
                arrayList4.add(obj2);
            }
        }
        return arrayList4;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m7317q(int i10, final Bundle bundle, C4355L c4355l, AbstractC4361S.a aVar) {
        C4350G c4350gM7308g;
        C4386s c4386s;
        C4350G c4350g;
        Bundle bundle2;
        LinkedHashMap linkedHashMap = this.f17114l;
        if (!linkedHashMap.containsKey(Integer.valueOf(i10))) {
            return false;
        }
        String str = (String) linkedHashMap.get(Integer.valueOf(i10));
        C10080s.m14406J(linkedHashMap.values(), new C5014k(str, 0));
        C10073l<C4387t> c10073l = (C10073l) C19968J.m26504b(this.f17115m).remove(str);
        final ArrayList arrayList = new ArrayList();
        C4386s c4386sM14349u = this.f17108f.m14349u();
        if (c4386sM14349u == null || (c4350gM7308g = c4386sM14349u.f14909b) == null) {
            c4350gM7308g = m7308g();
        }
        if (c10073l != null) {
            for (C4387t c4387t : c10073l) {
                C4350G c4350gM7301d = m7301d(c4387t.f14916a.f17077b, c4350gM7308g, null, true);
                C5007d c5007d = c4387t.f14916a;
                C4390w c4390w = this.f17103a;
                if (c4350gM7301d == null) {
                    int i11 = C4350G.f14818f;
                    throw new IllegalStateException(("Restore State failed: destination " + C4350G.a.m6668a(c4390w.f14924c, c5007d.f17077b) + " cannot be found from the current destination " + c4350gM7308g).toString());
                }
                C5008e context = c4390w.f14924c;
                AbstractC9187u.b hostLifecycleState = m7309h();
                NavControllerViewModel navControllerViewModel = this.f17117o;
                C19981l.m26525g(context, "context");
                C19981l.m26525g(hostLifecycleState, "hostLifecycleState");
                Bundle bundle3 = c5007d.f17078c;
                if (bundle3 != null) {
                    bundle3.setClassLoader(context.f17080a.getClassLoader());
                    bundle2 = bundle3;
                } else {
                    bundle2 = null;
                }
                String id2 = c5007d.f17076a;
                C19981l.m26525g(id2, "id");
                arrayList.add(new C4386s(context, c4350gM7301d, bundle2, hostLifecycleState, navControllerViewModel, id2, c5007d.f17079d));
                c4350gM7308g = c4350gM7301d;
            }
        }
        ArrayList<List<C4386s>> arrayList2 = new ArrayList();
        ArrayList<C4386s> arrayList3 = new ArrayList();
        for (Object obj : arrayList) {
            if (!(((C4386s) obj).f14909b instanceof C4351H)) {
                arrayList3.add(obj);
            }
        }
        for (C4386s c4386s2 : arrayList3) {
            List list = (List) C10083v.m14457m0(arrayList2);
            if (C19981l.m26521c((list == null || (c4386s = (C4386s) C10083v.m14456l0(list)) == null || (c4350g = c4386s.f14909b) == null) ? null : c4350g.f14819a, c4386s2.f14909b.f14819a)) {
                list.add(c4386s2);
            } else {
                arrayList2.add(C10076o.m14392v(c4386s2));
            }
        }
        final C19960B c19960b = new C19960B();
        for (List<C4386s> list2 : arrayList2) {
            AbstractC4361S abstractC4361SM6697b = this.f17121s.m6697b(((C4386s) C10083v.m14446b0(list2)).f14909b.f14819a);
            final C19962D c19962d = new C19962D();
            this.f17123u = new InterfaceC21233l() { // from class: R4.l
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    List<C4386s> listSubList;
                    C4386s entry = (C4386s) obj2;
                    C19981l.m26525g(entry, "entry");
                    c19960b.f64583a = true;
                    ArrayList arrayList4 = arrayList;
                    int iIndexOf = arrayList4.indexOf(entry);
                    if (iIndexOf != -1) {
                        C19962D c19962d2 = c19962d;
                        int i12 = iIndexOf + 1;
                        listSubList = arrayList4.subList(c19962d2.f64585a, i12);
                        c19962d2.f64585a = i12;
                    } else {
                        listSubList = C10085x.f36819a;
                    }
                    this.m7303a(entry.f14909b, bundle, entry, listSubList);
                    return Unit.f64582a;
                }
            };
            abstractC4361SM6697b.mo5672d(list2, c4355l, aVar);
            this.f17123u = null;
        }
        return c19960b.f64583a;
    }

    /* JADX INFO: renamed from: r */
    public final void m7318r(C4351H c4351h, Bundle bundle) {
        Activity activity;
        C10073l<C4386s> c10073l = this.f17108f;
        if (!c10073l.isEmpty() && m7309h() == AbstractC9187u.b.DESTROYED) {
            throw new IllegalStateException("You cannot set a new graph on a NavController with entries on the back stack after the NavController has been destroyed. Please ensure that your NavHost has the same lifetime as your NavController.");
        }
        int i10 = 0;
        if (C19981l.m26521c(this.f17105c, c4351h)) {
            C5020q c5020q = c4351h.f14831g;
            int iM2107h = c5020q.f17141b.m2107h();
            while (i10 < iM2107h) {
                C4350G c4350gM2108i = c5020q.f17141b.m2108i(i10);
                C4351H c4351h2 = this.f17105c;
                C19981l.m26522d(c4351h2);
                int iM2105f = c4351h2.f14831g.f17141b.m2105f(i10);
                C4351H c4351h3 = this.f17105c;
                C19981l.m26522d(c4351h3);
                C1204c0<C4350G> c1204c0 = c4351h3.f14831g.f17141b;
                if (c1204c0.f3605a) {
                    C1206d0.m2109a(c1204c0);
                }
                int iM2526a = C1476a.m2526a(c1204c0.f3608d, iM2105f, c1204c0.f3606b);
                if (iM2526a >= 0) {
                    Object[] objArr = c1204c0.f3607c;
                    Object obj = objArr[iM2526a];
                    objArr[iM2526a] = c4350gM2108i;
                }
                i10++;
            }
            for (C4386s c4386s : c10073l) {
                int i11 = C4350G.f14818f;
                C10058J c10058jM14402F = C10080s.m14402F(C1471t.m2521M(C4350G.a.m6669b(c4386s.f14909b)));
                C4350G c4350gM6673y = this.f17105c;
                C19981l.m26522d(c4350gM6673y);
                Iterator it = c10058jM14402F.iterator();
                while (true) {
                    ListIterator<T> listIterator = ((C10058J.a) it).f36779a;
                    if (listIterator.hasPrevious()) {
                        C4350G c4350g = (C4350G) listIterator.previous();
                        if (!C19981l.m26521c(c4350g, this.f17105c) || !C19981l.m26521c(c4350gM6673y, c4351h)) {
                            if (c4350gM6673y instanceof C4351H) {
                                c4350gM6673y = ((C4351H) c4350gM6673y).m6673y(c4350g.f14820b.f17135e);
                                C19981l.m26522d(c4350gM6673y);
                            }
                        }
                    }
                }
                C19981l.m26525g(c4350gM6673y, "<set-?>");
                c4386s.f14909b = c4350gM6673y;
            }
            return;
        }
        C4351H c4351h4 = this.f17105c;
        LinkedHashMap linkedHashMap = this.f17122t;
        if (c4351h4 != null) {
            for (Integer num : new ArrayList(this.f17114l.keySet())) {
                C19981l.m26522d(num);
                int iIntValue = num.intValue();
                Iterator it2 = linkedHashMap.values().iterator();
                while (it2.hasNext()) {
                    ((C4390w.a) it2.next()).f14889d = true;
                }
                C4356M c4356m = new C4356M();
                c4356m.f14856c = true;
                Unit unit = Unit.f64582a;
                boolean z10 = c4356m.f14855b;
                C4355L.a aVar = c4356m.f14854a;
                aVar.f14845a = z10;
                aVar.f14846b = c4356m.f14856c;
                int i12 = c4356m.f14857d;
                boolean z11 = c4356m.f14858e;
                aVar.f14847c = i12;
                aVar.f14848d = false;
                aVar.f14849e = z11;
                boolean zM7317q = m7317q(iIntValue, null, aVar.m6679a(), null);
                Iterator it3 = linkedHashMap.values().iterator();
                while (it3.hasNext()) {
                    ((C4390w.a) it3.next()).f14889d = false;
                }
                if (zM7317q) {
                    m7314m(iIntValue, true, false);
                }
            }
            m7314m(c4351h4.f14820b.f17135e, true, false);
        }
        this.f17105c = c4351h;
        Bundle bundle2 = this.f17106d;
        C4362T c4362t = this.f17121s;
        if (bundle2 != null && bundle2.containsKey("android-support-nav:controller:navigatorState:names")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names");
            if (stringArrayList == null) {
                C0236h.m493n("android-support-nav:controller:navigatorState:names");
                throw null;
            }
            for (String str : stringArrayList) {
                AbstractC4361S abstractC4361SM6697b = c4362t.m6697b(str);
                if (bundle2.containsKey(str)) {
                    abstractC4361SM6697b.mo6693g(C19676b.m26254b(str, bundle2));
                }
            }
        }
        Bundle[] bundleArr = this.f17107e;
        C4390w c4390w = this.f17103a;
        if (bundleArr != null) {
            int length = bundleArr.length;
            while (i10 < length) {
                Bundle state = bundleArr[i10];
                C19981l.m26525g(state, "state");
                state.setClassLoader(C4387t.class.getClassLoader());
                String string = state.getString("nav-entry-state:id");
                if (string == null) {
                    C0236h.m493n("nav-entry-state:id");
                    throw null;
                }
                int iM26253a = C19676b.m26253a("nav-entry-state:destination-id", state);
                Bundle bundleM26254b = C19676b.m26254b("nav-entry-state:args", state);
                Bundle bundleM26254b2 = C19676b.m26254b("nav-entry-state:saved-state", state);
                C4350G c4350gM7305c = m7305c(iM26253a, null);
                if (c4350gM7305c == null) {
                    int i13 = C4350G.f14818f;
                    StringBuilder sbM3022h = C1787a.m3022h("Restoring the Navigation back stack failed: destination ", C4350G.a.m6668a(c4390w.f14924c, iM26253a), " cannot be found from the current destination ");
                    sbM3022h.append(m7307f());
                    throw new IllegalStateException(sbM3022h.toString());
                }
                C5008e context = c4390w.f14924c;
                AbstractC9187u.b hostLifecycleState = m7309h();
                NavControllerViewModel navControllerViewModel = this.f17117o;
                C19981l.m26525g(context, "context");
                C19981l.m26525g(hostLifecycleState, "hostLifecycleState");
                bundleM26254b.setClassLoader(context.f17080a.getClassLoader());
                C4386s c4386s2 = new C4386s(context, c4350gM7305c, bundleM26254b, hostLifecycleState, navControllerViewModel, string, bundleM26254b2);
                AbstractC4361S abstractC4361SM6697b2 = c4362t.m6697b(c4350gM7305c.f14819a);
                Object aVar2 = linkedHashMap.get(abstractC4361SM6697b2);
                if (aVar2 == null) {
                    aVar2 = new C4390w.a(c4390w, abstractC4361SM6697b2);
                    linkedHashMap.put(abstractC4361SM6697b2, aVar2);
                }
                c10073l.addLast(c4386s2);
                ((C4390w.a) aVar2).m6724j(c4386s2);
                C4351H c4351h5 = c4386s2.f14909b.f14821c;
                if (c4351h5 != null) {
                    m7311j(c4386s2, m7306e(c4351h5.f14820b.f17135e));
                }
                i10++;
            }
            this.f17104b.invoke();
            this.f17107e = null;
        }
        Collection collectionValues = C10056H.m14331z(c4362t.f14885a).values();
        ArrayList<AbstractC4361S> arrayList = new ArrayList();
        for (Object obj2 : collectionValues) {
            if (!((AbstractC4361S) obj2).f14883b) {
                arrayList.add(obj2);
            }
        }
        for (AbstractC4361S navigator : arrayList) {
            Object aVar3 = linkedHashMap.get(navigator);
            if (aVar3 == null) {
                c4390w.getClass();
                C19981l.m26525g(navigator, "navigator");
                aVar3 = new C4390w.a(c4390w, navigator);
                linkedHashMap.put(navigator, aVar3);
            }
            navigator.mo5673e((C4390w.a) aVar3);
        }
        if (this.f17105c == null || !c10073l.isEmpty()) {
            m7304b();
            return;
        }
        if (c4390w.f14926e || (activity = c4390w.f14925d) == null || !c4390w.m6719d(activity.getIntent())) {
            C4351H c4351h6 = this.f17105c;
            C19981l.m26522d(c4351h6);
            m7312k(c4351h6, bundle, null, null);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m7319s(C4386s child) {
        C19981l.m26525g(child, "child");
        C4386s c4386s = (C4386s) this.f17112j.remove(child);
        if (c4386s == null) {
            return;
        }
        LinkedHashMap linkedHashMap = this.f17113k;
        C5004a c5004a = (C5004a) linkedHashMap.get(c4386s);
        Integer numValueOf = c5004a != null ? Integer.valueOf(c5004a.f17060a.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            C4390w.a aVar = (C4390w.a) this.f17122t.get(this.f17121s.m6697b(c4386s.f14909b.f14819a));
            if (aVar != null) {
                aVar.mo6700b(c4386s);
            }
            linkedHashMap.remove(c4386s);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m7320t() {
        C5004a c5004a;
        C4875l0 c4875l0;
        Set set;
        ArrayList<C4386s> arrayListM14428O0 = C10083v.m14428O0(this.f17108f);
        if (arrayListM14428O0.isEmpty()) {
            return;
        }
        ArrayList arrayListM14392v = C10076o.m14392v(((C4386s) C10083v.m14456l0(arrayListM14428O0)).f14909b);
        ArrayList arrayList = new ArrayList();
        if (C10083v.m14456l0(arrayListM14392v) instanceof InterfaceC4377j) {
            Iterator it = C10083v.m14468x0(arrayListM14428O0).iterator();
            while (it.hasNext()) {
                C4350G c4350g = ((C4386s) it.next()).f14909b;
                arrayList.add(c4350g);
                if (!(c4350g instanceof InterfaceC4377j) && !(c4350g instanceof C4351H)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (C4386s c4386s : C10083v.m14468x0(arrayListM14428O0)) {
            AbstractC9187u.b bVar = c4386s.f14915h.f17072k;
            C4350G c4350g2 = c4386s.f14909b;
            C4350G c4350g3 = (C4350G) C10083v.m14448d0(arrayListM14392v);
            if (c4350g3 != null && c4350g3.f14820b.f17135e == c4350g2.f14820b.f17135e) {
                AbstractC9187u.b bVar2 = AbstractC9187u.b.RESUMED;
                if (bVar != bVar2) {
                    C4390w.a aVar = (C4390w.a) this.f17122t.get(this.f17121s.m6697b(c4386s.f14909b.f14819a));
                    if (C19981l.m26521c((aVar == null || (c4875l0 = aVar.f14891f) == null || (set = (Set) c4875l0.f16334a.getValue()) == null) ? null : Boolean.valueOf(set.contains(c4386s)), Boolean.TRUE) || ((c5004a = (C5004a) this.f17113k.get(c4386s)) != null && c5004a.f17060a.get() == 0)) {
                        map.put(c4386s, AbstractC9187u.b.STARTED);
                    } else {
                        map.put(c4386s, bVar2);
                    }
                }
                C4350G c4350g4 = (C4350G) C10083v.m14448d0(arrayList);
                if (c4350g4 != null && c4350g4.f14820b.f17135e == c4350g2.f14820b.f17135e) {
                    C10080s.m14408L(arrayList);
                }
                C10080s.m14408L(arrayListM14392v);
                C4351H c4351h = c4350g2.f14821c;
                if (c4351h != null) {
                    arrayListM14392v.add(c4351h);
                }
            } else if (arrayList.isEmpty() || c4350g2.f14820b.f17135e != ((C4350G) C10083v.m14446b0(arrayList)).f14820b.f17135e) {
                c4386s.m6714a(AbstractC9187u.b.CREATED);
            } else {
                C4350G c4350g5 = (C4350G) C10080s.m14408L(arrayList);
                if (bVar == AbstractC9187u.b.RESUMED) {
                    c4386s.m6714a(AbstractC9187u.b.STARTED);
                } else {
                    AbstractC9187u.b bVar3 = AbstractC9187u.b.STARTED;
                    if (bVar != bVar3) {
                        map.put(c4386s, bVar3);
                    }
                }
                C4351H c4351h2 = c4350g5.f14821c;
                if (c4351h2 != null && !arrayList.contains(c4351h2)) {
                    arrayList.add(c4351h2);
                }
            }
        }
        for (C4386s c4386s2 : arrayListM14428O0) {
            AbstractC9187u.b bVar4 = (AbstractC9187u.b) map.get(c4386s2);
            if (bVar4 != null) {
                c4386s2.m6714a(bVar4);
            } else {
                c4386s2.f14915h.m7300b();
            }
        }
    }
}
