package Ni;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.T;
import Ei.U;
import Ei.a0;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p426uj.AbstractC6333z;
import p426uj.Y;
import p426uj.d0;
import p426uj.k0;
import p426uj.m0;
import p426uj.o0;
import p426uj.p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J {
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.Map] */
    public static final String a(InterfaceC1088v interfaceC1088v) {
        p087dj.f fVar;
        InterfaceC1069b interfaceC1069bB = Bi.m.A(interfaceC1088v) ? b(interfaceC1088v) : null;
        if (interfaceC1069bB != null) {
            InterfaceC1069b interfaceC1069bK = p232kj.d.k(interfaceC1069bB);
            if (interfaceC1069bK instanceof U) {
                Bi.m.A(interfaceC1069bK);
                InterfaceC1069b interfaceC1069bB2 = p232kj.d.b(p232kj.d.k(interfaceC1069bK), C1683i.f13518a);
                if (interfaceC1069bB2 != null && (fVar = (p087dj.f) C1682h.f13514a.get(p232kj.d.g(interfaceC1069bB2))) != null) {
                    return fVar.e();
                }
            } else if (interfaceC1069bK instanceof a0) {
                int i10 = C1678d.l;
                LinkedHashMap linkedHashMap = K.f13501i;
                String strB = Wi.y.b((a0) interfaceC1069bK);
                p087dj.f fVar2 = strB == null ? null : (p087dj.f) linkedHashMap.get(strB);
                if (fVar2 != null) {
                    return fVar2.e();
                }
            }
        }
        return null;
    }

    public static final <T extends InterfaceC1069b> T b(T t9) {
        kotlin.jvm.internal.l.g(t9, "<this>");
        if (!K.f13502j.contains(t9.getName()) && !C1682h.f13517d.contains(p232kj.d.k(t9).getName())) {
            return null;
        }
        if ((t9 instanceof U) || (t9 instanceof T)) {
            return (T) p232kj.d.b(t9, G.f13490a);
        }
        if (t9 instanceof a0) {
            return (T) p232kj.d.b(t9, H.f13491a);
        }
        return null;
    }

    public static final <T extends InterfaceC1069b> T c(T t9) {
        kotlin.jvm.internal.l.g(t9, "<this>");
        T t10 = (T) b(t9);
        if (t10 != null) {
            return t10;
        }
        int i10 = C1681g.l;
        p087dj.f name = t9.getName();
        kotlin.jvm.internal.l.f(name, "getName(...)");
        if (C1681g.b(name)) {
            return (T) p232kj.d.b(t9, I.f13492a);
        }
        return null;
    }

    public static final boolean d(InterfaceC1072e interfaceC1072e, InterfaceC1069b specialCallableDescriptor) {
        kotlin.jvm.internal.l.g(interfaceC1072e, "<this>");
        kotlin.jvm.internal.l.g(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC1078k interfaceC1078kD = specialCallableDescriptor.d();
        kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        p426uj.H hM = ((InterfaceC1072e) interfaceC1078kD).m();
        kotlin.jvm.internal.l.f(hM, "getDefaultType(...)");
        for (InterfaceC1072e interfaceC1072eJ = p151gj.h.j(interfaceC1072e); interfaceC1072eJ != null; interfaceC1072eJ = p151gj.h.j(interfaceC1072eJ)) {
            if (!(interfaceC1072eJ instanceof Pi.c)) {
                p426uj.H hM2 = interfaceC1072eJ.m();
                if (hM2 == null) {
                    throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "subtype", "kotlin/reflect/jvm/internal/impl/types/checker/TypeCheckingProcedure", "findCorrespondingSupertype"));
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                o0 o0VarG = null;
                arrayDeque.add(new vj.s(hM2, null));
                Y yN0 = hM.n0();
                while (!arrayDeque.isEmpty()) {
                    vj.s sVar = (vj.s) arrayDeque.poll();
                    AbstractC6333z abstractC6333zH = sVar.f77929a;
                    Y yN1 = abstractC6333zH.n0();
                    if (yN1 == null) {
                        Fd.d.b(3);
                        throw null;
                    }
                    if (yN0 == null) {
                        Fd.d.b(4);
                        throw null;
                    }
                    if (yN1.equals(yN0)) {
                        boolean zI0 = abstractC6333zH.I0();
                        for (vj.s sVar2 = sVar.f77930b; sVar2 != null; sVar2 = sVar2.f77930b) {
                            AbstractC6333z abstractC6333z = sVar2.f77929a;
                            List<d0> listY = abstractC6333z.y();
                            if (!(listY instanceof Collection) || !listY.isEmpty()) {
                                Iterator<T> it = listY.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        abstractC6333zH = k0.e(p426uj.a0.f77035b.a(abstractC6333z.n0(), abstractC6333z.y())).h(abstractC6333zH, p0.INVARIANT);
                                        break;
                                    }
                                    p0 p0VarC = ((d0) it.next()).c();
                                    p0 p0Var = p0.INVARIANT;
                                    if (p0VarC != p0Var) {
                                        abstractC6333zH = p524zj.c.a(k0.e(Ij.b.j(p426uj.a0.f77035b.a(abstractC6333z.n0(), abstractC6333z.y()))).h(abstractC6333zH, p0Var)).f87582b;
                                        break;
                                    }
                                }
                            } else {
                                abstractC6333zH = k0.e(p426uj.a0.f77035b.a(abstractC6333z.n0(), abstractC6333z.y())).h(abstractC6333zH, p0.INVARIANT);
                                break;
                            }
                            zI0 = zI0 || abstractC6333z.I0();
                        }
                        Y yN2 = abstractC6333zH.n0();
                        if (yN2 == null) {
                            Fd.d.b(3);
                            throw null;
                        }
                        if (yN2.equals(yN0)) {
                            o0VarG = m0.g(abstractC6333zH, zI0);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + vj.w.a(yN2) + ", \n\nsupertype: " + vj.w.a(yN0) + " \n" + yN2.equals(yN0));
                    }
                    for (AbstractC6333z abstractC6333z2 : yN1.b()) {
                        kotlin.jvm.internal.l.d(abstractC6333z2);
                        arrayDeque.add(new vj.s(abstractC6333z2, sVar));
                    }
                }
                if (o0VarG != null) {
                    return !Bi.m.A(interfaceC1072eJ);
                }
            }
        }
        return false;
    }
}
