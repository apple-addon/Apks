package p348qj;

import Bi.m;
import Bi.s;
import Ei.C1087u;
import Ei.D;
import Ei.EnumC1073f;
import Ei.H;
import Ei.InterfaceC1071d;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.b0;
import Ei.n0;
import Fi.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p021aj.b;
import p042bi.G;
import p042bi.o;
import p042bi.p;
import p042bi.v;
import p042bi.y;
import p087dj.f;
import p151gj.h;
import p190ij.A;
import p190ij.B;
import p190ij.C;
import p190ij.C5078a;
import p190ij.C5079b;
import p190ij.C5080c;
import p190ij.d;
import p190ij.g;
import p190ij.i;
import p190ij.j;
import p190ij.k;
import p190ij.t;
import p190ij.u;
import p190ij.w;
import p190ij.x;
import p190ij.z;
import p425ui.e;
import p426uj.AbstractC6333z;

/* JADX INFO: renamed from: qj.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6243f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f74428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f74429b;

    /* JADX INFO: renamed from: qj.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f74430a;

        static {
            int[] iArr = new int[Yi.a.b.c.EnumC0303c.values().length];
            try {
                iArr[Yi.a.b.c.EnumC0303c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Yi.a.b.c.EnumC0303c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f74430a = iArr;
        }
    }

    public C6243f(D module, H notFoundClasses) {
        l.g(module, "module");
        l.g(notFoundClasses, "notFoundClasses");
        this.f74428a = module;
        this.f74429b = notFoundClasses;
    }

    public final c a(Yi.a proto, p021aj.c nameResolver) {
        l.g(proto, "proto");
        l.g(nameResolver, "nameResolver");
        InterfaceC1072e interfaceC1072eC = C1087u.c(this.f74428a, F.a(nameResolver, proto.f26991c), this.f74429b);
        Map mapY = y.f36259a;
        if (proto.f26992d.size() != 0 && !wj.l.f(interfaceC1072eC)) {
            int i10 = h.f58874a;
            if (h.n(interfaceC1072eC, EnumC1073f.ANNOTATION_CLASS)) {
                Collection<InterfaceC1071d> collectionF = interfaceC1072eC.f();
                l.f(collectionF, "getConstructors(...)");
                InterfaceC1071d interfaceC1071d = (InterfaceC1071d) v.A0(collectionF);
                if (interfaceC1071d != null) {
                    List<n0> listG = interfaceC1071d.g();
                    l.f(listG, "getValueParameters(...)");
                    List<n0> list = listG;
                    int iN = G.n(p.A(list, 10));
                    if (iN < 16) {
                        iN = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
                    for (Object obj : list) {
                        linkedHashMap.put(((n0) obj).getName(), obj);
                    }
                    List<Yi.a.b> list2 = proto.f26992d;
                    l.f(list2, "getArgumentList(...)");
                    ArrayList arrayList = new ArrayList();
                    for (Yi.a.b bVar : list2) {
                        l.d(bVar);
                        n0 n0Var = (n0) linkedHashMap.get(F.b(nameResolver, bVar.f26999c));
                        Object pair = null;
                        if (n0Var != null) {
                            f fVarB = F.b(nameResolver, bVar.f26999c);
                            AbstractC6333z type = n0Var.getType();
                            l.f(type, "getType(...)");
                            Yi.a.b.c cVar = bVar.f27000d;
                            l.f(cVar, "getValue(...)");
                            g<?> gVarC = c(type, cVar, nameResolver);
                            pair = b(gVarC, type, cVar) ? gVarC : null;
                            if (pair == null) {
                                String message = "Unexpected argument value: actual type " + cVar.f27012c + " != expected type " + type;
                                l.g(message, "message");
                                pair = new k.a(message);
                            }
                            pair = new Pair(fVarB, pair);
                        }
                        if (pair != null) {
                            arrayList.add(pair);
                        }
                    }
                    mapY = p042bi.H.y(arrayList);
                }
            }
        }
        return new c(interfaceC1072eC.m(), mapY, b0.f3431a);
    }

    public final boolean b(g<?> gVar, AbstractC6333z abstractC6333z, Yi.a.b.c cVar) {
        Yi.a.b.c.EnumC0303c enumC0303c = cVar.f27012c;
        int i10 = enumC0303c == null ? -1 : a.f74430a[enumC0303c.ordinal()];
        if (i10 == 10) {
            InterfaceC1075h interfaceC1075hD = abstractC6333z.n0().d();
            InterfaceC1072e interfaceC1072e = interfaceC1075hD instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hD : null;
            if (interfaceC1072e == null) {
                return true;
            }
            f fVar = m.f1460e;
            return m.b(interfaceC1072e, s.a.f1509Q);
        }
        D d10 = this.f74428a;
        if (i10 != 13) {
            return l.c(gVar.a(d10), abstractC6333z);
        }
        if (gVar instanceof C5079b) {
            C5079b c5079b = (C5079b) gVar;
            if (((List) c5079b.f59905a).size() == cVar.l.size()) {
                AbstractC6333z abstractC6333zG = d10.j().g(abstractC6333z);
                if (abstractC6333zG == null) {
                    return false;
                }
                Iterable iterableR = o.r((Collection) c5079b.f59905a);
                if ((iterableR instanceof Collection) && ((Collection) iterableR).isEmpty()) {
                    return true;
                }
                Iterator<Integer> it = iterableR.iterator();
                while (((e) it).f76981c) {
                    int iA = ((p042bi.D) it).a();
                    g<?> gVar2 = (g) ((List) c5079b.f59905a).get(iA);
                    Yi.a.b.c cVar2 = cVar.l.get(iA);
                    l.f(cVar2, "getArrayElement(...)");
                    if (!b(gVar2, abstractC6333zG, cVar2)) {
                        return false;
                    }
                }
                return true;
            }
        }
        throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
    }

    public final g<?> c(AbstractC6333z abstractC6333z, Yi.a.b.c value, p021aj.c nameResolver) {
        l.g(value, "value");
        l.g(nameResolver, "nameResolver");
        boolean zBooleanValue = b.f29149N.c(value.f27021y).booleanValue();
        Yi.a.b.c.EnumC0303c enumC0303c = value.f27012c;
        switch (enumC0303c == null ? -1 : a.f74430a[enumC0303c.ordinal()]) {
            case 1:
                byte b10 = (byte) value.f27013d;
                return zBooleanValue ? new z(b10) : new d(b10);
            case 2:
                return new p190ij.e(Character.valueOf((char) value.f27013d));
            case 3:
                short s10 = (short) value.f27013d;
                return zBooleanValue ? new C(s10) : new w(s10);
            case 4:
                int i10 = (int) value.f27013d;
                return zBooleanValue ? new A(i10) : new p190ij.m(i10);
            case 5:
                long j10 = value.f27013d;
                return zBooleanValue ? new B(j10) : new u(j10);
            case 6:
                return new p190ij.l(value.f27014e);
            case 7:
                return new i(value.f27015f);
            case 8:
                return new C5080c(Boolean.valueOf(value.f27013d != 0));
            case 9:
                return new x(nameResolver.c(value.f27016g));
            case 10:
                return new t(F.a(nameResolver, value.f27017h), value.f27020x);
            case 11:
                return new j(F.a(nameResolver, value.f27017h), F.b(nameResolver, value.f27018j));
            case 12:
                Yi.a aVar = value.f27019k;
                l.f(aVar, "getAnnotation(...)");
                return new C5078a(a(aVar, nameResolver));
            case 13:
                List<Yi.a.b.c> list = value.l;
                l.f(list, "getArrayElementList(...)");
                List<Yi.a.b.c> list2 = list;
                ArrayList arrayList = new ArrayList(p.A(list2, 10));
                for (Yi.a.b.c cVar : list2) {
                    p426uj.H hE = this.f74428a.j().e();
                    l.d(cVar);
                    arrayList.add(c(hE, cVar, nameResolver));
                }
                return new p190ij.y(arrayList, abstractC6333z);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + value.f27012c + " (expected " + abstractC6333z + ')').toString());
        }
    }
}
