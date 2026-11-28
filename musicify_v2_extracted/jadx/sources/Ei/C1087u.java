package Ei;

import java.util.List;

/* JADX INFO: renamed from: Ei.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1087u {

    /* JADX INFO: renamed from: Ei.u$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3473a = new a(p087dj.b.class, "outerClassId", "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;", 0);

        @Override // kotlin.jvm.internal.x, p445vi.n
        public final Object get(Object obj) {
            return ((p087dj.b) obj).e();
        }
    }

    public static final InterfaceC1072e a(D d10, p087dj.b classId) {
        kotlin.jvm.internal.l.g(d10, "<this>");
        kotlin.jvm.internal.l.g(classId, "classId");
        InterfaceC1075h interfaceC1075hB = b(d10, classId);
        if (interfaceC1075hB instanceof InterfaceC1072e) {
            return (InterfaceC1072e) interfaceC1075hB;
        }
        return null;
    }

    public static final InterfaceC1075h b(D d10, p087dj.b classId) {
        kotlin.jvm.internal.l.g(d10, "<this>");
        kotlin.jvm.internal.l.g(classId, "classId");
        p151gj.q qVar = (p151gj.q) d10.i0(p151gj.r.f58890a);
        D dA = qVar != null ? qVar.a() : null;
        p087dj.c cVar = classId.f56894b;
        p087dj.c cVar2 = classId.f56893a;
        if (dA == null) {
            P pO0 = d10.o0(cVar2);
            p087dj.d dVar = cVar.f56897a;
            dVar.getClass();
            List<p087dj.f> listE = p087dj.d.e(dVar);
            InterfaceC1075h interfaceC1075hG = ((p288nj.a) pO0.l()).g((p087dj.f) p042bi.v.b0(listE), Mi.c.FROM_DESERIALIZATION);
            if (interfaceC1075hG != null) {
                for (p087dj.f fVar : listE.subList(1, listE.size())) {
                    if (interfaceC1075hG instanceof InterfaceC1072e) {
                        InterfaceC1075h interfaceC1075hG2 = ((InterfaceC1072e) interfaceC1075hG).S().g(fVar, Mi.c.FROM_DESERIALIZATION);
                        interfaceC1075hG = interfaceC1075hG2 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hG2 : null;
                        if (interfaceC1075hG != null) {
                        }
                    }
                }
                return interfaceC1075hG;
            }
        } else {
            P pO1 = dA.o0(cVar2);
            p087dj.d dVar2 = cVar.f56897a;
            dVar2.getClass();
            List<p087dj.f> listE2 = p087dj.d.e(dVar2);
            InterfaceC1075h interfaceC1075hG3 = ((p288nj.a) pO1.l()).g((p087dj.f) p042bi.v.b0(listE2), Mi.c.FROM_DESERIALIZATION);
            if (interfaceC1075hG3 == null) {
                interfaceC1075hG3 = null;
                break;
            }
            for (p087dj.f fVar2 : listE2.subList(1, listE2.size())) {
                if (interfaceC1075hG3 instanceof InterfaceC1072e) {
                    InterfaceC1075h interfaceC1075hG4 = ((InterfaceC1072e) interfaceC1075hG3).S().g(fVar2, Mi.c.FROM_DESERIALIZATION);
                    interfaceC1075hG3 = interfaceC1075hG4 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hG4 : null;
                    if (interfaceC1075hG3 != null) {
                    }
                }
                interfaceC1075hG3 = null;
            }
            if (interfaceC1075hG3 != null) {
                return interfaceC1075hG3;
            }
            P pO2 = d10.o0(cVar2);
            p087dj.d dVar3 = cVar.f56897a;
            dVar3.getClass();
            List<p087dj.f> listE3 = p087dj.d.e(dVar3);
            InterfaceC1075h interfaceC1075hG5 = ((p288nj.a) pO2.l()).g((p087dj.f) p042bi.v.b0(listE3), Mi.c.FROM_DESERIALIZATION);
            if (interfaceC1075hG5 != null) {
                for (p087dj.f fVar3 : listE3.subList(1, listE3.size())) {
                    if (interfaceC1075hG5 instanceof InterfaceC1072e) {
                        InterfaceC1075h interfaceC1075hG6 = ((InterfaceC1072e) interfaceC1075hG5).S().g(fVar3, Mi.c.FROM_DESERIALIZATION);
                        interfaceC1075hG5 = interfaceC1075hG6 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hG6 : null;
                        if (interfaceC1075hG5 != null) {
                        }
                    }
                }
                return interfaceC1075hG5;
            }
        }
        return null;
    }

    public static final InterfaceC1072e c(D d10, p087dj.b classId, H notFoundClasses) {
        kotlin.jvm.internal.l.g(d10, "<this>");
        kotlin.jvm.internal.l.g(classId, "classId");
        kotlin.jvm.internal.l.g(notFoundClasses, "notFoundClasses");
        InterfaceC1072e interfaceC1072eA = a(d10, classId);
        return interfaceC1072eA != null ? interfaceC1072eA : notFoundClasses.a(classId, Fj.t.M(Fj.t.H(Fj.p.x(a.f3473a, classId), C1086t.f3472a)));
    }
}
