package p838qj;

import bi.AbstractC10052D;
import bi.C10055G;
import bi.C10056H;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import dj.C18167f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0428s;
import p106Ei.C1112H;
import p106Ei.C1167u;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1136d;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1157n0;
import p127Fi.C1437c;
import p515Yi.C7996a;
import p552aj.C8551b;
import p552aj.InterfaceC8552c;
import p659gj.C18789h;
import p699ij.AbstractC19227g;
import p699ij.AbstractC19231k;
import p699ij.C19218A;
import p699ij.C19219B;
import p699ij.C19220C;
import p699ij.C19221a;
import p699ij.C19222b;
import p699ij.C19223c;
import p699ij.C19224d;
import p699ij.C19225e;
import p699ij.C19229i;
import p699ij.C19230j;
import p699ij.C19232l;
import p699ij.C19233m;
import p699ij.C19240t;
import p699ij.C19241u;
import p699ij.C19243w;
import p699ij.C19244x;
import p699ij.C19245y;
import p699ij.C19246z;
import p902ui.C23534e;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p938wj.C24724l;

/* JADX INFO: renamed from: qj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22850f {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1108D f76142a;

    /* JADX INFO: renamed from: b */
    public final C1112H f76143b;

    /* JADX INFO: renamed from: qj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f76144a;

        static {
            int[] iArr = new int[C7996a.b.c.EnumC26075c.values().length];
            try {
                iArr[C7996a.b.c.EnumC26075c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[C7996a.b.c.EnumC26075c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f76144a = iArr;
        }
    }

    public C22850f(InterfaceC1108D module, C1112H notFoundClasses) {
        C19981l.m26525g(module, "module");
        C19981l.m26525g(notFoundClasses, "notFoundClasses");
        this.f76142a = module;
        this.f76143b = notFoundClasses;
    }

    /* JADX INFO: renamed from: a */
    public final C1437c m29158a(C7996a proto, InterfaceC8552c nameResolver) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        InterfaceC1138e interfaceC1138eM1966c = C1167u.m1966c(this.f76142a, C22835F.m29143a(nameResolver, proto.f27358c), this.f76143b);
        Map mapM14330y = C10086y.f36820a;
        if (proto.f27359d.size() != 0 && !C24724l.m30719f(interfaceC1138eM1966c)) {
            int i10 = C18789h.f60434a;
            if (C18789h.m24938n(interfaceC1138eM1966c, EnumC1140f.ANNOTATION_CLASS)) {
                Collection<InterfaceC1136d> collectionMo1224f = interfaceC1138eM1966c.mo1224f();
                C19981l.m26524f(collectionMo1224f, "getConstructors(...)");
                InterfaceC1136d interfaceC1136d = (InterfaceC1136d) C10083v.m14414A0(collectionMo1224f);
                if (interfaceC1136d != null) {
                    List<InterfaceC1157n0> listMo1855g = interfaceC1136d.mo1855g();
                    C19981l.m26524f(listMo1855g, "getValueParameters(...)");
                    List<InterfaceC1157n0> list = listMo1855g;
                    int iM14317n = C10055G.m14317n(C10077p.m14397A(list, 10));
                    if (iM14317n < 16) {
                        iM14317n = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
                    for (Object obj : list) {
                        linkedHashMap.put(((InterfaceC1157n0) obj).getName(), obj);
                    }
                    List<C7996a.b> list2 = proto.f27359d;
                    C19981l.m26524f(list2, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (C7996a.b bVar : list2) {
                        C19981l.m26522d(bVar);
                        InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) linkedHashMap.get(C22835F.m29144b(nameResolver, bVar.f27366c));
                        Object pair = null;
                        if (interfaceC1157n0 != null) {
                            C18167f c18167fM29144b = C22835F.m29144b(nameResolver, bVar.f27366c);
                            AbstractC23607z type = interfaceC1157n0.getType();
                            C19981l.m26524f(type, "getType(...)");
                            C7996a.b.c cVar = bVar.f27367d;
                            C19981l.m26524f(cVar, "getValue(...)");
                            AbstractC19227g<?> abstractC19227gM29160c = m29160c(type, cVar, nameResolver);
                            pair = m29159b(abstractC19227gM29160c, type, cVar) ? abstractC19227gM29160c : null;
                            if (pair == null) {
                                String message = "Unexpected argument value: actual type " + cVar.f27379c + " != expected type " + type;
                                C19981l.m26525g(message, "message");
                                pair = new AbstractC19231k.a(message);
                            }
                            pair = new Pair(c18167fM29144b, pair);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapM14330y = C10056H.m14330y(arrayList);
                }
            }
        }
        return new C1437c(interfaceC1138eM1966c.mo1865m(), mapM14330y, InterfaceC1133b0.f3439a);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29159b(AbstractC19227g<?> abstractC19227g, AbstractC23607z abstractC23607z, C7996a.b.c cVar) {
        C7996a.b.c.EnumC26075c enumC26075c = cVar.f27379c;
        int i10 = enumC26075c == null ? -1 : a.f76144a[enumC26075c.ordinal()];
        if (i10 == 10) {
            InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
            InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
            if (interfaceC1138e == null) {
                return true;
            }
            C18167f c18167f = AbstractC0422m.f1448e;
            return AbstractC0422m.m766b(interfaceC1138e, C0428s.a.f1498Q);
        }
        InterfaceC1108D interfaceC1108D = this.f76142a;
        if (i10 != 13) {
            return C19981l.m26521c(abstractC19227g.mo25599a(interfaceC1108D), abstractC23607z);
        }
        if (abstractC19227g instanceof C19222b) {
            C19222b c19222b = (C19222b) abstractC19227g;
            if (((List) c19222b.f61473a).size() == cVar.f27387l.size()) {
                AbstractC23607z abstractC23607zM775g = interfaceC1108D.mo1816j().m775g(abstractC23607z);
                if (abstractC23607zM775g == null) {
                    return false;
                }
                Iterable iterableM14388r = C10076o.m14388r((Collection) c19222b.f61473a);
                if ((iterableM14388r instanceof Collection) && ((Collection) iterableM14388r).isEmpty()) {
                    return true;
                }
                Iterator<Integer> it = iterableM14388r.iterator();
                while (((C23534e) it).f78737c) {
                    int iMo2110a = ((AbstractC10052D) it).mo2110a();
                    AbstractC19227g<?> abstractC19227g2 = (AbstractC19227g) ((List) c19222b.f61473a).get(iMo2110a);
                    C7996a.b.c cVar2 = cVar.f27387l.get(iMo2110a);
                    C19981l.m26524f(cVar2, "getArrayElement(...)");
                    if (!m29159b(abstractC19227g2, abstractC23607zM775g, cVar2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + abstractC19227g).toString());
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC19227g<?> m29160c(AbstractC23607z abstractC23607z, C7996a.b.c value, InterfaceC8552c nameResolver) {
        C19981l.m26525g(value, "value");
        C19981l.m26525g(nameResolver, "nameResolver");
        boolean zBooleanValue = C8551b.f29563N.m11037c(value.f27389y).booleanValue();
        C7996a.b.c.EnumC26075c enumC26075c = value.f27379c;
        switch (enumC26075c == null ? -1 : a.f76144a[enumC26075c.ordinal()]) {
            case 1:
                byte b10 = (byte) value.f27380d;
                return zBooleanValue ? new C19246z(b10) : new C19224d(b10);
            case 2:
                return new C19225e(Character.valueOf((char) value.f27380d));
            case 3:
                short s10 = (short) value.f27380d;
                return zBooleanValue ? new C19220C(s10) : new C19243w(s10);
            case 4:
                int i10 = (int) value.f27380d;
                return zBooleanValue ? new C19218A(i10) : new C19233m(i10);
            case 5:
                long j10 = value.f27380d;
                return zBooleanValue ? new C19219B(j10) : new C19241u(j10);
            case 6:
                return new C19232l(value.f27381e);
            case 7:
                return new C19229i(value.f27382f);
            case 8:
                return new C19223c(Boolean.valueOf(value.f27380d != 0));
            case 9:
                return new C19244x(nameResolver.mo11043c(value.f27383g));
            case 10:
                return new C19240t(C22835F.m29143a(nameResolver, value.f27384h), value.f27388x);
            case 11:
                return new C19230j(C22835F.m29143a(nameResolver, value.f27384h), C22835F.m29144b(nameResolver, value.f27385j));
            case 12:
                C7996a c7996a = value.f27386k;
                C19981l.m26524f(c7996a, "getAnnotation(...)");
                return new C19221a(m29158a(c7996a, nameResolver));
            case 13:
                List<C7996a.b.c> list = value.f27387l;
                C19981l.m26524f(list, "getArrayElementList(...)");
                List<C7996a.b.c> list2 = list;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                for (C7996a.b.c cVar : list2) {
                    AbstractC23547H abstractC23547HM773e = this.f76142a.mo1816j().m773e();
                    C19981l.m26522d(cVar);
                    arrayList.add(m29160c(abstractC23547HM773e, cVar, nameResolver));
                }
                return new C19245y(arrayList, abstractC23607z);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.f27379c + " (expected " + abstractC23607z + ')').toString());
        }
    }
}
