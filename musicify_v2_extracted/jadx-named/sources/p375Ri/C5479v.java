package p375Ri;

import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.library3.C12960X0;
import com.google.android.gms.internal.measurement.C17167h0;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p040Bi.AbstractC0422m;
import p040Bi.C0419j;
import p040Bi.C0423n;
import p040Bi.C0428s;
import p067D1.C0767v;
import p085Dj.C0908e;
import p089E1.C0984s;
import p106Ei.C1162q;
import p106Ei.EnumC1106B;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1125V;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p106Ei.InterfaceC1168v;
import p127Fi.InterfaceC1441g;
import p149Gj.C1732w;
import p168Hi.C1996U;
import p168Hi.C1997V;
import p168Hi.C1999X;
import p168Hi.C2002a;
import p168Hi.C2011e0;
import p234L0.C3408a;
import p271Mi.EnumC3767c;
import p271Mi.InterfaceC3765a;
import p279N5.C3874b0;
import p291Ni.C4002A;
import p291Ni.C4011J;
import p291Ni.C4012K;
import p291Ni.C4013L;
import p291Ni.C4017d;
import p291Ni.C4020g;
import p291Ni.C4021h;
import p291Ni.C4022i;
import p291Ni.C4033t;
import p333Pi.C4669b;
import p333Pi.C4671d;
import p333Pi.C4672e;
import p333Pi.C4673f;
import p354Qi.C4812b;
import p354Qi.C4813c;
import p354Qi.C4816f;
import p354Qi.C4819i;
import p354Qi.C4820j;
import p395Si.C6208a;
import p435Ui.InterfaceC6846g;
import p435Ui.InterfaceC6853n;
import p435Ui.InterfaceC6856q;
import p435Ui.InterfaceC6861v;
import p476Wi.C7511y;
import p659gj.C18788g;
import p659gj.C18789h;
import p659gj.C18793l;
import p738kj.C19955d;
import p782nj.C20889d;
import p782nj.C20896k;
import p803oi.InterfaceC21233l;
import p838qj.InterfaceC22862r;
import p903uj.AbstractC23607z;
import p903uj.C23590m0;
import p903uj.EnumC23588l0;
import p918vj.C23851o;
import p918vj.InterfaceC23840d;
import tj.C23360c;
import tj.InterfaceC23365h;
import tj.InterfaceC23366i;

