package p375Ri;

import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10087z;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p035Bd.C0354c;
import p040Bi.C0428s;
import p085Dj.C0904a;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p234L0.C3408a;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p354Qi.C4813c;
import p354Qi.C4819i;
import p435Ui.InterfaceC6846g;
import p659gj.C18788g;
import p782nj.C20889d;
import p782nj.C20896k;

/* JADX INFO: renamed from: Ri.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5455T extends AbstractC5456U {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f18600p = 0;

    /* JADX INFO: renamed from: n */
    public final InterfaceC6846g f18601n;

    /* JADX INFO: renamed from: o */
    public final C5471n f18602o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5455T(C4819i c4819i, InterfaceC6846g jClass, C5471n c5471n) {
        super(c4819i, null);
        C19981l.m26525g(jClass, "jClass");
        this.f18601n = jClass;
        this.f18602o = c5471n;
    }

    /* JADX INFO: renamed from: v */
    public static InterfaceC1124U m8082v(InterfaceC1124U interfaceC1124U) {
        InterfaceC1132b.a kind = interfaceC1124U.getKind();
        kind.getClass();
        if (kind != InterfaceC1132b.a.FAKE_OVERRIDE) {
            return interfaceC1124U;
        }
        Collection<? extends InterfaceC1132b> collectionMo1857k = interfaceC1124U.mo1857k();
        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1132b> collection = collectionMo1857k;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC1124U interfaceC1124U2 = (InterfaceC1124U) it.next();
            C19981l.m26522d(interfaceC1124U2);
            arrayList.add(m8082v(interfaceC1124U2));
        }
        return (InterfaceC1124U) C10083v.m14470z0(C10083v.m14438U(arrayList));
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        return null;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: h */
    public final Set mo8066h(C20889d kindFilter, C20896k c20896k) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return C10087z.f36821a;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: i */
    public final Set mo8067i(C20889d kindFilter, C20896k c20896k) {
        C19981l.m26525g(kindFilter, "kindFilter");
        Set setM14431Q0 = C10083v.m14431Q0(this.f18577e.invoke().mo8083a());
        C5471n c5471n = this.f18602o;
        C5455T c5455tM21479g = C17167h0.m21479g(c5471n);
        Set<C18167f> setMo3364a = c5455tM21479g != null ? c5455tM21479g.mo3364a() : null;
        if (setMo3364a == null) {
            setMo3364a = C10087z.f36821a;
        }
        setM14431Q0.addAll(setMo3364a);
        if (this.f18601n.mo5251o()) {
            setM14431Q0.addAll(C10076o.m14390t(C0428s.f1467c, C0428s.f1465a));
        }
        C4819i c4819i = this.f18574b;
        setM14431Q0.addAll(c4819i.f16106a.f16094x.mo26888a(c5471n, c4819i));
        return setM14431Q0;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: j */
    public final void mo8076j(C18167f name, ArrayList arrayList) {
        C19981l.m26525g(name, "name");
        C4819i c4819i = this.f18574b;
        C4813c c4813c = c4819i.f16106a;
        c4813c.f16094x.mo26893f(this.f18602o, name, arrayList, c4819i);
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: k */
    public final InterfaceC5460c mo8068k() {
        return new C5459b(this.f18601n, C5449M.f18591a);
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: m */
    public final void mo8069m(LinkedHashSet linkedHashSet, C18167f name) {
        C19981l.m26525g(name, "name");
        C5471n c5471n = this.f18602o;
        C5455T c5455tM21479g = C17167h0.m21479g(c5471n);
        Collection collectionM14433R0 = c5455tM21479g == null ? C10087z.f36821a : C10083v.m14433R0(c5455tM21479g.mo3367f(name, EnumC3767c.WHEN_GET_SUPER_MEMBERS));
        C4813c c4813c = this.f18574b.f16106a;
        linkedHashSet.addAll(C3408a.m5316u(name, collectionM14433R0, linkedHashSet, this.f18602o, c4813c.f16076f, c4813c.f16091u.f79692e));
        if (this.f18601n.mo5251o()) {
            if (name.equals(C0428s.f1467c)) {
                linkedHashSet.add(C18788g.m24919f(c5471n));
            } else if (name.equals(C0428s.f1465a)) {
                linkedHashSet.add(C18788g.m24920g(c5471n));
            }
        }
    }

    @Override // p375Ri.AbstractC5456U, p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: n */
    public final void mo8077n(C18167f name, ArrayList arrayList) {
        C19981l.m26525g(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C5451O c5451o = new C5451O(name, 0);
        C5471n c5471n = this.f18602o;
        C0904a.m1559b(C0354c.m568l(c5471n), C5452P.f18595a, new C5454S(c5471n, linkedHashSet, c5451o));
        boolean zIsEmpty = arrayList.isEmpty();
        C4819i c4819i = this.f18574b;
        if (zIsEmpty) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : linkedHashSet) {
                InterfaceC1124U interfaceC1124UM8082v = m8082v((InterfaceC1124U) obj);
                Object arrayList2 = linkedHashMap.get(interfaceC1124UM8082v);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(interfaceC1124UM8082v, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collection = (Collection) ((Map.Entry) it.next()).getValue();
                C4813c c4813c = c4819i.f16106a;
                C10080s.m14400D(C3408a.m5316u(name, collection, arrayList, this.f18602o, c4813c.f16076f, c4813c.f16091u.f79692e), arrayList3);
            }
            arrayList.addAll(arrayList3);
        } else {
            C4813c c4813c2 = c4819i.f16106a;
            arrayList.addAll(C3408a.m5316u(name, linkedHashSet, arrayList, this.f18602o, c4813c2.f16076f, c4813c2.f16091u.f79692e));
        }
        if (this.f18601n.mo5251o() && name.equals(C0428s.f1466b)) {
            C0236h.m484e(arrayList, C18788g.m24918e(c5471n));
        }
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: o */
    public final Set mo8070o(C20889d kindFilter) {
        C19981l.m26525g(kindFilter, "kindFilter");
        Set setM14431Q0 = C10083v.m14431Q0(this.f18577e.invoke().mo8085c());
        C5450N c5450n = C5450N.f18592a;
        C5471n c5471n = this.f18602o;
        C0904a.m1559b(C0354c.m568l(c5471n), C5452P.f18595a, new C5454S(c5471n, setM14431Q0, c5450n));
        if (this.f18601n.mo5251o()) {
            setM14431Q0.add(C0428s.f1466b);
        }
        return setM14431Q0;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: q */
    public final InterfaceC1150k mo8071q() {
        return this.f18602o;
    }
}
