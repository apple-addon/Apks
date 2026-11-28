package p067D1;

import ai.C8535l;
import ai.C8537n;
import ai.C8541r;
import ai.EnumC8536m;
import bi.C10049A;
import bi.C10051C;
import bi.C10077p;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19971b;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p040Bi.AbstractC0422m;
import p104Eg.InterfaceC1098c;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1142g;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1146i;
import p127Fi.InterfaceC1441g;
import p149Gj.C1725p;
import p170I.InterfaceC2049E;
import p212K.EnumC2970O0;
import p293O.C4160I0;
import p293O.C4164K0;
import p293O.C4166L0;
import p293O.C4168M0;
import p293O.InterfaceC4172O0;
import p293O.InterfaceC4208e1;
import p315P0.C4569o;
import p354Qi.C4811a;
import p354Qi.C4812b;
import p354Qi.C4819i;
import p354Qi.C4820j;
import p371Re.InterfaceC5193Q;
import p435Ui.InterfaceC6846g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23594o0;
import p903uj.AbstractC23601t;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23554O;
import p903uj.C23576f0;
import p903uj.C23582i0;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.InterfaceC23840d;
import p939wk.AbstractC24748l;
import p939wk.C24762z;
import p985z1.AbstractC25684o;
import p985z1.C25672c;
import p985z1.C25674e;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: D1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0748c implements InterfaceC1098c, InterfaceC5193Q {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m1362c(InterfaceC4208e1 interfaceC4208e1, float f10, InterfaceC2049E interfaceC2049E, AbstractC18775c abstractC18775c) {
        C4160I0 c4160i0;
        C19961C c19961c;
        if (abstractC18775c instanceof C4160I0) {
            c4160i0 = (C4160I0) abstractC18775c;
            int i10 = c4160i0.f13938c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4160i0.f13938c = i10 - Integer.MIN_VALUE;
            } else {
                c4160i0 = new C4160I0(abstractC18775c);
            }
        } else {
            c4160i0 = new C4160I0(abstractC18775c);
        }
        Object obj = c4160i0.f13937b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4160i0.f13938c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C19961C c19961c2 = new C19961C();
            InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> c4164k0 = new C4164K0(f10, interfaceC2049E, c19961c2, null);
            c4160i0.f13936a = c19961c2;
            c4160i0.f13938c = 1;
            if (interfaceC4208e1.mo4863a(EnumC2970O0.Default, c4164k0, c4160i0) == obj2) {
                return obj2;
            }
            c19961c = c19961c2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19961c = c4160i0.f13936a;
            C8541r.m11034b(obj);
        }
        return new Float(c19961c.f64584a);
    }

    /* JADX INFO: renamed from: d */
    public static final C23576f0 m1363d(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        return new C23576f0(abstractC23607z);
    }

    /* JADX INFO: renamed from: e */
    public static C4819i m1364e(C4819i c4819i, InterfaceC1142g interfaceC1142g, InterfaceC6846g interfaceC6846g, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC6846g = null;
        }
        C19981l.m26525g(c4819i, "<this>");
        return new C4819i(c4819i.f16106a, interfaceC6846g != null ? new C4820j(c4819i, interfaceC1142g, interfaceC6846g, 0) : c4819i.f16107b, C8535l.m11030a(EnumC8536m.NONE, new C4811a(c4819i, interfaceC1142g)));
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m1365f(AbstractC23607z abstractC23607z, InterfaceC23563Y interfaceC23563Y, Set set) {
        boolean zM1365f;
        if (C19981l.m26521c(abstractC23607z.mo25157n0(), interfaceC23563Y)) {
            return true;
        }
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        InterfaceC1146i interfaceC1146i = interfaceC1144hMo1235d instanceof InterfaceC1146i ? (InterfaceC1146i) interfaceC1144hMo1235d : null;
        List<InterfaceC1143g0> listMo1230n = interfaceC1146i != null ? interfaceC1146i.mo1230n() : null;
        Iterable iterableM14437T0 = C10083v.m14437T0(abstractC23607z.mo25158y());
        if (!(iterableM14437T0 instanceof Collection) || !((Collection) iterableM14437T0).isEmpty()) {
            Iterator it = iterableM14437T0.iterator();
            do {
                C10051C c10051c = (C10051C) it;
                if (c10051c.f36773a.hasNext()) {
                    C10049A c10049a = (C10049A) c10051c.next();
                    int i10 = c10049a.f36769a;
                    InterfaceC23572d0 interfaceC23572d0 = (InterfaceC23572d0) c10049a.f36770b;
                    InterfaceC1143g0 interfaceC1143g0 = listMo1230n != null ? (InterfaceC1143g0) C10083v.m14449e0(i10, listMo1230n) : null;
                    if ((interfaceC1143g0 == null || set == null || !set.contains(interfaceC1143g0)) && !interfaceC23572d0.mo29882b()) {
                        AbstractC23607z type = interfaceC23572d0.getType();
                        C19981l.m26524f(type, "getType(...)");
                        zM1365f = m1365f(type, interfaceC23563Y, set);
                    } else {
                        zM1365f = false;
                    }
                }
            } while (!zM1365f);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static final C4819i m1366g(C4819i c4819i, InterfaceC1441g additionalAnnotations) {
        C19981l.m26525g(c4819i, "<this>");
        C19981l.m26525g(additionalAnnotations, "additionalAnnotations");
        if (additionalAnnotations.isEmpty()) {
            return c4819i;
        }
        return new C4819i(c4819i.f16106a, c4819i.f16107b, C8535l.m11030a(EnumC8536m.NONE, new C4812b(c4819i, additionalAnnotations)));
    }

    /* JADX INFO: renamed from: h */
    public static final C23576f0 m1367h(AbstractC23607z type, EnumC23596p0 projectionKind, InterfaceC1143g0 interfaceC1143g0) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(projectionKind, "projectionKind");
        if ((interfaceC1143g0 != null ? interfaceC1143g0.mo1861B() : null) == projectionKind) {
            projectionKind = EnumC23596p0.INVARIANT;
        }
        return new C23576f0(type, projectionKind);
    }

    /* JADX INFO: renamed from: i */
    public static final void m1368i(AbstractC24748l abstractC24748l, C24762z c24762z) throws IOException {
        try {
            IOException iOException = null;
            for (C24762z c24762z2 : abstractC24748l.mo10953d(c24762z)) {
                try {
                    if (abstractC24748l.m30829e(c24762z2).f84272b) {
                        m1368i(abstractC24748l, c24762z2);
                    }
                    abstractC24748l.mo10952a(c24762z2);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1369j(Class clazz, Method method) {
        C19981l.m26525g(clazz, "clazz");
        return method.getReturnType().equals(clazz);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1370k(Method method, InterfaceC23815d clazz) {
        C19981l.m26525g(clazz, "clazz");
        return m1369j(C20883a.m27451h(clazz), method);
    }

    /* JADX INFO: renamed from: l */
    public static final void m1371l(AbstractC23607z abstractC23607z, AbstractC23547H abstractC23547H, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        if (interfaceC1144hMo1235d instanceof InterfaceC1143g0) {
            if (!C19981l.m26521c(abstractC23607z.mo25157n0(), abstractC23547H.mo25157n0())) {
                linkedHashSet.add(interfaceC1144hMo1235d);
                return;
            }
            for (AbstractC23607z abstractC23607z2 : ((InterfaceC1143g0) interfaceC1144hMo1235d).getUpperBounds()) {
                C19981l.m26522d(abstractC23607z2);
                m1371l(abstractC23607z2, abstractC23547H, linkedHashSet, set);
            }
            return;
        }
        InterfaceC1144h interfaceC1144hMo1235d2 = abstractC23607z.mo25157n0().mo1235d();
        InterfaceC1146i interfaceC1146i = interfaceC1144hMo1235d2 instanceof InterfaceC1146i ? (InterfaceC1146i) interfaceC1144hMo1235d2 : null;
        List<InterfaceC1143g0> listMo1230n = interfaceC1146i != null ? interfaceC1146i.mo1230n() : null;
        int i10 = 0;
        for (InterfaceC23572d0 interfaceC23572d0 : abstractC23607z.mo25158y()) {
            int i11 = i10 + 1;
            InterfaceC1143g0 interfaceC1143g0 = listMo1230n != null ? (InterfaceC1143g0) C10083v.m14449e0(i10, listMo1230n) : null;
            if ((interfaceC1143g0 == null || set == null || !set.contains(interfaceC1143g0)) && !interfaceC23572d0.mo29882b() && !C10083v.m14436T(linkedHashSet, interfaceC23572d0.getType().mo25157n0().mo1235d()) && !C19981l.m26521c(interfaceC23572d0.getType().mo25157n0(), abstractC23547H.mo25157n0())) {
                AbstractC23607z type = interfaceC23572d0.getType();
                C19981l.m26524f(type, "getType(...)");
                m1371l(type, abstractC23547H, linkedHashSet, set);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC0422m m1372m(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        AbstractC0422m abstractC0422mMo3338j = abstractC23607z.mo25157n0().mo3338j();
        C19981l.m26524f(abstractC0422mMo3338j, "getBuiltIns(...)");
        return abstractC0422mMo3338j;
    }

    /* JADX INFO: renamed from: n */
    public static final AbstractC23607z m1373n(InterfaceC1143g0 interfaceC1143g0) {
        Object obj;
        List<AbstractC23607z> upperBounds = interfaceC1143g0.getUpperBounds();
        C19981l.m26524f(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<AbstractC23607z> upperBounds2 = interfaceC1143g0.getUpperBounds();
        C19981l.m26524f(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC1144h interfaceC1144hMo1235d = ((AbstractC23607z) next).mo25157n0().mo1235d();
            InterfaceC1138e interfaceC1138e = interfaceC1144hMo1235d instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo1235d : null;
            if (interfaceC1138e != null && interfaceC1138e.getKind() != EnumC1140f.INTERFACE && interfaceC1138e.getKind() != EnumC1140f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        AbstractC23607z abstractC23607z = (AbstractC23607z) obj;
        if (abstractC23607z != null) {
            return abstractC23607z;
        }
        List<AbstractC23607z> upperBounds3 = interfaceC1143g0.getUpperBounds();
        C19981l.m26524f(upperBounds3, "getUpperBounds(...)");
        Object objM14446b0 = C10083v.m14446b0(upperBounds3);
        C19981l.m26524f(objM14446b0, "first(...)");
        return (AbstractC23607z) objM14446b0;
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m1374o(C25672c c25672c) {
        int length = c25672c.f88265b.length();
        List<C25672c.d<? extends C25672c.a>> list = c25672c.f88264a;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                C25672c.d<? extends C25672c.a> dVar = list.get(i10);
                if ((dVar.f88275a instanceof AbstractC25684o) && C25674e.m32028b(0, length, dVar.f88276b, dVar.f88277c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m1375p(InterfaceC1143g0 typeParameter, InterfaceC23563Y interfaceC23563Y, Set set) {
        C19981l.m26525g(typeParameter, "typeParameter");
        List<AbstractC23607z> upperBounds = typeParameter.getUpperBounds();
        C19981l.m26524f(upperBounds, "getUpperBounds(...)");
        List<AbstractC23607z> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC23607z abstractC23607z : list) {
            C19981l.m26522d(abstractC23607z);
            if (m1365f(abstractC23607z, typeParameter.mo1865m().mo25157n0(), set) && (interfaceC23563Y == null || C19981l.m26521c(abstractC23607z.mo25157n0(), interfaceC23563Y))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ boolean m1376q(InterfaceC1143g0 interfaceC1143g0, InterfaceC23563Y interfaceC23563Y, int i10) {
        if ((i10 & 2) != 0) {
            interfaceC23563Y = null;
        }
        return m1375p(interfaceC1143g0, interfaceC23563Y, null);
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m1377r(AbstractC23607z abstractC23607z, AbstractC23607z superType) {
        C19981l.m26525g(superType, "superType");
        return InterfaceC23840d.f79668a.m30247d(abstractC23607z, superType);
    }

    /* JADX INFO: renamed from: s */
    public static final C19971b m1378s(Object[] array) {
        C19981l.m26525g(array, "array");
        return new C19971b(array);
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC23594o0 m1379t(AbstractC23607z abstractC23607z) {
        C19981l.m26525g(abstractC23607z, "<this>");
        AbstractC23594o0 abstractC23594o0M29949g = C23590m0.m29949g(abstractC23607z, true);
        C19981l.m26524f(abstractC23594o0M29949g, "makeNullable(...)");
        return abstractC23594o0M29949g;
    }

    /* JADX INFO: renamed from: u */
    public static final AbstractC23607z m1380u(AbstractC23607z abstractC23607z, InterfaceC1441g interfaceC1441g) {
        return (abstractC23607z.getAnnotations().isEmpty() && interfaceC1441g.isEmpty()) ? abstractC23607z : abstractC23607z.mo29958K0().mo8495N0(C1725p.m2948h(abstractC23607z.mo25156U(), interfaceC1441g));
    }

    /* JADX INFO: renamed from: v */
    public static final AbstractC23594o0 m1381v(AbstractC23607z abstractC23607z) {
        AbstractC23594o0 abstractC23594o0M29930d;
        C19981l.m26525g(abstractC23607z, "<this>");
        AbstractC23594o0 abstractC23594o0Mo29958K0 = abstractC23607z.mo29958K0();
        if (abstractC23594o0Mo29958K0 instanceof AbstractC23601t) {
            AbstractC23601t abstractC23601t = (AbstractC23601t) abstractC23594o0Mo29958K0;
            AbstractC23547H abstractC23547HM29930d = abstractC23601t.f78833b;
            if (!abstractC23547HM29930d.mo25157n0().getParameters().isEmpty() && abstractC23547HM29930d.mo25157n0().mo1235d() != null) {
                List<InterfaceC1143g0> parameters = abstractC23547HM29930d.mo25157n0().getParameters();
                C19981l.m26524f(parameters, "getParameters(...)");
                List<InterfaceC1143g0> list = parameters;
                ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C23554O((InterfaceC1143g0) it.next()));
                }
                abstractC23547HM29930d = C23582i0.m29930d(abstractC23547HM29930d, arrayList, null, 2);
            }
            AbstractC23547H abstractC23547HM29930d2 = abstractC23601t.f78834c;
            if (!abstractC23547HM29930d2.mo25157n0().getParameters().isEmpty() && abstractC23547HM29930d2.mo25157n0().mo1235d() != null) {
                List<InterfaceC1143g0> parameters2 = abstractC23547HM29930d2.mo25157n0().getParameters();
                C19981l.m26524f(parameters2, "getParameters(...)");
                List<InterfaceC1143g0> list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C23554O((InterfaceC1143g0) it2.next()));
                }
                abstractC23547HM29930d2 = C23582i0.m29930d(abstractC23547HM29930d2, arrayList2, null, 2);
            }
            abstractC23594o0M29930d = C23542C.m29868a(abstractC23547HM29930d, abstractC23547HM29930d2);
        } else {
            if (!(abstractC23594o0Mo29958K0 instanceof AbstractC23547H)) {
                throw new C8537n();
            }
            AbstractC23547H abstractC23547H = (AbstractC23547H) abstractC23594o0Mo29958K0;
            boolean zIsEmpty = abstractC23547H.mo25157n0().getParameters().isEmpty();
            abstractC23594o0M29930d = abstractC23547H;
            if (!zIsEmpty) {
                InterfaceC1144h interfaceC1144hMo1235d = abstractC23547H.mo25157n0().mo1235d();
                abstractC23594o0M29930d = abstractC23547H;
                if (interfaceC1144hMo1235d != null) {
                    List<InterfaceC1143g0> parameters3 = abstractC23547H.mo25157n0().getParameters();
                    C19981l.m26524f(parameters3, "getParameters(...)");
                    List<InterfaceC1143g0> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(C10077p.m14397A(list3, 10));
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new C23554O((InterfaceC1143g0) it3.next()));
                    }
                    abstractC23594o0M29930d = C23582i0.m29930d(abstractC23547H, arrayList3, null, 2);
                }
            }
        }
        return C4569o.m6872m(abstractC23594o0M29930d, abstractC23594o0Mo29958K0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public static final Object m1382w(InterfaceC4208e1 interfaceC4208e1, float f10, AbstractC18775c abstractC18775c) {
        C4166L0 c4166l0;
        C19961C c19961c;
        if (abstractC18775c instanceof C4166L0) {
            c4166l0 = (C4166L0) abstractC18775c;
            int i10 = c4166l0.f13968c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4166l0.f13968c = i10 - Integer.MIN_VALUE;
            } else {
                c4166l0 = new C4166L0(abstractC18775c);
            }
        } else {
            c4166l0 = new C4166L0(abstractC18775c);
        }
        Object obj = c4166l0.f13967b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c4166l0.f13968c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            C19961C c19961c2 = new C19961C();
            InterfaceC21237p<? super InterfaceC4172O0, ? super Continuation<? super Unit>, ? extends Object> c4168m0 = new C4168M0(c19961c2, f10, null);
            c4166l0.f13966a = c19961c2;
            c4166l0.f13968c = 1;
            if (interfaceC4208e1.mo4863a(EnumC2970O0.Default, c4168m0, c4166l0) == obj2) {
                return obj2;
            }
            c19961c = c19961c2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19961c = c4166l0.f13966a;
            C8541r.m11034b(obj);
        }
        return new Float(c19961c.f64584a);
    }

    /* JADX INFO: renamed from: x */
    public static final boolean m1383x(String errorMessage, InterfaceC21222a interfaceC21222a) {
        C19981l.m26525g(errorMessage, "errorMessage");
        try {
            return ((Boolean) interfaceC21222a.invoke()).booleanValue();
        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: y */
    public static int m1384y(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: z */
    public static int m1385z(int i10) {
        int[] iArr = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Long.valueOf(((InterfaceC17012L4) C16991I4.f54898b.get()).mo20887A());
    }

    @Override // p104Eg.InterfaceC1098c
    /* JADX INFO: renamed from: b */
    public StackTraceElement[] mo1386b(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
        System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
        return stackTraceElementArr2;
    }
}