/* JADX INFO: renamed from: Ri.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5479v extends AbstractC5448L {

    /* JADX INFO: renamed from: v */
    public static final /* synthetic */ int f18672v = 0;

    /* JADX INFO: renamed from: n */
    public final InterfaceC1138e f18673n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC6846g f18674o;

    /* JADX INFO: renamed from: p */
    public final boolean f18675p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC23366i<List<InterfaceC1136d>> f18676q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC23366i<Set<C18167f>> f18677r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC23366i<Set<C18167f>> f18678s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC23366i<Map<C18167f, InterfaceC6853n>> f18679t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC23365h<C18167f, InterfaceC1138e> f18680u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5479v(C4819i c10, InterfaceC1138e ownerDescriptor, InterfaceC6846g jClass, boolean z10, C5479v c5479v) {
        super(c10, c5479v);
        C19981l.m26525g(c10, "c");
        C19981l.m26525g(ownerDescriptor, "ownerDescriptor");
        C19981l.m26525g(jClass, "jClass");
        this.f18673n = ownerDescriptor;
        this.f18674o = jClass;
        this.f18675p = z10;
        C23360c c23360c = c10.f16106a.f16071a;
        C4812b c4812b = new C4812b(c10, this);
        c23360c.getClass();
        this.f18676q = new C23360c.h(c23360c, c4812b);
        C0419j c0419j = new C0419j(this, 1);
        c23360c.getClass();
        this.f18677r = new C23360c.h(c23360c, c0419j);
        C5472o c5472o = new C5472o(c10, this, 0);
        c23360c.getClass();
        this.f18678s = new C23360c.h(c23360c, c5472o);
        C0423n c0423n = new C0423n(this, 1);
        c23360c.getClass();
        this.f18679t = new C23360c.h(c23360c, c0423n);
        this.f18680u = c23360c.m29659f(new C5473p(c10, this));
    }

    /* JADX INFO: renamed from: A */
    public static InterfaceC1131a0 m8093A(InterfaceC1131a0 interfaceC1131a0, InterfaceC1168v interfaceC1168v, AbstractCollection abstractCollection) {
        if (abstractCollection.isEmpty()) {
            return interfaceC1131a0;
        }
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            InterfaceC1131a0 interfaceC1131a1 = (InterfaceC1131a0) it.next();
            if (!interfaceC1131a0.equals(interfaceC1131a1) && interfaceC1131a1.mo1970q0() == null && m8095D(interfaceC1131a1, interfaceC1168v)) {
                InterfaceC1168v interfaceC1168vBuild = interfaceC1131a0.mo1969F0().mo1976f().build();
                C19981l.m26522d(interfaceC1168vBuild);
                return (InterfaceC1131a0) interfaceC1168vBuild;
            }
        }
        return interfaceC1131a0;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX INFO: renamed from: B */
    public static InterfaceC1131a0 m8094B(InterfaceC1131a0 interfaceC1131a0) {
        C18164c c18164cM24178g;
        List<InterfaceC1157n0> listMo1855g = interfaceC1131a0.mo1855g();
        C19981l.m26524f(listMo1855g, "getValueParameters(...)");
        InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) C10083v.m14457m0(listMo1855g);
        if (interfaceC1157n0 != null) {
            InterfaceC1144h interfaceC1144hMo1235d = interfaceC1157n0.getType().mo25157n0().mo1235d();
            if (interfaceC1144hMo1235d != null) {
                C18165d c18165dM26454h = C19955d.m26454h(interfaceC1144hMo1235d);
                if (!c18165dM26454h.m24176d()) {
                    c18165dM26454h = null;
                }
                if (c18165dM26454h != null) {
                    c18164cM24178g = c18165dM26454h.m24178g();
                } else {
                    c18164cM24178g = null;
                }
            } else {
                c18164cM24178g = null;
            }
            if (!C19981l.m26521c(c18164cM24178g, C0428s.f1471g)) {
                interfaceC1157n0 = null;
            }
            if (interfaceC1157n0 != null) {
                InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F0 = interfaceC1131a0.mo1969F0();
                List<InterfaceC1157n0> listMo1855g2 = interfaceC1131a0.mo1855g();
                C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
                InterfaceC1131a0 interfaceC1131a1 = (InterfaceC1131a0) aVarMo1969F0.mo1971a(C10083v.m14441W(listMo1855g2)).mo1984n(interfaceC1157n0.getType().mo25158y().get(0).getType()).build();
                C1999X c1999x = (C1999X) interfaceC1131a1;
                if (c1999x != null) {
                    c1999x.f6397X = true;
                }
                return interfaceC1131a1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m8095D(InterfaceC1168v interfaceC1168v, InterfaceC1168v interfaceC1168v2) {
        C18793l.c.a aVarM24977b = C18793l.f60437e.m24973n(interfaceC1168v2, interfaceC1168v, true).m24977b();
        C19981l.m26524f(aVarM24977b, "getResult(...)");
        return aVarM24977b == C18793l.c.a.OVERRIDABLE && !C4033t.a.m6116a(interfaceC1168v2, interfaceC1168v);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m8096E(InterfaceC1131a0 interfaceC1131a0, InterfaceC1131a0 interfaceC1131a1) {
        int i10 = C4017d.f13684l;
        C19981l.m26525g(interfaceC1131a0, "<this>");
        InterfaceC1131a0 interfaceC1131a0Mo1846a = interfaceC1131a1;
        if (C19981l.m26521c(interfaceC1131a0.getName().m24185e(), "removeAt")) {
            interfaceC1131a0Mo1846a = interfaceC1131a1;
            if (C19981l.m26521c(C7511y.m9962b(interfaceC1131a0), C4012K.f13671g.f13680e)) {
                interfaceC1131a0Mo1846a = interfaceC1131a1.mo1846a();
            }
        }
        C19981l.m26522d(interfaceC1131a0Mo1846a);
        return m8095D(interfaceC1131a0Mo1846a, interfaceC1131a0);
    }

    /* JADX INFO: renamed from: F */
    public static InterfaceC1131a0 m8097F(InterfaceC1124U interfaceC1124U, String str, InterfaceC21233l interfaceC21233l) {
        InterfaceC1131a0 interfaceC1131a0;
        Iterator it = ((Iterable) interfaceC21233l.invoke(C18167f.m24182o(str))).iterator();
        do {
            interfaceC1131a0 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1131a0 interfaceC1131a1 = (InterfaceC1131a0) it.next();
            if (interfaceC1131a1.mo1855g().size() == 0) {
                C23851o c23851o = InterfaceC23840d.f79668a;
                AbstractC23607z returnType = interfaceC1131a1.getReturnType();
                if (returnType == null ? false : c23851o.m30247d(returnType, interfaceC1124U.getType())) {
                    interfaceC1131a0 = interfaceC1131a1;
                }
            }
        } while (interfaceC1131a0 == null);
        return interfaceC1131a0;
    }

    /* JADX INFO: renamed from: H */
    public static InterfaceC1131a0 m8098H(InterfaceC1124U interfaceC1124U, InterfaceC21233l interfaceC21233l) {
        InterfaceC1131a0 interfaceC1131a0;
        AbstractC23607z returnType;
        String strM24185e = interfaceC1124U.getName().m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        Iterator it = ((Iterable) interfaceC21233l.invoke(C18167f.m24182o(C4002A.m6085b(strM24185e)))).iterator();
        do {
            interfaceC1131a0 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1131a0 interfaceC1131a1 = (InterfaceC1131a0) it.next();
            if (interfaceC1131a1.mo1855g().size() == 1 && (returnType = interfaceC1131a1.getReturnType()) != null) {
                C18167f c18167f = AbstractC0422m.f1448e;
                if (AbstractC0422m.m758E(returnType, C0428s.a.f1514d)) {
                    C23851o c23851o = InterfaceC23840d.f79668a;
                    List<InterfaceC1157n0> listMo1855g = interfaceC1131a1.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    if (c23851o.m30246c(((InterfaceC1157n0) C10083v.m14470z0(listMo1855g)).getType(), interfaceC1124U.getType())) {
                        interfaceC1131a0 = interfaceC1131a1;
                    }
                }
            }
        } while (interfaceC1131a0 == null);
        return interfaceC1131a0;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m8099K(InterfaceC1131a0 interfaceC1131a0, InterfaceC1168v interfaceC1168v) {
        String strM9961a = C7511y.m9961a(interfaceC1131a0, 2);
        InterfaceC1168v interfaceC1168vMo1846a = interfaceC1168v.mo1846a();
        C19981l.m26524f(interfaceC1168vMo1846a, "getOriginal(...)");
        return C19981l.m26521c(strM9961a, C7511y.m9961a(interfaceC1168vMo1846a, 2)) && !m8095D(interfaceC1131a0, interfaceC1168v);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m8100C(InterfaceC1124U interfaceC1124U, InterfaceC21233l<? super C18167f, ? extends Collection<? extends InterfaceC1131a0>> interfaceC21233l) {
        if (C3874b0.m5962g(interfaceC1124U)) {
            return false;
        }
        InterfaceC1131a0 interfaceC1131a0M8101G = m8101G(interfaceC1124U, interfaceC21233l);
        InterfaceC1131a0 interfaceC1131a0M8098H = m8098H(interfaceC1124U, interfaceC21233l);
        if (interfaceC1131a0M8101G == null) {
            return false;
        }
        if (interfaceC1124U.mo1909N()) {
            return interfaceC1131a0M8098H != null && interfaceC1131a0M8098H.mo1231p() == interfaceC1131a0M8101G.mo1231p();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: G */
    public final InterfaceC1131a0 m8101G(InterfaceC1124U interfaceC1124U, InterfaceC21233l<? super C18167f, ? extends Collection<? extends InterfaceC1131a0>> interfaceC21233l) {
        C18167f c18167f;
        C1996U getter = interfaceC1124U.getGetter();
        String strM24185e = null;
        InterfaceC1125V interfaceC1125V = getter != null ? (InterfaceC1125V) C4011J.m6088b(getter) : null;
        if (interfaceC1125V != null) {
            AbstractC0422m.m754A(interfaceC1125V);
            InterfaceC1132b interfaceC1132bM26448b = C19955d.m26448b(C19955d.m26457k(interfaceC1125V), C4022i.f13692a);
            if (interfaceC1132bM26448b != null && (c18167f = (C18167f) C4021h.f13688a.get(C19955d.m26453g(interfaceC1132bM26448b))) != null) {
                strM24185e = c18167f.m24185e();
            }
        }
        if (strM24185e != null && !C4011J.m6090d(this.f18673n, interfaceC1125V)) {
            return m8097F(interfaceC1124U, strM24185e, interfaceC21233l);
        }
        String strM24185e2 = interfaceC1124U.getName().m24185e();
        C19981l.m26524f(strM24185e2, "asString(...)");
        return m8097F(interfaceC1124U, C4002A.m6084a(strM24185e2), interfaceC21233l);
    }

    /* JADX INFO: renamed from: I */
    public final LinkedHashSet m8102I(C18167f c18167f) {
        Collection<AbstractC23607z> collectionM8112z = m8112z();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionM8112z.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(((AbstractC23607z) it.next()).mo8499l().mo3367f(c18167f, EnumC3767c.WHEN_GET_SUPER_MEMBERS), linkedHashSet);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: J */
    public final Set<InterfaceC1124U> m8103J(C18167f c18167f) {
        Collection<AbstractC23607z> collectionM8112z = m8112z();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionM8112z.iterator();
        while (it.hasNext()) {
            Collection collectionMo3365b = ((AbstractC23607z) it.next()).mo8499l().mo3365b(c18167f, EnumC3767c.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(collectionMo3365b, 10));
            Iterator it2 = collectionMo3365b.iterator();
            while (it2.hasNext()) {
                arrayList2.add((InterfaceC1124U) it2.next());
            }
            C10080s.m14400D(arrayList2, arrayList);
        }
        return C10083v.m14433R0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:? A[LOOP:1: B:56:0x012d->B:102:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[LOOP:3: B:74:0x0186->B:110:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0129  */
    /* JADX WARN: Code duplicated, block: B:58:0x0133  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:76:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0199  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cf A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00e9 A[SYNTHETIC] */
    /* JADX INFO: renamed from: L */
    public final boolean m8104L(InterfaceC1131a0 interfaceC1131a0) {
        Iterable iterableM14391u;
        C18167f c18167f;
        C18167f name;
        InterfaceC1131a0 interfaceC1131a0M8094B;
        LinkedHashSet<InterfaceC1131a0> linkedHashSetM8102I;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        InterfaceC1168v interfaceC1168vM6105a;
        ArrayList arrayList2;
        InterfaceC1131a0 interfaceC1131a1;
        Iterator it3;
        InterfaceC1131a0 interfaceC1131a2;
        C18167f name2 = interfaceC1131a0.getName();
        C19981l.m26524f(name2, "getName(...)");
        String strM24185e = name2.m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        C18164c c18164c = C4002A.f13621a;
        if (C1732w.m2973E(strM24185e, "get", false) || C1732w.m2973E(strM24185e, "is", false)) {
            C18167f c18167fM496q = C0236h.m496q(name2, "get", null, 12);
            if (c18167fM496q == null) {
                c18167fM496q = C0236h.m496q(name2, "is", null, 8);
            }
            iterableM14391u = C10076o.m14391u(c18167fM496q);
        } else if (C1732w.m2973E(strM24185e, "set", false)) {
            iterableM14391u = C10075n.m14356P(new C18167f[]{C0236h.m496q(name2, "set", null, 4), C0236h.m496q(name2, "set", "is", 4)});
        } else {
            iterableM14391u = (List) C4021h.f13689b.get(name2);
            if (iterableM14391u == null) {
                iterableM14391u = C10085x.f36819a;
            }
        }
        Iterable iterable = iterableM14391u;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            ArrayList arrayList3 = C4012K.f13665a;
            C18167f name3 = interfaceC1131a0.getName();
            C19981l.m26524f(name3, "getName(...)");
            c18167f = (C18167f) C4012K.f13675k.get(name3);
            if (c18167f == null) {
                int i10 = C4020g.f13687l;
                name = interfaceC1131a0.getName();
                C19981l.m26524f(name, "getName(...)");
                if (!C4020g.m6106b(name)) {
                    interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                    if (interfaceC1131a0M8094B == null) {
                        return true;
                    }
                    C18167f name4 = interfaceC1131a0.getName();
                    C19981l.m26524f(name4, "getName(...)");
                    linkedHashSetM8102I = m8102I(name4);
                    if (linkedHashSetM8102I.isEmpty()) {
                        return true;
                    }
                    for (InterfaceC1131a0 interfaceC1131a3 : linkedHashSetM8102I) {
                        if (interfaceC1131a3.isSuspend()) {
                        }
                    }
                    return true;
                }
                C18167f name5 = interfaceC1131a0.getName();
                C19981l.m26524f(name5, "getName(...)");
                LinkedHashSet linkedHashSetM8102I2 = m8102I(name5);
                arrayList = new ArrayList();
                it = linkedHashSetM8102I2.iterator();
                while (it.hasNext()) {
                    interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
                    if (interfaceC1168vM6105a != null) {
                        arrayList.add(interfaceC1168vM6105a);
                    }
                }
                if (arrayList.isEmpty()) {
                    interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                    if (interfaceC1131a0M8094B == null) {
                        return true;
                    }
                    C18167f name6 = interfaceC1131a0.getName();
                    C19981l.m26524f(name6, "getName(...)");
                    linkedHashSetM8102I = m8102I(name6);
                    if (linkedHashSetM8102I.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (interfaceC1131a3.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
                    }
                }
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name7 = interfaceC1131a0.getName();
                C19981l.m26524f(name7, "getName(...)");
                linkedHashSetM8102I = m8102I(name7);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            LinkedHashSet linkedHashSetM8102I3 = m8102I(c18167f);
            arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetM8102I3) {
                interfaceC1131a2 = (InterfaceC1131a0) obj;
                C19981l.m26525g(interfaceC1131a2, "<this>");
                if (C4011J.m6088b(interfaceC1131a2) != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                int i11 = C4020g.f13687l;
                name = interfaceC1131a0.getName();
                C19981l.m26524f(name, "getName(...)");
                if (!C4020g.m6106b(name)) {
                    interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                    if (interfaceC1131a0M8094B == null) {
                        return true;
                    }
                    C18167f name8 = interfaceC1131a0.getName();
                    C19981l.m26524f(name8, "getName(...)");
                    linkedHashSetM8102I = m8102I(name8);
                    if (linkedHashSetM8102I.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (interfaceC1131a3.isSuspend()) {
                        }
                    }
                    return true;
                }
                C18167f name9 = interfaceC1131a0.getName();
                C19981l.m26524f(name9, "getName(...)");
                LinkedHashSet linkedHashSetM8102I4 = m8102I(name9);
                arrayList = new ArrayList();
                it = linkedHashSetM8102I4.iterator();
                while (it.hasNext()) {
                    interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
                    if (interfaceC1168vM6105a != null) {
                        arrayList.add(interfaceC1168vM6105a);
                    }
                }
                if (arrayList.isEmpty()) {
                    interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                    if (interfaceC1131a0M8094B == null) {
                        return true;
                    }
                    C18167f name10 = interfaceC1131a0.getName();
                    C19981l.m26524f(name10, "getName(...)");
                    linkedHashSetM8102I = m8102I(name10);
                    if (linkedHashSetM8102I.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (interfaceC1131a3.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
                    }
                }
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name11 = interfaceC1131a0.getName();
                C19981l.m26524f(name11, "getName(...)");
                linkedHashSetM8102I = m8102I(name11);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F0 = interfaceC1131a0.mo1969F0();
            aVarMo1969F0.mo1985o(c18167f);
            aVarMo1969F0.mo1988r();
            aVarMo1969F0.mo1980j();
            InterfaceC1168v interfaceC1168vBuild = aVarMo1969F0.build();
            C19981l.m26522d(interfaceC1168vBuild);
            interfaceC1131a1 = (InterfaceC1131a0) interfaceC1168vBuild;
            if (arrayList2.isEmpty()) {
                int i12 = C4020g.f13687l;
                name = interfaceC1131a0.getName();
                C19981l.m26524f(name, "getName(...)");
                if (!C4020g.m6106b(name)) {
                    interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                    if (interfaceC1131a0M8094B == null) {
                        return true;
                    }
                    C18167f name12 = interfaceC1131a0.getName();
                    C19981l.m26524f(name12, "getName(...)");
                    linkedHashSetM8102I = m8102I(name12);
                    if (linkedHashSetM8102I.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (interfaceC1131a3.isSuspend()) {
                        }
                    }
                    return true;
                }
                C18167f name13 = interfaceC1131a0.getName();
                C19981l.m26524f(name13, "getName(...)");
                LinkedHashSet linkedHashSetM8102I5 = m8102I(name13);
                arrayList = new ArrayList();
                it = linkedHashSetM8102I5.iterator();
                while (it.hasNext()) {
                    interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
                    if (interfaceC1168vM6105a != null) {
                        arrayList.add(interfaceC1168vM6105a);
                    }
                }
                if (arrayList.isEmpty()) {
                    interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                    if (interfaceC1131a0M8094B == null) {
                        return true;
                    }
                    C18167f name14 = interfaceC1131a0.getName();
                    C19981l.m26524f(name14, "getName(...)");
                    linkedHashSetM8102I = m8102I(name14);
                    if (linkedHashSetM8102I.isEmpty()) {
                        return true;
                    }
                    while (r10.hasNext()) {
                        if (interfaceC1131a3.isSuspend()) {
                        }
                    }
                    return true;
                }
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
                    }
                }
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name15 = interfaceC1131a0.getName();
                C19981l.m26524f(name15, "getName(...)");
                linkedHashSetM8102I = m8102I(name15);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (m8096E((InterfaceC1131a0) it3.next(), interfaceC1131a1)) {
                }
            }
            int i13 = C4020g.f13687l;
            name = interfaceC1131a0.getName();
            C19981l.m26524f(name, "getName(...)");
            if (!C4020g.m6106b(name)) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name16 = interfaceC1131a0.getName();
                C19981l.m26524f(name16, "getName(...)");
                linkedHashSetM8102I = m8102I(name16);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            C18167f name17 = interfaceC1131a0.getName();
            C19981l.m26524f(name17, "getName(...)");
            LinkedHashSet linkedHashSetM8102I6 = m8102I(name17);
            arrayList = new ArrayList();
            it = linkedHashSetM8102I6.iterator();
            while (it.hasNext()) {
                interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
                if (interfaceC1168vM6105a != null) {
                    arrayList.add(interfaceC1168vM6105a);
                }
            }
            if (arrayList.isEmpty()) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name18 = interfaceC1131a0.getName();
                C19981l.m26524f(name18, "getName(...)");
                linkedHashSetM8102I = m8102I(name18);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
                }
            }
            interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
            if (interfaceC1131a0M8094B == null) {
                return true;
            }
            C18167f name19 = interfaceC1131a0.getName();
            C19981l.m26524f(name19, "getName(...)");
            linkedHashSetM8102I = m8102I(name19);
            if (linkedHashSetM8102I.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (interfaceC1131a3.isSuspend()) {
                }
            }
            return true;
        }
        Iterator it4 = iterable.iterator();
        while (it4.hasNext()) {
            Set<InterfaceC1124U> setM8103J = m8103J((C18167f) it4.next());
            if (!(setM8103J instanceof Collection) || !setM8103J.isEmpty()) {
                for (InterfaceC1124U interfaceC1124U : setM8103J) {
                    if (m8100C(interfaceC1124U, new C5475r(interfaceC1131a0, this))) {
                        if (!interfaceC1124U.mo1909N()) {
                            String strM24185e2 = interfaceC1131a0.getName().m24185e();
                            C19981l.m26524f(strM24185e2, "asString(...)");
                            if (!C1732w.m2973E(strM24185e2, "set", false)) {
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList4 = C4012K.f13665a;
        C18167f name20 = interfaceC1131a0.getName();
        C19981l.m26524f(name20, "getName(...)");
        c18167f = (C18167f) C4012K.f13675k.get(name20);
        if (c18167f == null) {
            int i14 = C4020g.f13687l;
            name = interfaceC1131a0.getName();
            C19981l.m26524f(name, "getName(...)");
            if (!C4020g.m6106b(name)) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name110 = interfaceC1131a0.getName();
                C19981l.m26524f(name110, "getName(...)");
                linkedHashSetM8102I = m8102I(name110);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend() || !m8095D(interfaceC1131a0M8094B, interfaceC1131a3)) {
                    }
                }
                return true;
            }
            C18167f name111 = interfaceC1131a0.getName();
            C19981l.m26524f(name111, "getName(...)");
            LinkedHashSet linkedHashSetM8102I7 = m8102I(name111);
            arrayList = new ArrayList();
            it = linkedHashSetM8102I7.iterator();
            while (it.hasNext()) {
                interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
                if (interfaceC1168vM6105a != null) {
                    arrayList.add(interfaceC1168vM6105a);
                }
            }
            if (arrayList.isEmpty()) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name112 = interfaceC1131a0.getName();
                C19981l.m26524f(name112, "getName(...)");
                linkedHashSetM8102I = m8102I(name112);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
                }
            }
            interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
            if (interfaceC1131a0M8094B == null) {
                return true;
            }
            C18167f name113 = interfaceC1131a0.getName();
            C19981l.m26524f(name113, "getName(...)");
            linkedHashSetM8102I = m8102I(name113);
            if (linkedHashSetM8102I.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (interfaceC1131a3.isSuspend()) {
                }
            }
            return true;
        }
        LinkedHashSet linkedHashSetM8102I8 = m8102I(c18167f);
        arrayList2 = new ArrayList();
        while (r2.hasNext()) {
            interfaceC1131a2 = (InterfaceC1131a0) obj;
            C19981l.m26525g(interfaceC1131a2, "<this>");
            if (C4011J.m6088b(interfaceC1131a2) != null) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            int i15 = C4020g.f13687l;
            name = interfaceC1131a0.getName();
            C19981l.m26524f(name, "getName(...)");
            if (!C4020g.m6106b(name)) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name114 = interfaceC1131a0.getName();
                C19981l.m26524f(name114, "getName(...)");
                linkedHashSetM8102I = m8102I(name114);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            C18167f name115 = interfaceC1131a0.getName();
            C19981l.m26524f(name115, "getName(...)");
            LinkedHashSet linkedHashSetM8102I9 = m8102I(name115);
            arrayList = new ArrayList();
            it = linkedHashSetM8102I9.iterator();
            while (it.hasNext()) {
                interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
                if (interfaceC1168vM6105a != null) {
                    arrayList.add(interfaceC1168vM6105a);
                }
            }
            if (arrayList.isEmpty()) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name116 = interfaceC1131a0.getName();
                C19981l.m26524f(name116, "getName(...)");
                linkedHashSetM8102I = m8102I(name116);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
                }
            }
            interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
            if (interfaceC1131a0M8094B == null) {
                return true;
            }
            C18167f name117 = interfaceC1131a0.getName();
            C19981l.m26524f(name117, "getName(...)");
            linkedHashSetM8102I = m8102I(name117);
            if (linkedHashSetM8102I.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (interfaceC1131a3.isSuspend()) {
                }
            }
            return true;
        }
        InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F1 = interfaceC1131a0.mo1969F0();
        aVarMo1969F1.mo1985o(c18167f);
        aVarMo1969F1.mo1988r();
        aVarMo1969F1.mo1980j();
        InterfaceC1168v interfaceC1168vBuild2 = aVarMo1969F1.build();
        C19981l.m26522d(interfaceC1168vBuild2);
        interfaceC1131a1 = (InterfaceC1131a0) interfaceC1168vBuild2;
        if (arrayList2.isEmpty()) {
            int i16 = C4020g.f13687l;
            name = interfaceC1131a0.getName();
            C19981l.m26524f(name, "getName(...)");
            if (!C4020g.m6106b(name)) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name118 = interfaceC1131a0.getName();
                C19981l.m26524f(name118, "getName(...)");
                linkedHashSetM8102I = m8102I(name118);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            C18167f name119 = interfaceC1131a0.getName();
            C19981l.m26524f(name119, "getName(...)");
            LinkedHashSet linkedHashSetM8102I10 = m8102I(name119);
            arrayList = new ArrayList();
            it = linkedHashSetM8102I10.iterator();
            while (it.hasNext()) {
                interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
                if (interfaceC1168vM6105a != null) {
                    arrayList.add(interfaceC1168vM6105a);
                }
            }
            if (arrayList.isEmpty()) {
                interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
                if (interfaceC1131a0M8094B == null) {
                    return true;
                }
                C18167f name1110 = interfaceC1131a0.getName();
                C19981l.m26524f(name1110, "getName(...)");
                linkedHashSetM8102I = m8102I(name1110);
                if (linkedHashSetM8102I.isEmpty()) {
                    return true;
                }
                while (r10.hasNext()) {
                    if (interfaceC1131a3.isSuspend()) {
                    }
                }
                return true;
            }
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
                }
            }
            interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
            if (interfaceC1131a0M8094B == null) {
                return true;
            }
            C18167f name1111 = interfaceC1131a0.getName();
            C19981l.m26524f(name1111, "getName(...)");
            linkedHashSetM8102I = m8102I(name1111);
            if (linkedHashSetM8102I.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (interfaceC1131a3.isSuspend()) {
                }
            }
            return true;
        }
        it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            if (m8096E((InterfaceC1131a0) it3.next(), interfaceC1131a1)) {
            }
        }
        int i17 = C4020g.f13687l;
        name = interfaceC1131a0.getName();
        C19981l.m26524f(name, "getName(...)");
        if (!C4020g.m6106b(name)) {
            interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
            if (interfaceC1131a0M8094B == null) {
                return true;
            }
            C18167f name1112 = interfaceC1131a0.getName();
            C19981l.m26524f(name1112, "getName(...)");
            linkedHashSetM8102I = m8102I(name1112);
            if (linkedHashSetM8102I.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (interfaceC1131a3.isSuspend()) {
                }
            }
            return true;
        }
        C18167f name1113 = interfaceC1131a0.getName();
        C19981l.m26524f(name1113, "getName(...)");
        LinkedHashSet linkedHashSetM8102I11 = m8102I(name1113);
        arrayList = new ArrayList();
        it = linkedHashSetM8102I11.iterator();
        while (it.hasNext()) {
            interfaceC1168vM6105a = C4020g.m6105a((InterfaceC1131a0) it.next());
            if (interfaceC1168vM6105a != null) {
                arrayList.add(interfaceC1168vM6105a);
            }
        }
        if (arrayList.isEmpty()) {
            interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
            if (interfaceC1131a0M8094B == null) {
                return true;
            }
            C18167f name1114 = interfaceC1131a0.getName();
            C19981l.m26524f(name1114, "getName(...)");
            linkedHashSetM8102I = m8102I(name1114);
            if (linkedHashSetM8102I.isEmpty()) {
                return true;
            }
            while (r10.hasNext()) {
                if (interfaceC1131a3.isSuspend()) {
                }
            }
            return true;
        }
        it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (m8099K(interfaceC1131a0, (InterfaceC1168v) it2.next())) {
            }
        }
        interfaceC1131a0M8094B = m8094B(interfaceC1131a0);
        if (interfaceC1131a0M8094B == null) {
            return true;
        }
        C18167f name1115 = interfaceC1131a0.getName();
        C19981l.m26524f(name1115, "getName(...)");
        linkedHashSetM8102I = m8102I(name1115);
        if (linkedHashSetM8102I.isEmpty()) {
            return true;
        }
        while (r10.hasNext()) {
            if (interfaceC1131a3.isSuspend()) {
            }
        }
        return true;
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final void m8105M(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        C4813c c4813c = this.f18574b.f16106a;
        C0984s.m1703e(c4813c.f16084n, location, this.f18673n, name);
    }

    /* JADX INFO: renamed from: N */
    public final ArrayList m8106N(C18167f c18167f) {
        Collection<InterfaceC6856q> collectionMo8087e = this.f18577e.invoke().mo8087e(c18167f);
        ArrayList arrayList = new ArrayList(C10077p.m14397A(collectionMo8087e, 10));
        Iterator<T> it = collectionMo8087e.iterator();
        while (it.hasNext()) {
            arrayList.add(m8081t((InterfaceC6856q) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: O */
    public final ArrayList m8107O(C18167f c18167f) {
        LinkedHashSet linkedHashSetM8102I = m8102I(c18167f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetM8102I) {
            InterfaceC1131a0 interfaceC1131a0 = (InterfaceC1131a0) obj;
            C19981l.m26525g(interfaceC1131a0, "<this>");
            if (C4011J.m6088b(interfaceC1131a0) == null && C4020g.m6105a(interfaceC1131a0) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p375Ri.AbstractC5448L, p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: b */
    public final Collection mo3365b(C18167f name, EnumC3767c location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        m8105M(name, location);
        return super.mo3365b(name, location);
    }

    @Override // p375Ri.AbstractC5448L, p782nj.AbstractC20898m, p782nj.InterfaceC20897l
    /* JADX INFO: renamed from: f */
    public final Collection<InterfaceC1131a0> mo3367f(C18167f name, InterfaceC3765a location) {
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        m8105M(name, location);
        return super.mo3367f(name, location);
    }

    @Override // p782nj.AbstractC20898m, p782nj.InterfaceC20900o
    /* JADX INFO: renamed from: g */
    public final InterfaceC1144h mo8065g(C18167f name, InterfaceC3765a location) {
        InterfaceC23365h<C18167f, InterfaceC1138e> interfaceC23365h;
        InterfaceC1138e interfaceC1138eInvoke;
        C19981l.m26525g(name, "name");
        C19981l.m26525g(location, "location");
        m8105M(name, location);
        C5479v c5479v = this.f18575c;
        return (c5479v == null || (interfaceC23365h = c5479v.f18680u) == null || (interfaceC1138eInvoke = interfaceC23365h.invoke(name)) == null) ? this.f18680u.invoke(name) : interfaceC1138eInvoke;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: h */
    public final Set mo8066h(C20889d kindFilter, C20896k c20896k) {
        C19981l.m26525g(kindFilter, "kindFilter");
        return C10060L.m14338u(this.f18677r.invoke(), this.f18679t.invoke().keySet());
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: i */
    public final Set mo8067i(C20889d kindFilter, C20896k c20896k) {
        C19981l.m26525g(kindFilter, "kindFilter");
        InterfaceC1138e interfaceC1138e = this.f18673n;
        Collection<AbstractC23607z> collectionMo3337b = interfaceC1138e.mo1227i().mo3337b();
        C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = collectionMo3337b.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(((AbstractC23607z) it.next()).mo8499l().mo3364a(), linkedHashSet);
        }
        InterfaceC23366i<InterfaceC5460c> interfaceC23366i = this.f18577e;
        linkedHashSet.addAll(interfaceC23366i.invoke().mo8083a());
        linkedHashSet.addAll(interfaceC23366i.invoke().mo8084b());
        linkedHashSet.addAll(mo8066h(kindFilter, c20896k));
        C4819i c4819i = this.f18574b;
        linkedHashSet.addAll(c4819i.f16106a.f16094x.mo26895h(interfaceC1138e, c4819i));
        return linkedHashSet;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: j */
    public final void mo8076j(C18167f name, ArrayList arrayList) {
        C19981l.m26525g(name, "name");
        boolean zMo5250l = this.f18674o.mo5250l();
        InterfaceC1138e interfaceC1138e = this.f18673n;
        C4819i c4819i = this.f18574b;
        if (zMo5250l) {
            InterfaceC23366i<InterfaceC5460c> interfaceC23366i = this.f18577e;
            if (interfaceC23366i.invoke().mo8088f(name) != null) {
                if (arrayList.isEmpty()) {
                    InterfaceC6861v interfaceC6861vMo8088f = interfaceC23366i.invoke().mo8088f(name);
                    C19981l.m26522d(interfaceC6861vMo8088f);
                    C4816f c4816fM1397i = C0767v.m1397i(c4819i, interfaceC6861vMo8088f);
                    C18167f name2 = interfaceC6861vMo8088f.getName();
                    C4813c c4813c = c4819i.f16106a;
                    C4672e c4672eM6925b1 = C4672e.m6925b1(interfaceC1138e, c4816fM1397i, name2, c4813c.f16080j.m4774a(interfaceC6861vMo8088f), true);
                    C6208a c6208aM16706h = C12960X0.m16706h(EnumC23588l0.COMMON, false, null, 6);
                    AbstractC23607z abstractC23607zM8486d = c4819i.f16109d.m8486d(interfaceC6861vMo8088f.getType(), c6208aM16706h);
                    InterfaceC1127X interfaceC1127XMo8078p = mo8078p();
                    C10085x c10085x = C10085x.f36819a;
                    EnumC1106B.Companion.getClass();
                    c4672eM6925b1.mo3317a1(null, interfaceC1127XMo8078p, c10085x, c10085x, c10085x, abstractC23607zM8486d, EnumC1106B.OPEN, C1162q.f3464e, null);
                    c4672eM6925b1.m6926c1(false, false);
                    c4813c.f16077g.getClass();
                    arrayList.add(c4672eM6925b1);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC1131a0) it.next()).mo1855g().isEmpty()) {
                        }
                    }
                    InterfaceC6861v interfaceC6861vMo8088f2 = interfaceC23366i.invoke().mo8088f(name);
                    C19981l.m26522d(interfaceC6861vMo8088f2);
                    C4816f c4816fM1397i2 = C0767v.m1397i(c4819i, interfaceC6861vMo8088f2);
                    C18167f name3 = interfaceC6861vMo8088f2.getName();
                    C4813c c4813c2 = c4819i.f16106a;
                    C4672e c4672eM6925b2 = C4672e.m6925b1(interfaceC1138e, c4816fM1397i2, name3, c4813c2.f16080j.m4774a(interfaceC6861vMo8088f2), true);
                    C6208a c6208aM16706h2 = C12960X0.m16706h(EnumC23588l0.COMMON, false, null, 6);
                    AbstractC23607z abstractC23607zM8486d2 = c4819i.f16109d.m8486d(interfaceC6861vMo8088f2.getType(), c6208aM16706h2);
                    InterfaceC1127X interfaceC1127XMo8078p2 = mo8078p();
                    C10085x c10085x2 = C10085x.f36819a;
                    EnumC1106B.Companion.getClass();
                    c4672eM6925b2.mo3317a1(null, interfaceC1127XMo8078p2, c10085x2, c10085x2, c10085x2, abstractC23607zM8486d2, EnumC1106B.OPEN, C1162q.f3464e, null);
                    c4672eM6925b2.m6926c1(false, false);
                    c4813c2.f16077g.getClass();
                    arrayList.add(c4672eM6925b2);
                }
            }
        }
        c4819i.f16106a.f16094x.mo26892e(interfaceC1138e, name, arrayList, c4819i);
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: k */
    public final InterfaceC5460c mo8068k() {
        return new C5459b(this.f18674o, C5474q.f18667a);
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: m */
    public final void mo8069m(LinkedHashSet linkedHashSet, C18167f name) {
        C19981l.m26525g(name, "name");
        LinkedHashSet linkedHashSetM8102I = m8102I(name);
        ArrayList arrayList = C4012K.f13665a;
        if (!C4012K.f13674j.contains(name) && !C4020g.m6106b(name)) {
            if (!linkedHashSetM8102I.isEmpty()) {
                Iterator it = linkedHashSetM8102I.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC1168v) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedHashSetM8102I) {
                if (m8104L((InterfaceC1131a0) obj)) {
                    arrayList2.add(obj);
                }
            }
            m8109w(linkedHashSet, name, arrayList2, false);
            return;
        }
        C0908e c0908e = new C0908e();
        LinkedHashSet linkedHashSetM5315t = C3408a.m5315t(name, linkedHashSetM8102I, C10085x.f36819a, this.f18673n, InterfaceC22862r.f76191a, this.f18574b.f16106a.f16091u.f79692e);
        m8110x(name, linkedHashSet, linkedHashSetM5315t, linkedHashSet, new C5477t(1, this, C5479v.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0));
        m8110x(name, linkedHashSet, linkedHashSetM5315t, c0908e, new C5478u(1, this, C5479v.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : linkedHashSetM8102I) {
            if (m8104L((InterfaceC1131a0) obj2)) {
                arrayList3.add(obj2);
            }
        }
        m8109w(linkedHashSet, name, C10083v.m14465u0(c0908e, arrayList3), true);
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [ai.k, java.lang.Object] */
    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: n */
    public final void mo8077n(C18167f name, ArrayList arrayList) {
        InterfaceC6856q interfaceC6856q;
        C19981l.m26525g(name, "name");
        boolean zMo5248j = this.f18674o.mo5248j();
        C4819i c4819i = this.f18574b;
        if (zMo5248j && (interfaceC6856q = (InterfaceC6856q) C10083v.m14414A0(this.f18577e.invoke().mo8087e(name))) != null) {
            C4673f c4673fM6928T0 = C4673f.m6928T0(this.f18673n, C0767v.m1397i(c4819i, interfaceC6856q), EnumC1106B.FINAL, C4013L.m6092a(interfaceC6856q.getVisibility()), false, interfaceC6856q.getName(), c4819i.f16106a.f16080j.m4774a(interfaceC6856q), false);
            C1996U c1996uM24916c = C18788g.m24916c(c4673fM6928T0, InterfaceC1441g.a.f4468a);
            c4673fM6928T0.m3300Q0(c1996uM24916c, null, null, null);
            C19981l.m26525g(c4819i, "<this>");
            AbstractC23607z abstractC23607zM8074l = AbstractC5448L.m8074l(interfaceC6856q, new C4819i(c4819i.f16106a, new C4820j(c4819i, c4673fM6928T0, interfaceC6856q, 0), c4819i.f16108c));
            C10085x c10085x = C10085x.f36819a;
            c4673fM6928T0.m3302S0(abstractC23607zM8074l, c10085x, mo8078p(), null, c10085x);
            c1996uM24916c.f6521y = abstractC23607zM8074l;
            arrayList.add(c4673fM6928T0);
        }
        Set<InterfaceC1124U> setM8103J = m8103J(name);
        if (setM8103J.isEmpty()) {
            return;
        }
        C0908e c0908e = new C0908e();
        C0908e c0908e2 = new C0908e();
        m8111y(setM8103J, arrayList, c0908e, new C2002a(this, 2));
        m8111y(C10060L.m14336s(setM8103J, c0908e), c0908e2, null, new C5476s(this, 0));
        LinkedHashSet linkedHashSetM14338u = C10060L.m14338u(setM8103J, c0908e2);
        C4813c c4813c = c4819i.f16106a;
        arrayList.addAll(C3408a.m5315t(name, linkedHashSetM14338u, arrayList, this.f18673n, c4813c.f16076f, c4813c.f16091u.f79692e));
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: o */
    public final Set mo8070o(C20889d kindFilter) {
        C19981l.m26525g(kindFilter, "kindFilter");
        if (this.f18674o.mo5248j()) {
            return mo3364a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.f18577e.invoke().mo8085c());
        Collection<AbstractC23607z> collectionMo3337b = this.f18673n.mo1227i().mo3337b();
        C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
        Iterator<T> it = collectionMo3337b.iterator();
        while (it.hasNext()) {
            C10080s.m14400D(((AbstractC23607z) it.next()).mo8499l().mo3366c(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: p */
    public final InterfaceC1127X mo8078p() {
        InterfaceC1138e interfaceC1138e = this.f18673n;
        if (interfaceC1138e != null) {
            int i10 = C18789h.f60434a;
            return interfaceC1138e.mo1867H0();
        }
        C18789h.m24925a(0);
        throw null;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: q */
    public final InterfaceC1150k mo8071q() {
        return this.f18673n;
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: r */
    public final boolean mo8079r(C4672e c4672e) {
        if (this.f18674o.mo5248j()) {
            return false;
        }
        return m8104L(c4672e);
    }

    @Override // p375Ri.AbstractC5448L
    /* JADX INFO: renamed from: s */
    public final AbstractC5448L.a mo8080s(InterfaceC6856q method, ArrayList arrayList, AbstractC23607z abstractC23607z, List list) {
        C19981l.m26525g(method, "method");
        this.f18574b.f16106a.f16075e.getClass();
        if (this.f18673n != null) {
            List list2 = Collections.EMPTY_LIST;
            if (list2 != null) {
                return new AbstractC5448L.a(abstractC23607z, list, arrayList, list2);
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "signatureErrors", "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature", "<init>"));
        }
        Object[] objArr = new Object[3];
        switch (1) {
            case 1:
                objArr[0] = "owner";
                break;
            case 2:
                objArr[0] = "returnType";
                break;
            case 3:
                objArr[0] = "valueParameters";
                break;
            case 4:
                objArr[0] = "typeParameters";
                break;
            case 5:
                objArr[0] = "descriptor";
                break;
            case 6:
                objArr[0] = "signatureErrors";
                break;
            default:
                objArr[0] = "method";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
        objArr[2] = "resolvePropagatedSignature";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p375Ri.AbstractC5448L
    public final String toString() {
        return "Lazy Java member scope for " + this.f18674o.mo5245c();
    }

    /* JADX INFO: renamed from: v */
    public final void m8108v(ArrayList arrayList, C4669b c4669b, int i10, InterfaceC6856q interfaceC6856q, AbstractC23607z abstractC23607z, AbstractC23607z abstractC23607z2) {
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        C18167f name = interfaceC6856q.getName();
        if (abstractC23607z != null) {
            arrayList.add(new C2011e0(c4669b, null, i10, c25963a, name, C23590m0.m29949g(abstractC23607z, false), interfaceC6856q.mo5225F(), false, false, abstractC23607z2 != null ? C23590m0.m29949g(abstractC23607z2, false) : null, this.f18574b.f16106a.f16080j.m4774a(interfaceC6856q)));
        } else {
            C23590m0.m29943a(2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m8109w(LinkedHashSet linkedHashSet, C18167f c18167f, ArrayList arrayList, boolean z10) {
        C4813c c4813c = this.f18574b.f16106a;
        LinkedHashSet<InterfaceC1131a0> linkedHashSetM5315t = C3408a.m5315t(c18167f, arrayList, linkedHashSet, this.f18673n, c4813c.f16076f, c4813c.f16091u.f79692e);
        if (!z10) {
            linkedHashSet.addAll(linkedHashSetM5315t);
            return;
        }
        ArrayList arrayListM14465u0 = C10083v.m14465u0(linkedHashSetM5315t, linkedHashSet);
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(linkedHashSetM5315t, 10));
        for (InterfaceC1131a0 interfaceC1131a0M8093A : linkedHashSetM5315t) {
            InterfaceC1131a0 interfaceC1131a0 = (InterfaceC1131a0) C4011J.m6089c(interfaceC1131a0M8093A);
            if (interfaceC1131a0 != null) {
                interfaceC1131a0M8093A = m8093A(interfaceC1131a0M8093A, interfaceC1131a0, arrayListM14465u0);
            }
            arrayList2.add(interfaceC1131a0M8093A);
        }
        linkedHashSet.addAll(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0067  */
    /* JADX INFO: renamed from: x */
    public final void m8110x(C18167f c18167f, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, AbstractSet abstractSet, InterfaceC21233l interfaceC21233l) {
        InterfaceC1131a0 interfaceC1131a0M8093A;
        Object next;
        InterfaceC1131a0 interfaceC1131a0;
        InterfaceC1131a0 interfaceC1131a0M8093A2;
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            InterfaceC1131a0 interfaceC1131a1 = (InterfaceC1131a0) it.next();
            InterfaceC1131a0 interfaceC1131a2 = (InterfaceC1131a0) C4011J.m6088b(interfaceC1131a1);
            InterfaceC1131a0 interfaceC1131a3 = null;
            if (interfaceC1131a2 != null) {
                String strM6087a = C4011J.m6087a(interfaceC1131a2);
                C19981l.m26522d(strM6087a);
                Iterator it2 = ((Collection) interfaceC21233l.invoke(C18167f.m24182o(strM6087a))).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        interfaceC1131a0M8093A = null;
                        break;
                    }
                    InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F0 = ((InterfaceC1131a0) it2.next()).mo1969F0();
                    aVarMo1969F0.mo1985o(c18167f);
                    aVarMo1969F0.mo1988r();
                    aVarMo1969F0.mo1980j();
                    InterfaceC1168v interfaceC1168vBuild = aVarMo1969F0.build();
                    C19981l.m26522d(interfaceC1168vBuild);
                    InterfaceC1131a0 interfaceC1131a4 = (InterfaceC1131a0) interfaceC1168vBuild;
                    if (m8096E(interfaceC1131a2, interfaceC1131a4)) {
                        interfaceC1131a0M8093A = m8093A(interfaceC1131a4, interfaceC1131a2, linkedHashSet);
                        break;
                    }
                }
            } else {
                interfaceC1131a0M8093A = null;
                break;
            }
            C0236h.m484e(abstractSet, interfaceC1131a0M8093A);
            InterfaceC1168v interfaceC1168vM6105a = C4020g.m6105a(interfaceC1131a1);
            if (interfaceC1168vM6105a == null) {
                interfaceC1131a0M8093A2 = null;
            } else {
                C18167f name = interfaceC1168vM6105a.getName();
                C19981l.m26524f(name, "getName(...)");
                Iterator it3 = ((Iterable) interfaceC21233l.invoke(name)).iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!m8099K((InterfaceC1131a0) next, interfaceC1168vM6105a));
                InterfaceC1131a0 interfaceC1131a5 = (InterfaceC1131a0) next;
                if (interfaceC1131a5 != null) {
                    InterfaceC1168v.a<? extends InterfaceC1168v> aVarMo1969F1 = interfaceC1131a5.mo1969F0();
                    List<InterfaceC1157n0> listMo1855g = interfaceC1168vM6105a.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    List<InterfaceC1157n0> list = listMo1855g;
                    ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(((InterfaceC1157n0) it4.next()).getType());
                    }
                    List<InterfaceC1157n0> listMo1855g2 = interfaceC1131a5.mo1855g();
                    C19981l.m26524f(listMo1855g2, "getValueParameters(...)");
                    aVarMo1969F1.mo1971a(C17167h0.m21476d(arrayList, listMo1855g2, interfaceC1168vM6105a));
                    aVarMo1969F1.mo1988r();
                    aVarMo1969F1.mo1980j();
                    aVarMo1969F1.mo1982l();
                    interfaceC1131a0 = (InterfaceC1131a0) aVarMo1969F1.build();
                } else {
                    interfaceC1131a0 = null;
                }
                if (interfaceC1131a0 == null) {
                    interfaceC1131a0M8093A2 = null;
                } else {
                    if (!m8104L(interfaceC1131a0)) {
                        interfaceC1131a0 = null;
                    }
                    if (interfaceC1131a0 != null) {
                        interfaceC1131a0M8093A2 = m8093A(interfaceC1131a0, interfaceC1168vM6105a, linkedHashSet);
                    } else {
                        interfaceC1131a0M8093A2 = null;
                    }
                }
            }
            C0236h.m484e(abstractSet, interfaceC1131a0M8093A2);
            if (interfaceC1131a1.isSuspend()) {
                C18167f name2 = interfaceC1131a1.getName();
                C19981l.m26524f(name2, "getName(...)");
                Iterator it5 = ((Iterable) interfaceC21233l.invoke(name2)).iterator();
                while (it5.hasNext()) {
                    InterfaceC1131a0 interfaceC1131a0M8094B = m8094B((InterfaceC1131a0) it5.next());
                    if (interfaceC1131a0M8094B == null || !m8095D(interfaceC1131a0M8094B, interfaceC1131a1)) {
                        interfaceC1131a0M8094B = null;
                    }
                    if (interfaceC1131a0M8094B != null) {
                        interfaceC1131a3 = interfaceC1131a0M8094B;
                        break;
                    }
                }
            }
            C0236h.m484e(abstractSet, interfaceC1131a3);
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m8111y(Set set, AbstractCollection abstractCollection, C0908e c0908e, InterfaceC21233l interfaceC21233l) {
        InterfaceC1131a0 interfaceC1131a0M8098H;
        C1997V c1997vM24923j;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC1124U interfaceC1124U = (InterfaceC1124U) it.next();
            C4671d c4671d = null;
            if (m8100C(interfaceC1124U, interfaceC21233l)) {
                InterfaceC1131a0 interfaceC1131a0M8101G = m8101G(interfaceC1124U, interfaceC21233l);
                C19981l.m26522d(interfaceC1131a0M8101G);
                if (interfaceC1124U.mo1909N()) {
                    interfaceC1131a0M8098H = m8098H(interfaceC1124U, interfaceC21233l);
                    C19981l.m26522d(interfaceC1131a0M8098H);
                } else {
                    interfaceC1131a0M8098H = null;
                }
                if (interfaceC1131a0M8098H != null) {
                    interfaceC1131a0M8098H.mo1231p();
                    interfaceC1131a0M8101G.mo1231p();
                }
                C4671d c4671d2 = new C4671d(this.f18673n, interfaceC1131a0M8101G, interfaceC1131a0M8098H, interfaceC1124U);
                AbstractC23607z returnType = interfaceC1131a0M8101G.getReturnType();
                C19981l.m26522d(returnType);
                C10085x c10085x = C10085x.f36819a;
                c4671d2.m3302S0(returnType, c10085x, mo8078p(), null, c10085x);
                C1996U c1996uM24922i = C18788g.m24922i(c4671d2, interfaceC1131a0M8101G.getAnnotations(), false, interfaceC1131a0M8101G.mo1225h());
                c1996uM24922i.f6490x = interfaceC1131a0M8101G;
                c1996uM24922i.m3307P0(c4671d2.getType());
                if (interfaceC1131a0M8098H != null) {
                    List<InterfaceC1157n0> listMo1855g = interfaceC1131a0M8098H.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) C10083v.m14448d0(listMo1855g);
                    if (interfaceC1157n0 == null) {
                        throw new AssertionError("No parameter found for " + interfaceC1131a0M8098H);
                    }
                    c1997vM24923j = C18788g.m24923j(c4671d2, interfaceC1131a0M8098H.getAnnotations(), interfaceC1157n0.getAnnotations(), false, interfaceC1131a0M8098H.getVisibility(), interfaceC1131a0M8098H.mo1225h());
                    c1997vM24923j.f6490x = interfaceC1131a0M8098H;
                } else {
                    c1997vM24923j = null;
                }
                c4671d2.m3300Q0(c1996uM24922i, c1997vM24923j, null, null);
                c4671d = c4671d2;
            }
            if (c4671d != null) {
                abstractCollection.add(c4671d);
                if (c0908e != null) {
                    c0908e.add(interfaceC1124U);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public final Collection<AbstractC23607z> m8112z() {
        boolean z10 = this.f18675p;
        InterfaceC1138e interfaceC1138e = this.f18673n;
        if (!z10) {
            return this.f18574b.f16106a.f16091u.f79690c.mo30241g(interfaceC1138e);
        }
        Collection<AbstractC23607z> collectionMo3337b = interfaceC1138e.mo1227i().mo3337b();
        C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
        return collectionMo3337b;
    }
}
