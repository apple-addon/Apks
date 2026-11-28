package p1002zj;

import ai.C8537n;
import bi.C10077p;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p067D1.C0748c;
import p106Ei.InterfaceC1143g0;
import p234L0.C3408a;
import p315P0.C4569o;
import p680hj.InterfaceC18965b;
import p738kj.C19955d;
import p903uj.AbstractC23547H;
import p903uj.AbstractC23607z;
import p903uj.C23542C;
import p903uj.C23576f0;
import p903uj.C23582i0;
import p903uj.C23586k0;
import p903uj.C23590m0;
import p903uj.EnumC23596p0;
import p903uj.InterfaceC23563Y;
import p903uj.InterfaceC23572d0;
import p918vj.C23851o;
import p918vj.InterfaceC23840d;

/* JADX INFO: renamed from: zj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25946c {

    /* JADX INFO: renamed from: zj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f89535a;

        static {
            int[] iArr = new int[EnumC23596p0.values().length];
            try {
                iArr[EnumC23596p0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23596p0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23596p0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f89535a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C25944a<AbstractC23607z> m32306a(AbstractC23607z type) {
        C25948e c25948e;
        EnumC23596p0 enumC23596p0M29933b;
        C25948e c25948e2;
        C19981l.m26525g(type, "type");
        if (C3408a.m5309n(type)) {
            C25944a<AbstractC23607z> c25944aM32306a = m32306a(C3408a.m5313r(type));
            C25944a<AbstractC23607z> c25944aM32306a2 = m32306a(C3408a.m5319x(type));
            return new C25944a<>(C4569o.m6872m(C23542C.m29868a(C3408a.m5313r(c25944aM32306a.f89532a), C3408a.m5319x(c25944aM32306a2.f89532a)), type), C4569o.m6872m(C23542C.m29868a(C3408a.m5313r(c25944aM32306a.f89533b), C3408a.m5319x(c25944aM32306a2.f89533b)), type));
        }
        InterfaceC23563Y interfaceC23563YMo25157n0 = type.mo25157n0();
        if (type.mo25157n0() instanceof InterfaceC18965b) {
            C19981l.m26523e(interfaceC23563YMo25157n0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            InterfaceC23572d0 interfaceC23572d0Mo25159c = ((InterfaceC18965b) interfaceC23563YMo25157n0).mo25159c();
            AbstractC23607z type2 = interfaceC23572d0Mo25159c.getType();
            C19981l.m26524f(type2, "getType(...)");
            AbstractC23607z abstractC23607zM29950h = C23590m0.m29950h(type2, type.mo9719I0());
            C19981l.m26524f(abstractC23607zM29950h, "makeNullableIfNeeded(...)");
            int i10 = a.f89535a[interfaceC23572d0Mo25159c.mo29883c().ordinal()];
            if (i10 == 2) {
                return new C25944a<>(abstractC23607zM29950h, C0748c.m1372m(type).m784p());
            }
            if (i10 == 3) {
                AbstractC23607z abstractC23607zM29950h2 = C23590m0.m29950h(C0748c.m1372m(type).m783o(), type.mo9719I0());
                C19981l.m26524f(abstractC23607zM29950h2, "makeNullableIfNeeded(...)");
                return new C25944a<>(abstractC23607zM29950h2, abstractC23607zM29950h);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + interfaceC23572d0Mo25159c);
        }
        if (type.mo25158y().isEmpty() || type.mo25158y().size() != interfaceC23563YMo25157n0.getParameters().size()) {
            return new C25944a<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<InterfaceC23572d0> listMo25158y = type.mo25158y();
        List<InterfaceC1143g0> parameters = interfaceC23563YMo25157n0.getParameters();
        C19981l.m26524f(parameters, "getParameters(...)");
        Iterator it = C10083v.m14439U0(listMo25158y, parameters).iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z10 = false;
                            break;
                        }
                        c25948e = (C25948e) it2.next();
                        c25948e.getClass();
                    } while (InterfaceC23840d.f79668a.m30247d(c25948e.f89537b, c25948e.f89538c));
                } else {
                    z10 = false;
                    break;
                }
                return new C25944a<>(z10 ? C0748c.m1372m(type).m783o() : m32307b(type, arrayList), m32307b(type, arrayList2));
            }
            Pair pair = (Pair) it.next();
            InterfaceC23572d0 interfaceC23572d0 = (InterfaceC23572d0) pair.component1();
            InterfaceC1143g0 interfaceC1143g0 = (InterfaceC1143g0) pair.component2();
            C19981l.m26522d(interfaceC1143g0);
            EnumC23596p0 enumC23596p0Mo1861B = interfaceC1143g0.mo1861B();
            if (enumC23596p0Mo1861B == null) {
                C23586k0.m29932a(35);
                throw null;
            }
            if (interfaceC23572d0 == null) {
                C23586k0.m29932a(36);
                throw null;
            }
            C23586k0 c23586k0 = C23586k0.f78817b;
            if (interfaceC23572d0.mo29882b()) {
                enumC23596p0M29933b = EnumC23596p0.OUT_VARIANCE;
                if (enumC23596p0M29933b == null) {
                    C23586k0.m29932a(37);
                    throw null;
                }
            } else {
                enumC23596p0M29933b = C23586k0.m29933b(enumC23596p0Mo1861B, interfaceC23572d0.mo29883c());
            }
            int i11 = a.f89535a[enumC23596p0M29933b.ordinal()];
            if (i11 == 1) {
                AbstractC23607z type3 = interfaceC23572d0.getType();
                C19981l.m26524f(type3, "getType(...)");
                AbstractC23607z type4 = interfaceC23572d0.getType();
                C19981l.m26524f(type4, "getType(...)");
                c25948e2 = new C25948e(interfaceC1143g0, type3, type4);
            } else if (i11 == 2) {
                AbstractC23607z type5 = interfaceC23572d0.getType();
                C19981l.m26524f(type5, "getType(...)");
                AbstractC23547H abstractC23547HM784p = C19955d.m26451e(interfaceC1143g0).m784p();
                C19981l.m26524f(abstractC23547HM784p, "getNullableAnyType(...)");
                c25948e2 = new C25948e(interfaceC1143g0, type5, abstractC23547HM784p);
            } else {
                if (i11 != 3) {
                    throw new C8537n();
                }
                AbstractC23547H abstractC23547HM783o = C19955d.m26451e(interfaceC1143g0).m783o();
                AbstractC23607z type6 = interfaceC23572d0.getType();
                C19981l.m26524f(type6, "getType(...)");
                c25948e2 = new C25948e(interfaceC1143g0, abstractC23547HM783o, type6);
            }
            if (interfaceC23572d0.mo29882b()) {
                arrayList.add(c25948e2);
                arrayList2.add(c25948e2);
            } else {
                C25944a<AbstractC23607z> c25944aM32306a3 = m32306a(c25948e2.f89537b);
                AbstractC23607z abstractC23607z = c25944aM32306a3.f89532a;
                AbstractC23607z abstractC23607z2 = c25944aM32306a3.f89533b;
                C25944a<AbstractC23607z> c25944aM32306a4 = m32306a(c25948e2.f89538c);
                AbstractC23607z abstractC23607z3 = c25944aM32306a4.f89532a;
                AbstractC23607z abstractC23607z4 = c25944aM32306a4.f89533b;
                InterfaceC1143g0 interfaceC1143g1 = c25948e2.f89536a;
                C25948e c25948e3 = new C25948e(interfaceC1143g1, abstractC23607z2, abstractC23607z3);
                C25948e c25948e4 = new C25948e(interfaceC1143g1, abstractC23607z, abstractC23607z4);
                arrayList.add(c25948e3);
                arrayList2.add(c25948e4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX INFO: renamed from: b */
    public static final AbstractC23607z m32307b(AbstractC23607z abstractC23607z, ArrayList arrayList) {
        C23576f0 c23576f0;
        abstractC23607z.mo25158y().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C25948e c25948e = (C25948e) it.next();
            c25948e.getClass();
            C23851o c23851o = InterfaceC23840d.f79668a;
            AbstractC23607z abstractC23607z2 = c25948e.f89537b;
            AbstractC23607z abstractC23607z3 = c25948e.f89538c;
            c23851o.m30247d(abstractC23607z2, abstractC23607z3);
            if (C19981l.m26521c(abstractC23607z2, abstractC23607z3)) {
                c23576f0 = new C23576f0(abstractC23607z2);
            } else {
                InterfaceC1143g0 interfaceC1143g0 = c25948e.f89536a;
                EnumC23596p0 enumC23596p0Mo1861B = interfaceC1143g0.mo1861B();
                EnumC23596p0 enumC23596p0 = EnumC23596p0.IN_VARIANCE;
                if (enumC23596p0Mo1861B == enumC23596p0) {
                    c23576f0 = new C23576f0(abstractC23607z2);
                } else if (AbstractC0422m.m759F(abstractC23607z2) && interfaceC1143g0.mo1861B() != enumC23596p0) {
                    EnumC23596p0 enumC23596p1 = EnumC23596p0.OUT_VARIANCE;
                    if (enumC23596p1 == interfaceC1143g0.mo1861B()) {
                        enumC23596p1 = EnumC23596p0.INVARIANT;
                    }
                    c23576f0 = new C23576f0(abstractC23607z3, enumC23596p1);
                } else {
                    if (abstractC23607z3 == null) {
                        AbstractC0422m.m765a(140);
                        throw null;
                    }
                    if (AbstractC0422m.m769y(abstractC23607z3) && abstractC23607z3.mo9719I0()) {
                        if (enumC23596p0 == interfaceC1143g0.mo1861B()) {
                            enumC23596p0 = EnumC23596p0.INVARIANT;
                        }
                        c23576f0 = new C23576f0(abstractC23607z2, enumC23596p0);
                    } else {
                        EnumC23596p0 enumC23596p2 = EnumC23596p0.OUT_VARIANCE;
                        if (enumC23596p2 == interfaceC1143g0.mo1861B()) {
                            enumC23596p2 = EnumC23596p0.INVARIANT;
                        }
                        c23576f0 = new C23576f0(abstractC23607z3, enumC23596p2);
                    }
                }
            }
            arrayList2.add(c23576f0);
        }
        return C23582i0.m29929c(abstractC23607z, arrayList2, null, 6);
    }
}
