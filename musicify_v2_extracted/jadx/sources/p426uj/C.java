package p426uj;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.f0;
import Ei.g0;
import Hi.J;
import java.util.List;
import kotlin.jvm.internal.l;
import p232kj.d;
import p288nj.w;
import vj.g;
import wj.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {
    public static final o0 a(H lowerBound, H upperBound) {
        l.g(lowerBound, "lowerBound");
        l.g(upperBound, "upperBound");
        return lowerBound.equals(upperBound) ? lowerBound : new C6328u(lowerBound, upperBound);
    }

    public static final H b(W attributes, InterfaceC1072e descriptor, List<? extends d0> arguments) {
        l.g(attributes, "attributes");
        l.g(descriptor, "descriptor");
        l.g(arguments, "arguments");
        Y yI = descriptor.i();
        l.f(yI, "getTypeConstructor(...)");
        return c(attributes, yI, arguments, false, null);
    }

    public static final H c(W attributes, Y constructor, List<? extends d0> arguments, boolean z10, g kotlinTypeRefiner) {
        p288nj.l lVarA;
        J j10;
        l.g(attributes, "attributes");
        l.g(constructor, "constructor");
        l.g(arguments, "arguments");
        if (attributes.isEmpty() && arguments.isEmpty() && !z10 && constructor.d() != null) {
            InterfaceC1075h interfaceC1075hD = constructor.d();
            l.d(interfaceC1075hD);
            H hM = interfaceC1075hD.m();
            l.f(hM, "getDefaultType(...)");
            return hM;
        }
        InterfaceC1075h interfaceC1075hD2 = constructor.d();
        if (interfaceC1075hD2 instanceof g0) {
            lVarA = ((g0) interfaceC1075hD2).m().l();
        } else if (interfaceC1075hD2 instanceof InterfaceC1072e) {
            if (kotlinTypeRefiner == null) {
                kotlinTypeRefiner = d.i(d.j(interfaceC1075hD2));
            }
            if (arguments.isEmpty()) {
                InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1075hD2;
                l.g(interfaceC1072e, "<this>");
                l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                j10 = interfaceC1072e instanceof J ? (J) interfaceC1072e : null;
                if (j10 == null || (lVarA = j10.t(kotlinTypeRefiner)) == null) {
                    lVarA = interfaceC1072e.W();
                    l.f(lVarA, "getUnsubstitutedMemberScope(...)");
                }
            } else {
                InterfaceC1072e interfaceC1072e2 = (InterfaceC1072e) interfaceC1075hD2;
                g0 g0VarA = a0.f77035b.a(constructor, arguments);
                l.g(interfaceC1072e2, "<this>");
                l.g(kotlinTypeRefiner, "kotlinTypeRefiner");
                j10 = interfaceC1072e2 instanceof J ? (J) interfaceC1072e2 : null;
                if (j10 == null || (lVarA = j10.o(g0VarA, kotlinTypeRefiner)) == null) {
                    lVarA = interfaceC1072e2.K(g0VarA);
                    l.f(lVarA, "getMemberScope(...)");
                }
            }
        } else if (interfaceC1075hD2 instanceof f0) {
            lVarA = wj.l.a(h.SCOPE_FOR_ABBREVIATION_TYPE, true, ((f0) interfaceC1075hD2).getName().f56905a);
        } else {
            if (!(constructor instanceof C6332y)) {
                throw new IllegalStateException("Unsupported classifier: " + interfaceC1075hD2 + " for constructor: " + constructor);
            }
            lVarA = w.a.a("member scope for intersection type", ((C6332y) constructor).f77086b);
        }
        return e(attributes, constructor, arguments, z10, lVarA, new A(constructor, arguments, attributes, z10));
    }

    public static final H d(List arguments, p288nj.l memberScope, W attributes, Y constructor, boolean z10) {
        l.g(attributes, "attributes");
        l.g(constructor, "constructor");
        l.g(arguments, "arguments");
        l.g(memberScope, "memberScope");
        I i10 = new I(constructor, arguments, z10, memberScope, new B(arguments, memberScope, attributes, constructor, z10));
        return attributes.isEmpty() ? i10 : new J(i10, attributes);
    }

    public static final H e(W attributes, Y constructor, List<? extends d0> arguments, boolean z10, p288nj.l memberScope, p308oi.l<? super g, ? extends H> lVar) {
        l.g(attributes, "attributes");
        l.g(constructor, "constructor");
        l.g(arguments, "arguments");
        l.g(memberScope, "memberScope");
        I i10 = new I(constructor, arguments, z10, memberScope, lVar);
        return attributes.isEmpty() ? i10 : new J(i10, attributes);
    }
}
