package p048C4;

import bi.C10085x;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p085Dj.C0904a;
import p106Ei.InterfaceC1132b;
import p151H0.C1854j;
import p151H0.C1860p;
import p355Qj.C4877m0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4899x0;
import p371Re.InterfaceC5193Q;
import p389Sb.C5833B3;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.C25507A1;
import p984z0.C25512C0;
import p984z0.C25525G1;
import p984z0.C25538M;
import p984z0.C25555V;
import p984z0.C25627u1;
import p984z0.C25630v1;
import p984z0.C25636x1;
import p984z0.C25642z1;
import p984z0.InterfaceC25542O;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p984z0.InterfaceC25624t1;

/* JADX INFO: renamed from: C4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0558f implements InterfaceC5193Q, C0904a.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1879a;

    public /* synthetic */ C0558f(int i10) {
        this.f1879a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC25623t0 m1088b(InterfaceC4864g interfaceC4864g, Object obj, InterfaceC18310e interfaceC18310e, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        if ((i11 & 2) != 0) {
            interfaceC18310e = C18311f.f58862a;
        }
        boolean zMo31797C = interfaceC25604n.mo31797C(interfaceC18310e) | interfaceC25604n.mo31797C(interfaceC4864g);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj2 = InterfaceC25604n.a.f87992a;
        if (zMo31797C || objMo31795A == obj2) {
            objMo31795A = new C25642z1(interfaceC18310e, interfaceC4864g, null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj2) {
            objMo31795A2 = m1093h(obj);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
        boolean zMo31797C2 = interfaceC25604n.mo31797C(interfaceC21237p);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A3 == obj2) {
            objMo31795A3 = new C25636x1(interfaceC21237p, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        C25555V.m31753f(interfaceC4864g, interfaceC18310e, (InterfaceC21237p) objMo31795A3, interfaceC25604n);
        return interfaceC25623t0;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC25623t0 m1089c(InterfaceC4899x0 interfaceC4899x0, InterfaceC25604n interfaceC25604n) {
        return m1088b(interfaceC4899x0, interfaceC4899x0.getValue(), C18311f.f58862a, interfaceC25604n, 0, 0);
    }

    /* JADX INFO: renamed from: e */
    public static final C0212c m1090e() {
        C1860p<C0212c<InterfaceC25542O>> c1860p = C25627u1.f88103b;
        C0212c<InterfaceC25542O> c0212cM3087a = c1860p.m3087a();
        if (c0212cM3087a != null) {
            return c0212cM3087a;
        }
        C0212c<InterfaceC25542O> c0212c = new C0212c<>(0, new InterfaceC25542O[0]);
        c1860p.m3088b(c0212c);
        return c0212c;
    }

    /* JADX INFO: renamed from: f */
    public static final C25538M m1091f(InterfaceC21222a interfaceC21222a) {
        C1860p<C1854j> c1860p = C25627u1.f88102a;
        return new C25538M(interfaceC21222a, null);
    }

    /* JADX INFO: renamed from: g */
    public static final C25538M m1092g(InterfaceC21222a interfaceC21222a, InterfaceC25624t1 interfaceC25624t1) {
        C1860p<C1854j> c1860p = C25627u1.f88102a;
        return new C25538M(interfaceC21222a, interfaceC25624t1);
    }

    /* JADX INFO: renamed from: h */
    public static C25512C0 m1093h(Object obj) {
        return new C25512C0(obj, C25525G1.f87792a);
    }

    /* JADX INFO: renamed from: i */
    public static final InterfaceC25623t0 m1094i(Object obj, InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n) {
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = m1093h(obj);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        Unit unit = Unit.f64582a;
        boolean zMo31797C = interfaceC25604n.mo31797C(interfaceC21237p);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == c26305a) {
            objMo31795A2 = new C25630v1(interfaceC21237p, interfaceC25623t0, null);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A2, interfaceC25604n);
        return interfaceC25623t0;
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC25623t0 m1095j(Object obj, InterfaceC25604n interfaceC25604n) {
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = m1093h(obj);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        interfaceC25623t0.setValue(obj);
        return interfaceC25623t0;
    }

    /* JADX INFO: renamed from: k */
    public static C0559g m1096k(C0559g c0559g, String[] strArr, Map map) {
        int i10 = 0;
        if (c0559g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (C0559g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C0559g c0559g2 = new C0559g();
                int length = strArr.length;
                while (i10 < length) {
                    c0559g2.m1100a((C0559g) map.get(strArr[i10]));
                    i10++;
                }
                return c0559g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                c0559g.m1100a((C0559g) map.get(strArr[0]));
                return c0559g;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    c0559g.m1100a((C0559g) map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return c0559g;
    }

    /* JADX INFO: renamed from: l */
    public static final C4877m0 m1097l(InterfaceC21222a interfaceC21222a) {
        return new C4877m0(new C25507A1(interfaceC21222a, null));
    }

    /* JADX INFO: renamed from: m */
    public static final C5833B3 m1098m(List list) {
        C19981l.m26525g(list, "<this>");
        return new C5833B3(list);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f1879a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21738g());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20900N());
        }
    }

    @Override // p085Dj.C0904a.c
    /* JADX INFO: renamed from: d */
    public Iterable mo1099d(Object obj) {
        Collection<? extends InterfaceC1132b> collectionMo1857k;
        InterfaceC1132b interfaceC1132b = (InterfaceC1132b) obj;
        return (interfaceC1132b == null || (collectionMo1857k = interfaceC1132b.mo1857k()) == null) ? C10085x.f36819a : collectionMo1857k;
    }
}
