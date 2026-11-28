package C4;

import Ei.InterfaceC1069b;
import H0.j;
import Qj.InterfaceC1832g;
import Qj.m0;
import Qj.x0;
import Re.Q;
import Sb.B3;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import com.google.android.gms.internal.measurement.L4;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p308oi.p;
import p506z0.A1;
import p506z0.C0;
import p506z0.G1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.M;
import p506z0.O;
import p506z0.V;
import p506z0.t1;
import p506z0.u1;
import p506z0.v1;
import p506z0.x1;
import p506z0.z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements Q, Dj.a.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1884a;

    public /* synthetic */ f(int i10) {
        this.f1884a = i10;
    }

    public static final InterfaceC7000t0 b(InterfaceC1832g interfaceC1832g, Object obj, p108ei.e eVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        if ((i11 & 2) != 0) {
            eVar = p108ei.f.f57341a;
        }
        boolean zC = interfaceC6988n.C(eVar) | interfaceC6988n.C(interfaceC1832g);
        Object objA = interfaceC6988n.A();
        Object obj2 = InterfaceC6988n.a.f86081a;
        if (zC || objA == obj2) {
            objA = new z1(eVar, interfaceC1832g, null);
            interfaceC6988n.t(objA);
        }
        p pVar = (p) objA;
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj2) {
            objA2 = h(obj);
            interfaceC6988n.t(objA2);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
        boolean zC2 = interfaceC6988n.C(pVar);
        Object objA3 = interfaceC6988n.A();
        if (zC2 || objA3 == obj2) {
            objA3 = new x1(pVar, interfaceC7000t0, null);
            interfaceC6988n.t(objA3);
        }
        V.f(interfaceC1832g, eVar, (p) objA3, interfaceC6988n);
        return interfaceC7000t0;
    }

    public static final InterfaceC7000t0 c(x0 x0Var, InterfaceC6988n interfaceC6988n) {
        return b(x0Var, x0Var.getValue(), p108ei.f.f57341a, interfaceC6988n, 0, 0);
    }

    public static final B0.c e() {
        H0.p<B0.c<O>> pVar = u1.f86188b;
        B0.c<O> cVarA = pVar.a();
        if (cVarA != null) {
            return cVarA;
        }
        B0.c<O> cVar = new B0.c<>(0, new O[0]);
        pVar.b(cVar);
        return cVar;
    }

    public static final M f(p308oi.a aVar) {
        H0.p<j> pVar = u1.f86187a;
        return new M(aVar, null);
    }

    public static final M g(p308oi.a aVar, t1 t1Var) {
        H0.p<j> pVar = u1.f86187a;
        return new M(aVar, t1Var);
    }

    public static C0 h(Object obj) {
        return new C0(obj, G1.f85886a);
    }

    public static final InterfaceC7000t0 i(Object obj, p pVar, InterfaceC6988n interfaceC6988n) {
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = h(obj);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        Unit unit = Unit.f62964a;
        boolean zC = interfaceC6988n.C(pVar);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == c0912a) {
            objA2 = new v1(pVar, interfaceC7000t0, null);
            interfaceC6988n.t(objA2);
        }
        V.g(unit, (p) objA2, interfaceC6988n);
        return interfaceC7000t0;
    }

    public static final InterfaceC7000t0 j(Object obj, InterfaceC6988n interfaceC6988n) {
        Object objA = interfaceC6988n.A();
        if (objA == InterfaceC6988n.a.f86081a) {
            objA = h(obj);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        interfaceC7000t0.setValue(obj);
        return interfaceC7000t0;
    }

    public static g k(g gVar, String[] strArr, Map map) {
        int i10 = 0;
        if (gVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (g) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                g gVar2 = new g();
                int length = strArr.length;
                while (i10 < length) {
                    gVar2.a((g) map.get(strArr[i10]));
                    i10++;
                }
                return gVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                gVar.a((g) map.get(strArr[0]));
                return gVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i10 < length2) {
                    gVar.a((g) map.get(strArr[i10]));
                    i10++;
                }
            }
        }
        return gVar;
    }

    public static final m0 l(p308oi.a aVar) {
        return new m0(new A1(aVar, null));
    }

    public static final B3 m(List list) {
        l.g(list, "<this>");
        return new B3(list);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f1884a) {
            case 3:
                return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).g());
            default:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).N());
        }
    }

    @Override // Dj.a.c
    public Iterable d(Object obj) {
        Collection<? extends InterfaceC1069b> collectionK;
        InterfaceC1069b interfaceC1069b = (InterfaceC1069b) obj;
        return (interfaceC1069b == null || (collectionK = interfaceC1069b.k()) == null) ? x.f36258a : collectionK;
    }
}
