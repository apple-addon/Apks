package p503yi;

import Bi.s;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.U;
import Ei.V;
import Ei.W;
import Ei.b0;
import Ki.C;
import Ki.t;
import Ki.w;
import Ki.x;
import Ki.z;
import Ni.A;
import Ni.J;
import Pi.f;
import Wi.y;
import Yi.m;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import p021aj.e;
import p043bj.a;
import p087dj.b;
import p087dj.c;
import p151gj.g;
import p151gj.h;
import p151gj.j;
import p232kj.d;
import p388sj.p;
import p388sj.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f85771a;

    static {
        c cVar = new c("java.lang.Void");
        f85771a = new b(cVar.b(), cVar.f56897a.f());
    }

    public static AbstractC6937j.e a(InterfaceC1088v interfaceC1088v) {
        String strA = J.a(interfaceC1088v);
        if (strA == null) {
            if (interfaceC1088v instanceof V) {
                String strE = d.k(interfaceC1088v).getName().e();
                l.f(strE, "asString(...)");
                strA = A.a(strE);
            } else if (interfaceC1088v instanceof W) {
                String strE2 = d.k(interfaceC1088v).getName().e();
                l.f(strE2, "asString(...)");
                strA = A.b(strE2);
            } else {
                strA = interfaceC1088v.getName().e();
                l.f(strA, "asString(...)");
            }
        }
        return new AbstractC6937j.e(new cj.d.b(strA, y.a(interfaceC1088v, 1)));
    }

    public static AbstractC6939l b(U possiblyOverriddenProperty) {
        l.g(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        U uA = ((U) h.t(possiblyOverriddenProperty)).a();
        l.f(uA, "getOriginal(...)");
        if (uA instanceof u) {
            u uVar = (u) uA;
            ej.h.f<m, a.c> propertySignature = a.f36264d;
            l.f(propertySignature, "propertySignature");
            m mVar = uVar.f75780c0;
            a.c cVar = (a.c) e.a(mVar, propertySignature);
            if (cVar != null) {
                return new AbstractC6939l.c(uA, mVar, cVar, uVar.f75781d0, uVar.f75782e0);
            }
        } else if (uA instanceof f) {
            f fVar = (f) uA;
            b0 b0VarH = fVar.h();
            Ti.a aVar = b0VarH instanceof Ti.a ? (Ti.a) b0VarH : null;
            x xVarA = aVar != null ? aVar.a() : null;
            if (xVarA instanceof z) {
                return new AbstractC6939l.a(((z) xVarA).f11266a);
            }
            if (!(xVarA instanceof C)) {
                throw new h0("Incorrect resolution sequence for Java field " + uA + " (source = " + xVarA + ')');
            }
            Method method = ((C) xVarA).f11214a;
            Hi.V v9 = fVar.f6441Z;
            b0 b0VarH2 = v9 != null ? v9.h() : null;
            Ti.a aVar2 = b0VarH2 instanceof Ti.a ? (Ti.a) b0VarH2 : null;
            x xVarA2 = aVar2 != null ? aVar2.a() : null;
            C c10 = xVarA2 instanceof C ? (C) xVarA2 : null;
            return new AbstractC6939l.b(method, c10 != null ? c10.f11214a : null);
        }
        Hi.U getter = uA.getGetter();
        l.d(getter);
        AbstractC6937j.e eVarA = a(getter);
        W wE = uA.e();
        return new AbstractC6939l.d(eVarA, wE != null ? a(wE) : null);
    }

    public static AbstractC6937j c(InterfaceC1088v possiblySubstitutedFunction) {
        Method method;
        l.g(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC1088v interfaceC1088vA = ((InterfaceC1088v) h.t(possiblySubstitutedFunction)).a();
        l.f(interfaceC1088vA, "getOriginal(...)");
        if (!(interfaceC1088vA instanceof p388sj.b)) {
            if (interfaceC1088vA instanceof Pi.e) {
                b0 b0VarH = ((Pi.e) interfaceC1088vA).h();
                Ti.a aVar = b0VarH instanceof Ti.a ? (Ti.a) b0VarH : null;
                x xVarA = aVar != null ? aVar.a() : null;
                C c10 = xVarA instanceof C ? (C) xVarA : null;
                if (c10 != null && (method = c10.f11214a) != null) {
                    return new AbstractC6937j.c(method);
                }
                throw new h0("Incorrect resolution sequence for Java method " + interfaceC1088vA);
            }
            if (!(interfaceC1088vA instanceof Pi.b)) {
                if ((interfaceC1088vA.getName().equals(s.f1479c) && g.k(interfaceC1088vA)) || ((interfaceC1088vA.getName().equals(s.f1477a) && g.k(interfaceC1088vA)) || (l.c(interfaceC1088vA.getName(), Di.a.f2899e) && interfaceC1088vA.g().isEmpty()))) {
                    return a(interfaceC1088vA);
                }
                throw new h0("Unknown origin of " + interfaceC1088vA + " (" + interfaceC1088vA.getClass() + ')');
            }
            b0 b0VarH2 = ((Pi.b) interfaceC1088vA).h();
            Ti.a aVar2 = b0VarH2 instanceof Ti.a ? (Ti.a) b0VarH2 : null;
            x xVarA2 = aVar2 != null ? aVar2.a() : null;
            if (xVarA2 instanceof w) {
                return new AbstractC6937j.b(((w) xVarA2).f11264a);
            }
            if (xVarA2 instanceof t) {
                t tVar = (t) xVarA2;
                if (tVar.f11260a.isAnnotation()) {
                    return new AbstractC6937j.a(tVar.f11260a);
                }
            }
            throw new h0("Incorrect resolution sequence for Java constructor " + interfaceC1088vA + " (" + xVarA2 + ')');
        }
        p pVar = (p) interfaceC1088vA;
        p109ej.p pVarD0 = pVar.d0();
        if (pVarD0 instanceof Yi.h) {
            p109ej.f fVar = p065cj.h.f37361a;
            cj.d.b bVarC = p065cj.h.c((Yi.h) pVarD0, pVar.I(), pVar.G());
            if (bVarC != null) {
                return new AbstractC6937j.e(bVarC);
            }
        }
        if (pVarD0 instanceof Yi.c) {
            p109ej.f fVar2 = p065cj.h.f37361a;
            cj.d.b bVarA = p065cj.h.a((Yi.c) pVarD0, pVar.I(), pVar.G());
            if (bVarA != null) {
                InterfaceC1078k interfaceC1078kD = possiblySubstitutedFunction.d();
                l.f(interfaceC1078kD, "getContainingDeclaration(...)");
                if (j.b(interfaceC1078kD)) {
                    return new AbstractC6937j.e(bVarA);
                }
                InterfaceC1078k interfaceC1078kD2 = possiblySubstitutedFunction.d();
                l.f(interfaceC1078kD2, "getContainingDeclaration(...)");
                if (!j.d(interfaceC1078kD2)) {
                    return new AbstractC6937j.d(bVarA);
                }
                InterfaceC1077j interfaceC1077j = (InterfaceC1077j) possiblySubstitutedFunction;
                boolean zA0 = interfaceC1077j.a0();
                String name = bVarA.f37351a;
                String str = bVarA.f37352b;
                if (zA0) {
                    if (!l.c(name, "constructor-impl") || !Gj.w.x(str, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                } else {
                    if (!l.c(name, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                    InterfaceC1072e interfaceC1072eB0 = interfaceC1077j.b0();
                    l.f(interfaceC1072eB0, "getConstructedClass(...)");
                    b bVarF = d.f(interfaceC1072eB0);
                    l.d(bVarF);
                    String strB = p065cj.b.b(bVarF.b());
                    if (Gj.w.x(str, ")V", false)) {
                        String desc = Gj.A.W(str, "V") + strB;
                        l.g(name, "name");
                        l.g(desc, "desc");
                        bVarA = new cj.d.b(name, desc);
                    } else if (!Gj.w.x(str, strB, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarA).toString());
                    }
                }
                return new AbstractC6937j.e(bVarA);
            }
        }
        return a(interfaceC1088vA);
    }
}
