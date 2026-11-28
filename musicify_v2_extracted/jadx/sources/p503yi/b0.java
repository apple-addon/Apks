package p503yi;

import Ei.C1084q;
import Ei.EnumC1073f;
import Ei.InterfaceC1078k;
import Ei.U;
import Fd.d;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.internal.l;
import p020ai.n;
import p021aj.c;
import p043bj.a;
import p087dj.b;
import p151gj.j;
import p388sj.u;
import p426uj.m0;
import p523zi.h;
import p523zi.i;
import p523zi.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {
    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Type inference failed for: r0v34, types: [ai.k, java.lang.Object] */
    public static final h a(a0.a aVar, boolean z10) {
        AbstractC6937j.e eVar;
        Method method;
        h aVar2;
        a.b bVar;
        h cVar;
        if (E.f85647a.e(aVar.w().f85707j)) {
            return k.f87566a;
        }
        b bVar2 = n0.f85771a;
        AbstractC6939l abstractC6939lB = n0.b(aVar.w().r());
        if (abstractC6939lB instanceof AbstractC6939l.c) {
            AbstractC6939l.c cVar2 = (AbstractC6939l.c) abstractC6939lB;
            Method methodM = null;
            a.c cVar3 = cVar2.f85760c;
            if (z10) {
                if ((cVar3.f36298b & 4) == 4) {
                    bVar = cVar3.f36301e;
                } else {
                    bVar = null;
                }
            } else if ((cVar3.f36298b & 8) == 8) {
                bVar = cVar3.f36302f;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                E e10 = aVar.w().f85705g;
                int i10 = bVar.f36289c;
                c cVar4 = cVar2.f85761d;
                methodM = e10.m(cVar4.c(i10), cVar4.c(bVar.f36290d));
            }
            if (methodM != null) {
                if (!Modifier.isStatic(methodM.getModifiers())) {
                    cVar = aVar.u() ? new i.g.a(methodM, d(aVar)) : new i.g.e(methodM);
                } else if (aVar.w().r().getAnnotations().c0(p0.f85781a)) {
                    cVar = aVar.u() ? new i.g.b(methodM) : new i.g.f(methodM);
                } else {
                    cVar = aVar.u() ? new i.g.c(methodM, false, d(aVar)) : new i.g.C0927g(methodM);
                }
                aVar2 = cVar;
            } else if (j.e(aVar.w().r()) && l.c(aVar.w().r().getVisibility(), C1084q.f3455d)) {
                Class clsP = d.p(aVar.w().r().d());
                if (clsP == null) {
                    throw new h0("Underlying property of inline class " + aVar.w() + " should have a field");
                }
                Method methodH = d.h(clsP, aVar.w().r());
                aVar2 = aVar.u() ? new zi.j.a(methodH, d(aVar)) : new zi.j.b(methodH, Bd.c.l(methodH.getDeclaringClass()));
            } else {
                Field field = (Field) aVar.w().l.getValue();
                if (field == null) {
                    throw new h0("No accessors or field is found for property " + aVar.w());
                }
                aVar2 = b(aVar, z10, field);
            }
        } else if (abstractC6939lB instanceof AbstractC6939l.a) {
            aVar2 = b(aVar, z10, ((AbstractC6939l.a) abstractC6939lB).f85755a);
        } else {
            if (!(abstractC6939lB instanceof AbstractC6939l.b)) {
                if (!(abstractC6939lB instanceof AbstractC6939l.d)) {
                    throw new n();
                }
                if (z10) {
                    eVar = ((AbstractC6939l.d) abstractC6939lB).f85764a;
                } else {
                    eVar = ((AbstractC6939l.d) abstractC6939lB).f85765b;
                    if (eVar == null) {
                        throw new h0("No setter found for property " + aVar.w());
                    }
                }
                E e11 = aVar.w().f85705g;
                cj.d.b bVar3 = eVar.f85747a;
                Method methodM2 = e11.m(bVar3.f37351a, bVar3.f37352b);
                if (methodM2 != null) {
                    Modifier.isStatic(methodM2.getModifiers());
                    return aVar.u() ? new i.g.a(methodM2, d(aVar)) : new i.g.e(methodM2);
                }
                throw new h0("No accessor found for property " + aVar.w());
            }
            if (z10) {
                method = ((AbstractC6939l.b) abstractC6939lB).f85756a;
            } else {
                AbstractC6939l.b bVar4 = (AbstractC6939l.b) abstractC6939lB;
                method = bVar4.f85757b;
                if (method == null) {
                    throw new h0("No source found for setter of Java method property: " + bVar4.f85756a);
                }
            }
            aVar2 = aVar.u() ? new i.g.a(method, d(aVar)) : new i.g.e(method);
        }
        return d.d(aVar.v(), aVar2, false);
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
    public static final i<Field> b(a0.a<?, ?> aVar, boolean z10, Field field) {
        U uR = aVar.w().r();
        InterfaceC1078k interfaceC1078kD = uR.d();
        l.f(interfaceC1078kD, "getContainingDeclaration(...)");
        if (p151gj.h.l(interfaceC1078kD)) {
            InterfaceC1078k interfaceC1078kD2 = interfaceC1078kD.d();
            if ((p151gj.h.n(interfaceC1078kD2, EnumC1073f.INTERFACE) || p151gj.h.n(interfaceC1078kD2, EnumC1073f.ANNOTATION_CLASS)) && (!(uR instanceof u) || !p065cj.h.d(((u) uR).f75780c0))) {
                if (Modifier.isStatic(field.getModifiers())) {
                    if (aVar.w().r().getAnnotations().c0(p0.f85781a)) {
                        if (z10) {
                        }
                    }
                    if (z10) {
                        if (aVar.u()) {
                        }
                    }
                    if (aVar.u()) {
                    }
                }
            }
        } else if (Modifier.isStatic(field.getModifiers())) {
            if (aVar.w().r().getAnnotations().c0(p0.f85781a)) {
                return z10 ? new i.e.C0926e(field, false) : new i.f.e(field, c(aVar), false);
            }
            if (z10) {
                return aVar.u() ? new i.e.b(field, false) : new i.e.d(field, true);
            }
            return aVar.u() ? new i.f.b(field, c(aVar), false) : new i.f.d(field, c(aVar), true);
        }
        if (z10) {
            if (aVar.u()) {
                return new i.e.a(field, d(aVar));
            }
            l.g(field, "field");
            return new i.e.c(field, true);
        }
        if (aVar.u()) {
            return new i.f.a(field, c(aVar), d(aVar));
        }
        boolean zC = c(aVar);
        l.g(field, "field");
        return new i.f.c(field, zC, true);
    }

    public static final boolean c(a0.a<?, ?> aVar) {
        return !m0.e(aVar.w().r().getType());
    }

    public static final Object d(a0.a<?, ?> aVar) {
        a0<?> a0VarW = aVar.w();
        return d.c(a0VarW.f85708k, a0VarW.r());
    }
}
