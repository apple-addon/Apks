package p903uj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p168Hi.AbstractC1986J;
import p738kj.C19955d;
import p782nj.C20908w;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;
import p938wj.C24724l;
import p938wj.EnumC24720h;

/* JADX INFO: renamed from: uj.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23542C {
    /* JADX INFO: renamed from: a */
    public static final AbstractC23594o0 m29868a(AbstractC23547H lowerBound, AbstractC23547H upperBound) {
        C19981l.m26525g(lowerBound, "lowerBound");
        C19981l.m26525g(upperBound, "upperBound");
        return lowerBound.equals(upperBound) ? lowerBound : new C23602u(lowerBound, upperBound);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC23547H m29869b(C23561W attributes, InterfaceC1138e descriptor, List<? extends InterfaceC23572d0> arguments) {
        C19981l.m26525g(attributes, "attributes");
        C19981l.m26525g(descriptor, "descriptor");
        C19981l.m26525g(arguments, "arguments");
        InterfaceC23563Y interfaceC23563YMo1227i = descriptor.mo1227i();
        C19981l.m26524f(interfaceC23563YMo1227i, "getTypeConstructor(...)");
        return m29870c(attributes, interfaceC23563YMo1227i, arguments, false, null);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC23547H m29870c(C23561W attributes, InterfaceC23563Y constructor, List<? extends InterfaceC23572d0> arguments, boolean z10, AbstractC23843g kotlinTypeRefiner) {
        InterfaceC20897l interfaceC20897lM27465a;
        AbstractC1986J abstractC1986J;
        C19981l.m26525g(attributes, "attributes");
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z10 && constructor.mo1235d() != null) {
            InterfaceC1144h interfaceC1144hMo1235d = constructor.mo1235d();
            C19981l.m26522d(interfaceC1144hMo1235d);
            AbstractC23547H abstractC23547HMo1865m = interfaceC1144hMo1235d.mo1865m();
            C19981l.m26524f(abstractC23547HMo1865m, "getDefaultType(...)");
            return abstractC23547HMo1865m;
        }
        InterfaceC1144h interfaceC1144hMo1235d2 = constructor.mo1235d();
        if (interfaceC1144hMo1235d2 instanceof InterfaceC1143g0) {
            interfaceC20897lM27465a = ((InterfaceC1143g0) interfaceC1144hMo1235d2).mo1865m().mo8499l();
        } else if (interfaceC1144hMo1235d2 instanceof InterfaceC1138e) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = C19955d.m26455i(C19955d.m26456j(interfaceC1144hMo1235d2));
            }
            if (arguments.isEmpty()) {
                InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1144hMo1235d2;
                C19981l.m26525g(interfaceC1138e, "<this>");
                C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
                abstractC1986J = interfaceC1138e instanceof AbstractC1986J ? (AbstractC1986J) interfaceC1138e : null;
                if (abstractC1986J == null || (interfaceC20897lM27465a = abstractC1986J.mo1233t(kotlinTypeRefiner)) == null) {
                    interfaceC20897lM27465a = interfaceC1138e.mo1870W();
                    C19981l.m26524f(interfaceC20897lM27465a, "getUnsubstitutedMemberScope(...)");
                }
            } else {
                InterfaceC1138e interfaceC1138e2 = (InterfaceC1138e) interfaceC1144hMo1235d2;
                AbstractC23578g0 abstractC23578g0M29905a = AbstractC23566a0.f78791b.m29905a(constructor, arguments);
                C19981l.m26525g(interfaceC1138e2, "<this>");
                C19981l.m26525g(kotlinTypeRefiner, "kotlinTypeRefiner");
                abstractC1986J = interfaceC1138e2 instanceof AbstractC1986J ? (AbstractC1986J) interfaceC1138e2 : null;
                if (abstractC1986J == null || (interfaceC20897lM27465a = abstractC1986J.mo3287o(abstractC23578g0M29905a, kotlinTypeRefiner)) == null) {
                    interfaceC20897lM27465a = interfaceC1138e2.mo1868K(abstractC23578g0M29905a);
                    C19981l.m26524f(interfaceC20897lM27465a, "getMemberScope(...)");
                }
            }
        } else if (interfaceC1144hMo1235d2 instanceof InterfaceC1141f0) {
            interfaceC20897lM27465a = C24724l.m30714a(EnumC24720h.SCOPE_FOR_ABBREVIATION_TYPE, true, ((InterfaceC1141f0) interfaceC1144hMo1235d2).getName().f58414a);
        } else {
            if (!(constructor instanceof C23606y)) {
                throw new IllegalStateException("Unsupported classifier: " + interfaceC1144hMo1235d2 + " for constructor: " + constructor);
            }
            interfaceC20897lM27465a = C20908w.a.m27465a("member scope for intersection type", ((C23606y) constructor).f78842b);
        }
        return m29872e(attributes, constructor, arguments, z10, interfaceC20897lM27465a, new C23540A(constructor, arguments, attributes, z10));
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC23547H m29871d(List arguments, InterfaceC20897l memberScope, C23561W attributes, InterfaceC23563Y constructor, boolean z10) {
        C19981l.m26525g(attributes, "attributes");
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(arguments, "arguments");
        C19981l.m26525g(memberScope, "memberScope");
        C23548I c23548i = new C23548I(constructor, arguments, z10, memberScope, new C23541B(arguments, memberScope, attributes, constructor, z10));
        return attributes.isEmpty() ? c23548i : new C23549J(c23548i, attributes);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC23547H m29872e(C23561W attributes, InterfaceC23563Y constructor, List<? extends InterfaceC23572d0> arguments, boolean z10, InterfaceC20897l memberScope, InterfaceC21233l<? super AbstractC23843g, ? extends AbstractC23547H> interfaceC21233l) {
        C19981l.m26525g(attributes, "attributes");
        C19981l.m26525g(constructor, "constructor");
        C19981l.m26525g(arguments, "arguments");
        C19981l.m26525g(memberScope, "memberScope");
        C23548I c23548i = new C23548I(constructor, arguments, z10, memberScope, interfaceC21233l);
        return attributes.isEmpty() ? c23548i : new C23549J(c23548i, attributes);
    }
}
