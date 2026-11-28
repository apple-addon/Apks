package p903uj;

import bi.C10076o;
import bi.C10077p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p067D1.C0748c;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p127Fi.InterfaceC1436b;
import p127Fi.InterfaceC1441g;
import p649g1.C18623c;
import p782nj.InterfaceC20897l;
import p938wj.C24724l;
import p938wj.EnumC24723k;
import p981yj.C25501a;
import p981yj.C25502b;

/* JADX INFO: renamed from: uj.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23557S {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public static C23561W m29886b(AbstractC23594o0 abstractC23594o0, C23561W c23561w) {
        C23579h c23579hMo29893a;
        if (C18623c.m24757l(abstractC23594o0)) {
            return abstractC23594o0.mo25156U();
        }
        C23561W other = abstractC23594o0.mo25156U();
        c23561w.getClass();
        C19981l.m26525g(other, "other");
        if (c23561w.isEmpty() && other.isEmpty()) {
            return c23561w;
        }
        ArrayList arrayList = new ArrayList();
        Collection collectionValues = ((ConcurrentHashMap) C23561W.f78775b.f471a).values();
        C19981l.m26524f(collectionValues, "<get-values>(...)");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AbstractC23559U abstractC23559U = (AbstractC23559U) c23561w.f483a.get(iIntValue);
            AbstractC23559U abstractC23559U2 = (AbstractC23559U) other.f483a.get(iIntValue);
            if (abstractC23559U == null) {
                c23579hMo29893a = abstractC23559U2 != null ? abstractC23559U2.mo29893a(abstractC23559U) : null;
            } else {
                c23579hMo29893a = abstractC23559U.mo29893a(abstractC23559U2);
            }
            C0236h.m484e(arrayList, c23579hMo29893a);
        }
        return C23561W.a.m29897j(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m29887a(InterfaceC1441g interfaceC1441g, InterfaceC1441g interfaceC1441g2) {
        HashSet hashSet = new HashSet();
        Iterator<InterfaceC1436b> it = interfaceC1441g.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().mo2473c());
        }
        Iterator<InterfaceC1436b> it2 = interfaceC1441g2.iterator();
        while (it2.hasNext()) {
            hashSet.contains(it2.next().mo2473c());
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC23547H m29888c(C23558T c23558t, C23561W c23561w, boolean z10, int i10, boolean z11) {
        EnumC23596p0 enumC23596p0 = EnumC23596p0.INVARIANT;
        InterfaceC1141f0 interfaceC1141f0 = c23558t.f78772b;
        InterfaceC23572d0 interfaceC23572d0M29889d = m29889d(new C23576f0(interfaceC1141f0.mo1876s0(), enumC23596p0), c23558t, null, i10);
        AbstractC23607z type = interfaceC23572d0M29889d.getType();
        C19981l.m26524f(type, "getType(...)");
        AbstractC23547H abstractC23547HM29927a = C23582i0.m29927a(type);
        if (C18623c.m24757l(abstractC23547HM29927a)) {
            return abstractC23547HM29927a;
        }
        interfaceC23572d0M29889d.mo29883c();
        m29887a(abstractC23547HM29927a.getAnnotations(), C23581i.m29926a(c23561w));
        if (!C18623c.m24757l(abstractC23547HM29927a)) {
            abstractC23547HM29927a = C23582i0.m29930d(abstractC23547HM29927a, null, m29886b(abstractC23547HM29927a, c23561w), 1);
        }
        AbstractC23547H abstractC23547HM29951i = C23590m0.m29951i(abstractC23547HM29927a, z10);
        C19981l.m26524f(abstractC23547HM29951i, "let(...)");
        if (!z11) {
            return abstractC23547HM29951i;
        }
        InterfaceC23563Y interfaceC23563YMo1227i = interfaceC1141f0.mo1227i();
        C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
        return C23551L.m29880c(abstractC23547HM29951i, C23542C.m29871d(c23558t.f78773c, InterfaceC20897l.b.f67795b, c23561w, interfaceC23563YMo1227i, z10));
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC23572d0 m29889d(InterfaceC23572d0 interfaceC23572d0, C23558T c23558t, InterfaceC1143g0 interfaceC1143g0, int i10) {
        EnumC23596p0 enumC23596p0Mo1861B;
        AbstractC23607z c23599r;
        EnumC23596p0 enumC23596p0;
        EnumC23596p0 enumC23596p1;
        InterfaceC1141f0 typeAlias = c23558t.f78772b;
        if (i10 > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + typeAlias.getName());
        }
        if (interfaceC23572d0.mo29882b()) {
            C19981l.m26522d(interfaceC1143g0);
            return C23590m0.m29952j(interfaceC1143g0);
        }
        AbstractC23607z type = interfaceC23572d0.getType();
        C19981l.m26524f(type, "getType(...)");
        InterfaceC23563Y constructor = type.mo25157n0();
        C19981l.m26525g(constructor, "constructor");
        InterfaceC1144h interfaceC1144hMo1235d = constructor.mo1235d();
        InterfaceC23572d0 interfaceC23572d1 = interfaceC1144hMo1235d instanceof InterfaceC1143g0 ? c23558t.f78774d.get(interfaceC1144hMo1235d) : null;
        if (interfaceC23572d1 != null) {
            if (interfaceC23572d1.mo29882b()) {
                C19981l.m26522d(interfaceC1143g0);
                return C23590m0.m29952j(interfaceC1143g0);
            }
            AbstractC23594o0 abstractC23594o0Mo29958K0 = interfaceC23572d1.getType().mo29958K0();
            EnumC23596p0 enumC23596p0Mo29883c = interfaceC23572d1.mo29883c();
            C19981l.m26524f(enumC23596p0Mo29883c, "getProjectionKind(...)");
            EnumC23596p0 enumC23596p0Mo29883c2 = interfaceC23572d0.mo29883c();
            C19981l.m26524f(enumC23596p0Mo29883c2, "getProjectionKind(...)");
            if (enumC23596p0Mo29883c2 != enumC23596p0Mo29883c && enumC23596p0Mo29883c2 != (enumC23596p1 = EnumC23596p0.INVARIANT)) {
                if (enumC23596p0Mo29883c == enumC23596p1) {
                    enumC23596p0Mo29883c = enumC23596p0Mo29883c2;
                } else {
                    C19981l.m26525g(typeAlias, "typeAlias");
                }
            }
            if (interfaceC1143g0 == null || (enumC23596p0Mo1861B = interfaceC1143g0.mo1861B()) == null) {
                enumC23596p0Mo1861B = EnumC23596p0.INVARIANT;
            }
            if (enumC23596p0Mo1861B != enumC23596p0Mo29883c && enumC23596p0Mo1861B != (enumC23596p0 = EnumC23596p0.INVARIANT)) {
                if (enumC23596p0Mo29883c == enumC23596p0) {
                    enumC23596p0Mo29883c = enumC23596p0;
                } else {
                    C19981l.m26525g(typeAlias, "typeAlias");
                }
            }
            m29887a(type.getAnnotations(), abstractC23594o0Mo29958K0.getAnnotations());
            if (abstractC23594o0Mo29958K0 instanceof C23599r) {
                C23599r c23599r2 = (C23599r) abstractC23594o0Mo29958K0;
                C23561W newAttributes = m29886b(c23599r2, type.mo25156U());
                C19981l.m26525g(newAttributes, "newAttributes");
                c23599r = new C23599r(C0748c.m1372m(c23599r2.f78834c), newAttributes);
            } else {
                AbstractC23547H abstractC23547HM29951i = C23590m0.m29951i(C23582i0.m29927a(abstractC23594o0Mo29958K0), type.mo9719I0());
                C19981l.m26524f(abstractC23547HM29951i, "makeNullableIfNeeded(...)");
                C23561W c23561wMo25156U = type.mo25156U();
                if (!C18623c.m24757l(abstractC23547HM29951i)) {
                    abstractC23547HM29951i = C23582i0.m29930d(abstractC23547HM29951i, null, m29886b(abstractC23547HM29951i, c23561wMo25156U), 1);
                }
                c23599r = abstractC23547HM29951i;
            }
            return new C23576f0(c23599r, enumC23596p0Mo29883c);
        }
        AbstractC23594o0 abstractC23594o0Mo29958K1 = interfaceC23572d0.getType().mo29958K0();
        if (!C23600s.m29960a(abstractC23594o0Mo29958K1)) {
            AbstractC23547H abstractC23547HM29927a = C23582i0.m29927a(abstractC23594o0Mo29958K1);
            if (!C18623c.m24757l(abstractC23547HM29927a) && C23590m0.m29945c(abstractC23547HM29927a, C25502b.f87719a, null)) {
                InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23547HM29927a.mo25157n0();
                InterfaceC1144h interfaceC1144hMo1235d2 = interfaceC23563YMo25157n0.mo1235d();
                interfaceC23563YMo25157n0.getParameters().size();
                abstractC23547HM29927a.mo25158y().size();
                if (!(interfaceC1144hMo1235d2 instanceof InterfaceC1143g0)) {
                    int i11 = 0;
                    if (!(interfaceC1144hMo1235d2 instanceof InterfaceC1141f0)) {
                        AbstractC23547H abstractC23547HM29890e = m29890e(abstractC23547HM29927a, c23558t, i10);
                        C23586k0.m29935d(abstractC23547HM29890e);
                        for (Object obj : abstractC23547HM29890e.mo25158y()) {
                            int i12 = i11 + 1;
                            if (i11 < 0) {
                                C10076o.m14396z();
                                throw null;
                            }
                            InterfaceC23572d0 interfaceC23572d2 = (InterfaceC23572d0) obj;
                            if (!interfaceC23572d2.mo29882b()) {
                                AbstractC23607z type2 = interfaceC23572d2.getType();
                                C19981l.m26524f(type2, "getType(...)");
                                if (!C23590m0.m29945c(type2, C25501a.f87718a, null)) {
                                    abstractC23547HM29927a.mo25158y().get(i11);
                                    abstractC23547HM29927a.mo25157n0().getParameters().get(i11);
                                }
                            }
                            i11 = i12;
                        }
                        return new C23576f0(abstractC23547HM29890e, interfaceC23572d0.mo29883c());
                    }
                    InterfaceC1141f0 interfaceC1141f0 = (InterfaceC1141f0) interfaceC1144hMo1235d2;
                    if (c23558t.m29891a(interfaceC1141f0)) {
                        return new C23576f0(C24724l.m30716c(EnumC24723k.RECURSIVE_TYPE_ALIAS, interfaceC1141f0.getName().f58414a), EnumC23596p0.INVARIANT);
                    }
                    List<InterfaceC23572d0> listMo25158y = abstractC23547HM29927a.mo25158y();
                    ArrayList arrayList = new ArrayList(C10077p.m14397A(listMo25158y, 10));
                    for (Object obj2 : listMo25158y) {
                        int i13 = i11 + 1;
                        if (i11 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        arrayList.add(m29889d((InterfaceC23572d0) obj2, c23558t, interfaceC23563YMo25157n0.getParameters().get(i11), i10 + 1));
                        i11 = i13;
                    }
                    AbstractC23547H abstractC23547HM29888c = m29888c(C23558T.a.m29892a(c23558t, interfaceC1141f0, arrayList), abstractC23547HM29927a.mo25156U(), abstractC23547HM29927a.mo9719I0(), i10 + 1, false);
                    AbstractC23547H abstractC23547HM29890e2 = m29890e(abstractC23547HM29927a, c23558t, i10);
                    if (!C23600s.m29960a(abstractC23547HM29888c)) {
                        abstractC23547HM29888c = C23551L.m29880c(abstractC23547HM29888c, abstractC23547HM29890e2);
                    }
                    return new C23576f0(abstractC23547HM29888c, interfaceC23572d0.mo29883c());
                }
            }
        }
        return interfaceC23572d0;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC23547H m29890e(AbstractC23547H abstractC23547H, C23558T c23558t, int i10) {
        InterfaceC23563Y interfaceC23563YMo25157n0 = abstractC23547H.mo25157n0();
        List<InterfaceC23572d0> listMo25158y = abstractC23547H.mo25158y();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(listMo25158y, 10));
        int i11 = 0;
        for (Object obj : listMo25158y) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C10076o.m14396z();
                throw null;
            }
            InterfaceC23572d0 interfaceC23572d0 = (InterfaceC23572d0) obj;
            InterfaceC23572d0 interfaceC23572d0M29889d = m29889d(interfaceC23572d0, c23558t, interfaceC23563YMo25157n0.getParameters().get(i11), i10 + 1);
            if (!interfaceC23572d0M29889d.mo29882b()) {
                interfaceC23572d0M29889d = new C23576f0(C23590m0.m29950h(interfaceC23572d0M29889d.getType(), interfaceC23572d0.getType().mo9719I0()), interfaceC23572d0M29889d.mo29883c());
            }
            arrayList.add(interfaceC23572d0M29889d);
            i11 = i12;
        }
        return C23582i0.m29930d(abstractC23547H, arrayList, null, 2);
    }
}
