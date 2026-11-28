package p980yi;

import ai.C8537n;
import bj.C10088a;
import dj.C18163b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p1001zi.AbstractC25940i;
import p1001zi.AbstractC25941j;
import p1001zi.C25942k;
import p1001zi.InterfaceC25939h;
import p106Ei.C1162q;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1150k;
import p122Fd.C1417d;
import p552aj.InterfaceC8552c;
import p583cj.AbstractC10370d;
import p583cj.C10374h;
import p659gj.C18789h;
import p659gj.C18791j;
import p903uj.C23590m0;
import sj.C23230u;

/* JADX INFO: renamed from: yi.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25461b0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Type inference failed for: r0v34, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: a */
    public static final InterfaceC25939h m31600a(AbstractC25459a0.a aVar, boolean z10) {
        AbstractC25476j.e eVar;
        Method method;
        InterfaceC25939h aVar2;
        C10088a.b bVar;
        InterfaceC25939h cVar;
        if (AbstractC25437E.f87548a.m2938e(aVar.mo31593w().f87609j)) {
            return C25942k.f89517a;
        }
        C18163b c18163b = C25485n0.f87674a;
        AbstractC25480l abstractC25480lM31617b = C25485n0.m31617b(aVar.mo31593w().mo31588r());
        if (abstractC25480lM31617b instanceof AbstractC25480l.c) {
            AbstractC25480l.c cVar2 = (AbstractC25480l.c) abstractC25480lM31617b;
            Method methodM31576m = null;
            C10088a.c cVar3 = cVar2.f87663c;
            if (z10) {
                if ((cVar3.f36861b & 4) == 4) {
                    bVar = cVar3.f36864e;
                } else {
                    bVar = null;
                }
            } else if ((cVar3.f36861b & 8) == 8) {
                bVar = cVar3.f36865f;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                AbstractC25437E abstractC25437E = aVar.mo31593w().f87607g;
                int i10 = bVar.f36851c;
                InterfaceC8552c interfaceC8552c = cVar2.f87664d;
                methodM31576m = abstractC25437E.m31576m(interfaceC8552c.mo11043c(i10), interfaceC8552c.mo11043c(bVar.f36852d));
            }
            if (methodM31576m != null) {
                if (!Modifier.isStatic(methodM31576m.getModifiers())) {
                    cVar = aVar.mo31589u() ? new AbstractC25940i.g.a(methodM31576m, m31603d(aVar)) : new AbstractC25940i.g.e(methodM31576m);
                } else if (aVar.mo31593w().mo31588r().getAnnotations().mo2478c0(C25489p0.f87684a)) {
                    cVar = aVar.mo31589u() ? new AbstractC25940i.g.b(methodM31576m) : new AbstractC25940i.g.f(methodM31576m);
                } else {
                    cVar = aVar.mo31589u() ? new AbstractC25940i.g.c(methodM31576m, false, m31603d(aVar)) : new AbstractC25940i.g.C26312g(methodM31576m);
                }
                aVar2 = cVar;
            } else if (C18791j.m24949e(aVar.mo31593w().mo31588r()) && C19981l.m26521c(aVar.mo31593w().mo31588r().getVisibility(), C1162q.f3463d)) {
                Class clsM2450p = C1417d.m2450p(aVar.mo31593w().mo31588r().mo1223d());
                if (clsM2450p == null) {
                    throw new C25473h0("Underlying property of inline class " + aVar.mo31593w() + " should have a field");
                }
                Method methodM2443h = C1417d.m2443h(clsM2450p, aVar.mo31593w().mo31588r());
                aVar2 = aVar.mo31589u() ? new AbstractC25941j.a(methodM2443h, m31603d(aVar)) : new AbstractC25941j.b(methodM2443h, C0354c.m568l(methodM2443h.getDeclaringClass()));
            } else {
                Field field = (Field) aVar.mo31593w().f87611l.getValue();
                if (field == null) {
                    throw new C25473h0("No accessors or field is found for property " + aVar.mo31593w());
                }
                aVar2 = m31601b(aVar, z10, field);
            }
        } else if (abstractC25480lM31617b instanceof AbstractC25480l.a) {
            aVar2 = m31601b(aVar, z10, ((AbstractC25480l.a) abstractC25480lM31617b).f87658a);
        } else {
            if (!(abstractC25480lM31617b instanceof AbstractC25480l.b)) {
                if (!(abstractC25480lM31617b instanceof AbstractC25480l.d)) {
                    throw new C8537n();
                }
                if (z10) {
                    eVar = ((AbstractC25480l.d) abstractC25480lM31617b).f87667a;
                } else {
                    eVar = ((AbstractC25480l.d) abstractC25480lM31617b).f87668b;
                    if (eVar == null) {
                        throw new C25473h0("No setter found for property " + aVar.mo31593w());
                    }
                }
                AbstractC25437E abstractC25437E2 = aVar.mo31593w().f87607g;
                AbstractC10370d.b bVar2 = eVar.f87650a;
                Method methodM31576m2 = abstractC25437E2.m31576m(bVar2.f37934a, bVar2.f37935b);
                if (methodM31576m2 != null) {
                    Modifier.isStatic(methodM31576m2.getModifiers());
                    return aVar.mo31589u() ? new AbstractC25940i.g.a(methodM31576m2, m31603d(aVar)) : new AbstractC25940i.g.e(methodM31576m2);
                }
                throw new C25473h0("No accessor found for property " + aVar.mo31593w());
            }
            if (z10) {
                method = ((AbstractC25480l.b) abstractC25480lM31617b).f87659a;
            } else {
                AbstractC25480l.b bVar3 = (AbstractC25480l.b) abstractC25480lM31617b;
                method = bVar3.f87660b;
                if (method == null) {
                    throw new C25473h0("No source found for setter of Java method property: " + bVar3.f87659a);
                }
            }
            aVar2 = aVar.mo31589u() ? new AbstractC25940i.g.a(method, m31603d(aVar)) : new AbstractC25940i.g.e(method);
        }
        return C1417d.m2439d(aVar.mo31599v(), aVar2, false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX INFO: renamed from: b */
    public static final AbstractC25940i<Field> m31601b(AbstractC25459a0.a<?, ?> aVar, boolean z10, Field field) {
        InterfaceC1124U interfaceC1124UMo31588r = aVar.mo31593w().mo31588r();
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1124UMo31588r.mo1223d();
        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
        if (C18789h.m24936l(interfaceC1150kMo1223d)) {
            InterfaceC1150k interfaceC1150kMo1223d2 = interfaceC1150kMo1223d.mo1223d();
            if ((C18789h.m24938n(interfaceC1150kMo1223d2, EnumC1140f.INTERFACE) || C18789h.m24938n(interfaceC1150kMo1223d2, EnumC1140f.ANNOTATION_CLASS)) && (!(interfaceC1124UMo31588r instanceof C23230u) || !C10374h.m14864d(((C23230u) interfaceC1124UMo31588r).f77515c0))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    if (aVar.mo31593w().mo31588r().getAnnotations().mo2478c0(C25489p0.f87684a)) {
                        if (z10) {
                        }
                    }
                    if (z10) {
                        if (aVar.mo31589u()) {
                        }
                    }
                    if (aVar.mo31589u()) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (aVar.mo31593w().mo31588r().getAnnotations().mo2478c0(C25489p0.f87684a)) {
                return z10 ? new AbstractC25940i.e.C26311e(field, false) : new AbstractC25940i.f.e(field, m31602c(aVar), false);
            }
            if (z10) {
                return aVar.mo31589u() ? new AbstractC25940i.e.b(field, false) : new AbstractC25940i.e.d(field, true);
            }
            return aVar.mo31589u() ? new AbstractC25940i.f.b(field, m31602c(aVar), false) : new AbstractC25940i.f.d(field, m31602c(aVar), true);
        }
        if (z10) {
            if (aVar.mo31589u()) {
                return new AbstractC25940i.e.a(field, m31603d(aVar));
            }
            C19981l.m26525g(field, "field");
            return new AbstractC25940i.e.c(field, true);
        }
        if (aVar.mo31589u()) {
            return new AbstractC25940i.f.a(field, m31602c(aVar), m31603d(aVar));
        }
        boolean zM31602c = m31602c(aVar);
        C19981l.m26525g(field, "field");
        return new AbstractC25940i.f.c(field, zM31602c, true);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m31602c(AbstractC25459a0.a<?, ?> aVar) {
        return !C23590m0.m29947e(aVar.mo31593w().mo31588r().getType());
    }

    /* JADX INFO: renamed from: d */
    public static final Object m31603d(AbstractC25459a0.a<?, ?> aVar) {
        AbstractC25459a0<?> abstractC25459a0Mo31593w = aVar.mo31593w();
        return C1417d.m2438c(abstractC25459a0Mo31593w.f87610k, abstractC25459a0Mo31593w.mo31588r());
    }
}
