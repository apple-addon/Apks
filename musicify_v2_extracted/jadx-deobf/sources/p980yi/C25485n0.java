package p980yi;

import bj.C10088a;
import dj.C18163b;
import dj.C18164c;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p084Di.C0878a;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1125V;
import p106Ei.InterfaceC1126W;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p168Hi.C1996U;
import p168Hi.C1997V;
import p231Ki.AbstractC3379x;
import p231Ki.C3348C;
import p231Ki.C3375t;
import p231Ki.C3378w;
import p231Ki.C3381z;
import p291Ni.C4002A;
import p291Ni.C4011J;
import p333Pi.C4669b;
import p333Pi.C4672e;
import p333Pi.C4673f;
import p416Ti.InterfaceC6494a;
import p476Wi.C7511y;
import p515Yi.C7998c;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p552aj.C8554e;
import p583cj.AbstractC10370d;
import p583cj.C10368b;
import p583cj.C10374h;
import p626ej.AbstractC18320h;
import p626ej.C18318f;
import p626ej.InterfaceC18328p;
import p659gj.C18788g;
import p659gj.C18789h;
import p659gj.C18791j;
import p738kj.C19955d;
import sj.C23230u;
import sj.InterfaceC23211b;
import sj.InterfaceC23225p;

/* JADX INFO: renamed from: yi.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25485n0 {

    /* JADX INFO: renamed from: a */
    public static final C18163b f87674a;

    static {
        C18164c c18164c = new C18164c("java.lang.Void");
        f87674a = new C18163b(c18164c.m24169b(), c18164c.f58406a.m24177f());
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC25476j.e m31616a(InterfaceC1168v interfaceC1168v) {
        String strM6087a = C4011J.m6087a(interfaceC1168v);
        if (strM6087a == null) {
            if (interfaceC1168v instanceof InterfaceC1125V) {
                String strM24185e = C19955d.m26457k(interfaceC1168v).getName().m24185e();
                C19981l.m26524f(strM24185e, "asString(...)");
                strM6087a = C4002A.m6084a(strM24185e);
            } else if (interfaceC1168v instanceof InterfaceC1126W) {
                String strM24185e2 = C19955d.m26457k(interfaceC1168v).getName().m24185e();
                C19981l.m26524f(strM24185e2, "asString(...)");
                strM6087a = C4002A.m6085b(strM24185e2);
            } else {
                strM6087a = interfaceC1168v.getName().m24185e();
                C19981l.m26524f(strM6087a, "asString(...)");
            }
        }
        return new AbstractC25476j.e(new AbstractC10370d.b(strM6087a, C7511y.m9961a(interfaceC1168v, 1)));
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC25480l m31617b(InterfaceC1124U possiblyOverriddenProperty) {
        C19981l.m26525g(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        InterfaceC1124U interfaceC1124UMo1846a = ((InterfaceC1124U) C18789h.m24944t(possiblyOverriddenProperty)).mo1846a();
        C19981l.m26524f(interfaceC1124UMo1846a, "getOriginal(...)");
        if (interfaceC1124UMo1846a instanceof C23230u) {
            C23230u c23230u = (C23230u) interfaceC1124UMo1846a;
            AbstractC18320h.f<C8008m, C10088a.c> propertySignature = C10088a.f36825d;
            C19981l.m26524f(propertySignature, "propertySignature");
            C8008m c8008m = c23230u.f77515c0;
            C10088a.c cVar = (C10088a.c) C8554e.m11045a(c8008m, propertySignature);
            if (cVar != null) {
                return new AbstractC25480l.c(interfaceC1124UMo1846a, c8008m, cVar, c23230u.f77516d0, c23230u.f77517e0);
            }
        } else if (interfaceC1124UMo1846a instanceof C4673f) {
            C4673f c4673f = (C4673f) interfaceC1124UMo1846a;
            InterfaceC1133b0 interfaceC1133b0Mo1225h = c4673f.mo1225h();
            InterfaceC6494a interfaceC6494a = interfaceC1133b0Mo1225h instanceof InterfaceC6494a ? (InterfaceC6494a) interfaceC1133b0Mo1225h : null;
            AbstractC3379x abstractC3379xMo4775a = interfaceC6494a != null ? interfaceC6494a.mo4775a() : null;
            if (abstractC3379xMo4775a instanceof C3381z) {
                return new AbstractC25480l.a(((C3381z) abstractC3379xMo4775a).f11392a);
            }
            if (!(abstractC3379xMo4775a instanceof C3348C)) {
                throw new C25473h0("Incorrect resolution sequence for Java field " + interfaceC1124UMo1846a + " (source = " + abstractC3379xMo4775a + ')');
            }
            Method method = ((C3348C) abstractC3379xMo4775a).f11340a;
            C1997V c1997v = c4673f.f6501Z;
            InterfaceC1133b0 interfaceC1133b0Mo1225h2 = c1997v != null ? c1997v.mo1225h() : null;
            InterfaceC6494a interfaceC6494a2 = interfaceC1133b0Mo1225h2 instanceof InterfaceC6494a ? (InterfaceC6494a) interfaceC1133b0Mo1225h2 : null;
            AbstractC3379x abstractC3379xMo4775a2 = interfaceC6494a2 != null ? interfaceC6494a2.mo4775a() : null;
            C3348C c3348c = abstractC3379xMo4775a2 instanceof C3348C ? (C3348C) abstractC3379xMo4775a2 : null;
            return new AbstractC25480l.b(method, c3348c != null ? c3348c.f11340a : null);
        }
        C1996U getter = interfaceC1124UMo1846a.getGetter();
        C19981l.m26522d(getter);
        AbstractC25476j.e eVarM31616a = m31616a(getter);
        InterfaceC1126W interfaceC1126WMo1848e = interfaceC1124UMo1846a.mo1848e();
        return new AbstractC25480l.d(eVarM31616a, interfaceC1126WMo1848e != null ? m31616a(interfaceC1126WMo1848e) : null);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC25476j m31618c(InterfaceC1168v possiblySubstitutedFunction) {
        Method method;
        C19981l.m26525g(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC1168v interfaceC1168vMo1846a = ((InterfaceC1168v) C18789h.m24944t(possiblySubstitutedFunction)).mo1846a();
        C19981l.m26524f(interfaceC1168vMo1846a, "getOriginal(...)");
        if (!(interfaceC1168vMo1846a instanceof InterfaceC23211b)) {
            if (interfaceC1168vMo1846a instanceof C4672e) {
                InterfaceC1133b0 interfaceC1133b0Mo1225h = ((C4672e) interfaceC1168vMo1846a).mo1225h();
                InterfaceC6494a interfaceC6494a = interfaceC1133b0Mo1225h instanceof InterfaceC6494a ? (InterfaceC6494a) interfaceC1133b0Mo1225h : null;
                AbstractC3379x abstractC3379xMo4775a = interfaceC6494a != null ? interfaceC6494a.mo4775a() : null;
                C3348C c3348c = abstractC3379xMo4775a instanceof C3348C ? (C3348C) abstractC3379xMo4775a : null;
                if (c3348c != null && (method = c3348c.f11340a) != null) {
                    return new AbstractC25476j.c(method);
                }
                throw new C25473h0("Incorrect resolution sequence for Java method " + interfaceC1168vMo1846a);
            }
            if (!(interfaceC1168vMo1846a instanceof C4669b)) {
                if ((interfaceC1168vMo1846a.getName().equals(C0428s.f1467c) && C18788g.m24924k(interfaceC1168vMo1846a)) || ((interfaceC1168vMo1846a.getName().equals(C0428s.f1465a) && C18788g.m24924k(interfaceC1168vMo1846a)) || (C19981l.m26521c(interfaceC1168vMo1846a.getName(), C0878a.f2901e) && interfaceC1168vMo1846a.mo1855g().isEmpty()))) {
                    return m31616a(interfaceC1168vMo1846a);
                }
                throw new C25473h0("Unknown origin of " + interfaceC1168vMo1846a + " (" + interfaceC1168vMo1846a.getClass() + ')');
            }
            InterfaceC1133b0 interfaceC1133b0Mo1225h2 = ((C4669b) interfaceC1168vMo1846a).mo1225h();
            InterfaceC6494a interfaceC6494a2 = interfaceC1133b0Mo1225h2 instanceof InterfaceC6494a ? (InterfaceC6494a) interfaceC1133b0Mo1225h2 : null;
            AbstractC3379x abstractC3379xMo4775a2 = interfaceC6494a2 != null ? interfaceC6494a2.mo4775a() : null;
            if (abstractC3379xMo4775a2 instanceof C3378w) {
                return new AbstractC25476j.b(((C3378w) abstractC3379xMo4775a2).f11390a);
            }
            if (abstractC3379xMo4775a2 instanceof C3375t) {
                C3375t c3375t = (C3375t) abstractC3379xMo4775a2;
                if (c3375t.f11386a.isAnnotation()) {
                    return new AbstractC25476j.a(c3375t.f11386a);
                }
            }
            throw new C25473h0("Incorrect resolution sequence for Java constructor " + interfaceC1168vMo1846a + " (" + abstractC3379xMo4775a2 + ')');
        }
        InterfaceC23225p interfaceC23225p = (InterfaceC23225p) interfaceC1168vMo1846a;
        InterfaceC18328p interfaceC18328pMo29510d0 = interfaceC23225p.mo29510d0();
        if (interfaceC18328pMo29510d0 instanceof C8003h) {
            C18318f c18318f = C10374h.f37944a;
            AbstractC10370d.b bVarM14863c = C10374h.m14863c((C8003h) interfaceC18328pMo29510d0, interfaceC23225p.mo29507I(), interfaceC23225p.mo29506G());
            if (bVarM14863c != null) {
                return new AbstractC25476j.e(bVarM14863c);
            }
        }
        if (interfaceC18328pMo29510d0 instanceof C7998c) {
            C18318f c18318f2 = C10374h.f37944a;
            AbstractC10370d.b bVarM14861a = C10374h.m14861a((C7998c) interfaceC18328pMo29510d0, interfaceC23225p.mo29507I(), interfaceC23225p.mo29506G());
            if (bVarM14861a != null) {
                InterfaceC1150k interfaceC1150kMo1223d = possiblySubstitutedFunction.mo1223d();
                C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
                if (C18791j.m24946b(interfaceC1150kMo1223d)) {
                    return new AbstractC25476j.e(bVarM14861a);
                }
                InterfaceC1150k interfaceC1150kMo1223d2 = possiblySubstitutedFunction.mo1223d();
                C19981l.m26524f(interfaceC1150kMo1223d2, "getContainingDeclaration(...)");
                if (!C18791j.m24948d(interfaceC1150kMo1223d2)) {
                    return new AbstractC25476j.d(bVarM14861a);
                }
                InterfaceC1148j interfaceC1148j = (InterfaceC1148j) possiblySubstitutedFunction;
                boolean zMo1877a0 = interfaceC1148j.mo1877a0();
                String name = bVarM14861a.f37934a;
                String str = bVarM14861a.f37935b;
                if (zMo1877a0) {
                    if (!C19981l.m26521c(name, "constructor-impl") || !C1732w.m2979x(str, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarM14861a).toString());
                    }
                } else {
                    if (!C19981l.m26521c(name, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarM14861a).toString());
                    }
                    InterfaceC1138e interfaceC1138eMo1878b0 = interfaceC1148j.mo1878b0();
                    C19981l.m26524f(interfaceC1138eMo1878b0, "getConstructedClass(...)");
                    C18163b c18163bM26452f = C19955d.m26452f(interfaceC1138eMo1878b0);
                    C19981l.m26522d(c18163bM26452f);
                    String strM14858b = C10368b.m14858b(c18163bM26452f.m24161b());
                    if (C1732w.m2979x(str, ")V", false)) {
                        String desc = C1708A.m2866W(str, "V") + strM14858b;
                        C19981l.m26525g(name, "name");
                        C19981l.m26525g(desc, "desc");
                        bVarM14861a = new AbstractC10370d.b(name, desc);
                    } else if (!C1732w.m2979x(str, strM14858b, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + bVarM14861a).toString());
                    }
                }
                return new AbstractC25476j.e(bVarM14861a);
            }
        }
        return m31616a(interfaceC1168vMo1846a);
    }
}
