package p040Bi;

import bi.C10055G;
import bi.C10056H;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p062Ci.AbstractC0649f;
import p062Ci.C0650g;
import p067D1.C0748c;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p127Fi.C1442h;
import p127Fi.C1445k;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p149Gj.C1725p;
import p699ij.AbstractC19227g;
import p699ij.C19233m;
import p699ij.C19244x;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.InterfaceC23572d0;

/* JADX INFO: renamed from: Bi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0418i {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final int m745a(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        InterfaceC1436b interfaceC1436bMo2479x = abstractC23607z.getAnnotations().mo2479x(C0428s.a.f1528q);
        if (interfaceC1436bMo2479x == null) {
            return 0;
        }
        AbstractC19227g abstractC19227g = (AbstractC19227g) C10056H.m14322q(C0428s.f1469e, interfaceC1436bMo2479x.mo2472a());
        C19981l.m26523e(abstractC19227g, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((C19233m) abstractC19227g).f61473a).intValue();
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC23547H m746b(AbstractC0422m abstractC0422m, InterfaceC1441g interfaceC1441g, AbstractC23607z abstractC23607z, List list, ArrayList arrayList, AbstractC23607z abstractC23607z2, boolean z10) {
        InterfaceC1138e interfaceC1138eM779k;
        ArrayList arrayList2 = new ArrayList(list.size() + arrayList.size() + (abstractC23607z != null ? 1 : 0) + 1);
        List list2 = list;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList3.add(C0748c.m1363d((AbstractC23607z) it.next()));
        }
        arrayList2.addAll(arrayList3);
        C0236h.m484e(arrayList2, abstractC23607z != null ? C0748c.m1363d(abstractC23607z) : null);
        Iterator it2 = arrayList.iterator();
        int i10 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            InterfaceC1441g c1442h = InterfaceC1441g.a.f4468a;
            if (!zHasNext) {
                arrayList2.add(C0748c.m1363d(abstractC23607z2));
                int size = list.size() + arrayList.size() + (abstractC23607z == null ? 0 : 1);
                if (z10) {
                    interfaceC1138eM779k = abstractC0422m.m789w(size);
                } else {
                    C18167f c18167f = C0428s.f1465a;
                    interfaceC1138eM779k = abstractC0422m.m779k("Function" + size);
                }
                if (abstractC23607z != null) {
                    C18164c c18164c = C0428s.a.f1527p;
                    if (!interfaceC1441g.mo2478c0(c18164c)) {
                        ArrayList arrayListM14464t0 = C10083v.m14464t0(interfaceC1441g, new C1445k(abstractC0422m, c18164c, C10086y.f36820a));
                        interfaceC1441g = arrayListM14464t0.isEmpty() ? c1442h : new C1442h(arrayListM14464t0);
                    }
                }
                if (!list.isEmpty()) {
                    int size2 = list.size();
                    C18164c c18164c2 = C0428s.a.f1528q;
                    if (!interfaceC1441g.mo2478c0(c18164c2)) {
                        ArrayList arrayListM14464t1 = C10083v.m14464t0(interfaceC1441g, new C1445k(abstractC0422m, c18164c2, C10055G.m14318o(new Pair(C0428s.f1469e, new C19233m(size2)))));
                        if (!arrayListM14464t1.isEmpty()) {
                            c1442h = new C1442h(arrayListM14464t1);
                        }
                        interfaceC1441g = c1442h;
                    }
                }
                return C23542C.m29869b(C1725p.m2949i(interfaceC1441g), interfaceC1138eM779k, arrayList2);
            }
            Object next = it2.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            arrayList2.add(C0748c.m1363d((AbstractC23607z) next));
            i10 = i11;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final C18167f m747c(AbstractC23607z abstractC23607z) {
        String str;
        InterfaceC1436b interfaceC1436bMo2479x = abstractC23607z.getAnnotations().mo2479x(C0428s.a.f1529r);
        if (interfaceC1436bMo2479x != null) {
            Object objM14414A0 = C10083v.m14414A0(interfaceC1436bMo2479x.mo2472a().values());
            C19244x c19244x = objM14414A0 instanceof C19244x ? (C19244x) objM14414A0 : null;
            if (c19244x != null && (str = (String) c19244x.f61473a) != null) {
                if (!C18167f.m24183p(str)) {
                    str = null;
                }
                if (str != null) {
                    return C18167f.m24182o(str);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final List<AbstractC23607z> m748d(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        m752h(abstractC23607z);
        int iM745a = m745a(abstractC23607z);
        if (iM745a == 0) {
            return C10085x.f36819a;
        }
        List<InterfaceC23572d0> listSubList = abstractC23607z.mo25158y().subList(0, iM745a);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listSubList, 10));
        Iterator<T> it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC23572d0) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC0649f m749e(InterfaceC1144h interfaceC1144h) {
        if (!(interfaceC1144h instanceof InterfaceC1138e) || !AbstractC0422m.m764K(interfaceC1144h)) {
            return null;
        }
        C18165d c18165dM26454h = C19955d.m26454h(interfaceC1144h);
        if (!c18165dM26454h.m24176d() || c18165dM26454h.m24175c()) {
            return null;
        }
        C0650g c0650g = C0650g.f2188c;
        C18164c c18164cM24169b = c18165dM26454h.m24178g().m24169b();
        String strM24185e = c18165dM26454h.m24177f().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        c0650g.getClass();
        C0650g.a aVarM1246a = c0650g.m1246a(c18164cM24169b, strM24185e);
        if (aVarM1246a != null) {
            return aVarM1246a.f2191a;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC23607z m750f(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        m752h(abstractC23607z);
        if (abstractC23607z.getAnnotations().mo2479x(C0428s.a.f1527p) == null) {
            return null;
        }
        return abstractC23607z.mo25158y().get(m745a(abstractC23607z)).getType();
    }

    /* JADX INFO: renamed from: g */
    public static final List<InterfaceC23572d0> m751g(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        m752h(abstractC23607z);
        List<InterfaceC23572d0> listMo25158y = abstractC23607z.mo25158y();
        return listMo25158y.subList(((!m752h(abstractC23607z) || abstractC23607z.getAnnotations().mo2479x(C0428s.a.f1527p) == null) ? 0 : 1) + m745a(abstractC23607z), listMo25158y.size() - 1);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m752h(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d == null) {
            return false;
        }
        AbstractC0649f abstractC0649fM749e = m749e(interfaceC1144hMo1235d);
        return C19981l.m26521c(abstractC0649fM749e, AbstractC0649f.a.f2184c) || C19981l.m26521c(abstractC0649fM749e, AbstractC0649f.d.f2187c);
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m753i(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        return C19981l.m26521c(interfaceC1144hMo1235d != null ? m749e(interfaceC1144hMo1235d) : null, AbstractC0649f.d.f2187c);
    }
}
