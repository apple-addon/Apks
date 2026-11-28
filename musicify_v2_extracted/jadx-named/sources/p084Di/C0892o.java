package p084Di;

import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p106Ei.AbstractC1164r;
import p106Ei.InterfaceC1124U;
import p149Gj.C1720k;
import p150H.C1787a;
import p515Yi.C7998c;
import p552aj.C8551b;
import p803oi.InterfaceC21222a;
import p838qj.C22834E;
import p838qj.C22858n;
import p980yi.AbstractC25437E;
import p980yi.AbstractC25459a0;
import p980yi.C25434B;
import p980yi.C25435C;
import p980yi.C25473h0;
import p980yi.C25485n0;
import sj.C23219j;

/* JADX INFO: renamed from: Di.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0892o implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2947a;

    /* JADX INFO: renamed from: b */
    public final Object f2948b;

    public /* synthetic */ C0892o(Object obj, int i10) {
        this.f2947a = i10;
        this.f2948b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f2947a) {
            case 0:
                return ((C0897t) this.f2948b).f2957a.f6462d.m773e();
            case 1:
                C23219j c23219j = (C23219j) this.f2948b;
                List<C7998c> list = c23219j.f77467e.f27409M;
                C19981l.m26524f(list, "getConstructorList(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (C8551b.f29577n.m11037c(((C7998c) obj).f27470d).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    C22858n c22858n = c23219j.f77474x;
                    if (!zHasNext) {
                        return C10083v.m14465u0(c22858n.f76176a.f76168n.mo1551e(c23219j), C10083v.m14465u0(C10076o.m14391u(c23219j.mo1217F()), arrayList2));
                    }
                    C7998c c7998c = (C7998c) it.next();
                    C22834E c22834e = c22858n.f76184i;
                    C19981l.m26522d(c7998c);
                    arrayList2.add(c22834e.m29139d(c7998c, false));
                }
                break;
            default:
                AbstractC25459a0 abstractC25459a0 = (AbstractC25459a0) this.f2948b;
                AbstractC25437E abstractC25437E = abstractC25459a0.f87607g;
                abstractC25437E.getClass();
                String name = abstractC25459a0.f87608h;
                C19981l.m26525g(name, "name");
                String signature = abstractC25459a0.f87609j;
                C19981l.m26525g(signature, "signature");
                C1720k c1720kM2937d = AbstractC25437E.f87548a.m2937d(signature);
                if (c1720kM2937d != null) {
                    String str = (String) ((C1720k.a) c1720kM2937d.m2932b()).get(1);
                    InterfaceC1124U interfaceC1124UMo31579p = abstractC25437E.mo31579p(Integer.parseInt(str));
                    if (interfaceC1124UMo31579p != null) {
                        return interfaceC1124UMo31579p;
                    }
                    StringBuilder sbM3022h = C1787a.m3022h("Local property #", str, " not found in ");
                    sbM3022h.append(abstractC25437E.mo26511g());
                    throw new C25473h0(sbM3022h.toString());
                }
                Collection<InterfaceC1124U> collectionMo31582t = abstractC25437E.mo31582t(C18167f.m24182o(name));
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : collectionMo31582t) {
                    if (C19981l.m26521c(C25485n0.m31617b((InterfaceC1124U) obj2).mo31611a(), signature)) {
                        arrayList3.add(obj2);
                    }
                }
                if (arrayList3.isEmpty()) {
                    StringBuilder sbM226b = C0087m.m226b("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                    sbM226b.append(abstractC25437E);
                    throw new C25473h0(sbM226b.toString());
                }
                if (arrayList3.size() == 1) {
                    return (InterfaceC1124U) C10083v.m14470z0(arrayList3);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : arrayList3) {
                    AbstractC1164r visibility = ((InterfaceC1124U) obj3).getVisibility();
                    Object arrayList4 = linkedHashMap.get(visibility);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                        linkedHashMap.put(visibility, arrayList4);
                    }
                    ((List) arrayList4).add(obj3);
                }
                TreeMap treeMap = new TreeMap(new C25434B());
                treeMap.putAll(linkedHashMap);
                Collection collectionValues = treeMap.values();
                C19981l.m26524f(collectionValues, "<get-values>(...)");
                List list2 = (List) C10083v.m14455k0(collectionValues);
                if (list2.size() == 1) {
                    return (InterfaceC1124U) C10083v.m14446b0(list2);
                }
                String strM14454j0 = C10083v.m14454j0(abstractC25437E.mo31582t(C18167f.m24182o(name)), "\n", null, null, C25435C.f87546a, 30);
                StringBuilder sbM226b2 = C0087m.m226b("Property '", name, "' (JVM signature: ", signature, ") not resolved in ");
                sbM226b2.append(abstractC25437E);
                sbM226b2.append(':');
                sbM226b2.append(strM14454j0.length() == 0 ? " no members found" : "\n".concat(strM14454j0));
                throw new C25473h0(sbM226b2.toString());
        }
    }
}
