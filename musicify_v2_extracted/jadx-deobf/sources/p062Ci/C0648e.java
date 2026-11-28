package p062Ci;

import bi.C10049A;
import bi.C10050B;
import bi.C10051C;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p019Aj.C0168w;
import p040Bi.C0418i;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p168Hi.AbstractC1980D;
import p168Hi.C1999X;
import p168Hi.C2011e0;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23586k0;
import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: Ci.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0648e extends C1999X {

    /* JADX INFO: renamed from: Ci.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C0648e m1244a(C0645b functionClass, boolean z10) {
            String lowerCase;
            C19981l.m26525g(functionClass, "functionClass");
            C0648e c0648e = new C0648e(functionClass, null, InterfaceC1132b.a.DECLARATION, z10);
            InterfaceC1127X interfaceC1127XMo1867H0 = functionClass.mo1867H0();
            C10085x c10085x = C10085x.f36819a;
            List<InterfaceC1143g0> list = functionClass.f2180l;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((InterfaceC1143g0) obj).mo1861B() != EnumC23596p0.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            C10050B c10050bM14437T0 = C10083v.m14437T0(arrayList);
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(c10050bM14437T0, 10));
            Iterator it = c10050bM14437T0.iterator();
            while (true) {
                C10051C c10051c = (C10051C) it;
                if (!c10051c.f36773a.hasNext()) {
                    c0648e.mo3278Q0(null, interfaceC1127XMo1867H0, c10085x, c10085x, arrayList2, ((InterfaceC1143g0) C10083v.m14456l0(list)).mo1865m(), EnumC1106B.ABSTRACT, C1162q.f3464e);
                    C0648e c0648e2 = c0648e;
                    c0648e2.f6399Z = true;
                    return c0648e2;
                }
                C10049A c10049a = (C10049A) c10051c.next();
                int i10 = c10049a.f36769a;
                InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) c10049a.f36770b;
                String strM24185e = interfaceC1143g0.getName().m24185e();
                C19981l.m26524f(strM24185e, "asString(...)");
                if (strM24185e.equals("T")) {
                    lowerCase = "instance";
                } else if (strM24185e.equals("E")) {
                    lowerCase = "receiver";
                } else {
                    lowerCase = strM24185e.toLowerCase(Locale.ROOT);
                    C19981l.m26524f(lowerCase, "toLowerCase(...)");
                }
                C0648e c0648e3 = c0648e;
                InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
                C18167f c18167fM24182o = C18167f.m24182o(lowerCase);
                AbstractC23547H abstractC23547HMo1865m = interfaceC1143g0.mo1865m();
                C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
                arrayList2.add(new C2011e0(c0648e3, null, i10, c25963a, c18167fM24182o, abstractC23547HMo1865m, false, false, false, null, InterfaceC1133b0.f3439a));
                c0648e = c0648e3;
            }
        }
    }

    public C0648e(InterfaceC1150k interfaceC1150k, C0648e c0648e, InterfaceC1132b.a aVar, boolean z10) {
        super(interfaceC1150k, c0648e, InterfaceC1441g.a.f4468a, C0168w.f519g, aVar, InterfaceC1133b0.f3439a);
        this.f6414y = true;
        this.f6397X = z10;
        this.f6398Y = false;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v
    /* JADX INFO: renamed from: D */
    public final boolean mo1241D() {
        return false;
    }

    @Override // p168Hi.C1999X, p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: N0 */
    public final AbstractC1980D mo1242N0(InterfaceC1132b.a kind, InterfaceC1150k newOwner, InterfaceC1168v interfaceC1168v, InterfaceC1133b0 interfaceC1133b0, InterfaceC1441g annotations, C18167f c18167f) {
        C19981l.m26525g(newOwner, "newOwner");
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(annotations, "annotations");
        return new C0648e(newOwner, (C0648e) interfaceC1168v, kind, this.f6397X);
    }

    @Override // p168Hi.AbstractC1980D
    /* JADX INFO: renamed from: O0 */
    public final AbstractC1980D mo1243O0(AbstractC1980D.a configuration) {
        C18167f c18167f;
        C19981l.m26525g(configuration, "configuration");
        C0648e c0648e = (C0648e) super.mo1243O0(configuration);
        if (c0648e == null) {
            return null;
        }
        List<InterfaceC1157n0> listMo1855g = c0648e.mo1855g();
        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
        List<InterfaceC1157n0> list = listMo1855g;
        if ((list instanceof Collection) && list.isEmpty()) {
            return c0648e;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC23607z type = ((InterfaceC1157n0) it.next()).getType();
            C19981l.m26524f(type, "getType(...)");
            if (C0418i.m747c(type) != null) {
                List<InterfaceC1157n0> listMo1855g2 = c0648e.mo1855g();
                C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
                List<InterfaceC1157n0> list2 = listMo1855g2;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    AbstractC23607z type2 = ((InterfaceC1157n0) it2.next()).getType();
                    C19981l.m26524f(type2, "getType(...)");
                    arrayList.add(C0418i.m747c(type2));
                }
                int size = c0648e.mo1855g().size() - arrayList.size();
                boolean z10 = true;
                if (size == 0) {
                    List<InterfaceC1157n0> listMo1855g3 = c0648e.mo1855g();
                    C19981l.m26524f(listMo1855g3, "getValueParameters(...)");
                    ArrayList<Pair> arrayListM14439U0 = C10083v.m14439U0(arrayList, listMo1855g3);
                    if (arrayListM14439U0.isEmpty()) {
                        return c0648e;
                    }
                    for (Pair pair : arrayListM14439U0) {
                        if (!C19981l.m26521c((C18167f) pair.component1(), ((InterfaceC1157n0) pair.component2()).getName())) {
                        }
                    }
                    return c0648e;
                }
                List<InterfaceC1157n0> listMo1855g4 = c0648e.mo1855g();
                C19981l.m26524f(listMo1855g4, "getValueParameters(...)");
                List<InterfaceC1157n0> list3 = listMo1855g4;
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list3, 10));
                for (InterfaceC1157n0 interfaceC1157n0 : list3) {
                    C18167f name = interfaceC1157n0.getName();
                    C19981l.m26524f(name, "getName(...)");
                    int index = interfaceC1157n0.getIndex();
                    int i10 = index - size;
                    if (i10 >= 0 && (c18167f = (C18167f) arrayList.get(i10)) != null) {
                        name = c18167f;
                    }
                    arrayList2.add(interfaceC1157n0.mo1906r0(c0648e, name, index));
                }
                AbstractC1980D.a aVarM3279R0 = c0648e.m3279R0(C23586k0.f78817b);
                if (arrayList.isEmpty()) {
                    z10 = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((C18167f) it3.next()) == null) {
                        }
                    }
                    z10 = false;
                }
                aVarM3279R0.f6436v = Boolean.valueOf(z10);
                aVarM3279R0.f6421g = arrayList2;
                aVarM3279R0.f6419e = c0648e.mo1846a();
                AbstractC1980D abstractC1980DMo1243O0 = super.mo1243O0(aVarM3279R0);
                C19981l.m26522d(abstractC1980DMo1243O0);
                return abstractC1980DMo1243O0;
            }
        }
        return c0648e;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1105A
    public final boolean isExternal() {
        return false;
    }

    @Override // p168Hi.AbstractC1980D, p106Ei.InterfaceC1168v
    public final boolean isInline() {
        return false;
    }
}
