package Oi;

import Bi.s;
import Ni.B;
import Ri.C2030i;
import Ui.InterfaceC2500a;
import kotlin.Pair;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p087dj.f f15170a = p087dj.f.o("message");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p087dj.f f15171b = p087dj.f.o("allowedTargets");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p087dj.f f15172c = p087dj.f.o("value");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f15173d = H.s(new Pair(s.a.f1541t, B.f13455c), new Pair(s.a.w, B.f13456d), new Pair(s.a.f1544x, B.f13458f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    public static Pi.g a(p087dj.c kotlinName, Ui.d annotationOwner, Qi.i c10) {
        InterfaceC2500a interfaceC2500aX;
        kotlin.jvm.internal.l.g(kotlinName, "kotlinName");
        kotlin.jvm.internal.l.g(annotationOwner, "annotationOwner");
        kotlin.jvm.internal.l.g(c10, "c");
        if (kotlinName.equals(s.a.f1534m)) {
            p087dj.c DEPRECATED_ANNOTATION = B.f13457e;
            kotlin.jvm.internal.l.f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC2500a interfaceC2500aX2 = annotationOwner.x(DEPRECATED_ANNOTATION);
            if (interfaceC2500aX2 != null) {
                return new h(interfaceC2500aX2, c10);
            }
        }
        p087dj.c cVar = (p087dj.c) f15173d.get(kotlinName);
        if (cVar == null || (interfaceC2500aX = annotationOwner.x(cVar)) == null) {
            return null;
        }
        return b(c10, interfaceC2500aX, false);
    }

    public static Pi.g b(Qi.i c10, InterfaceC2500a annotation, boolean z10) {
        kotlin.jvm.internal.l.g(annotation, "annotation");
        kotlin.jvm.internal.l.g(c10, "c");
        p087dj.b bVarE = annotation.e();
        p087dj.c TARGET_ANNOTATION = B.f13455c;
        kotlin.jvm.internal.l.f(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (bVarE.equals(dj.b.a.b(TARGET_ANNOTATION))) {
            return new m(annotation, c10);
        }
        p087dj.c RETENTION_ANNOTATION = B.f13456d;
        kotlin.jvm.internal.l.f(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (bVarE.equals(dj.b.a.b(RETENTION_ANNOTATION))) {
            return new k(annotation, c10);
        }
        p087dj.c DOCUMENTED_ANNOTATION = B.f13458f;
        kotlin.jvm.internal.l.f(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (bVarE.equals(dj.b.a.b(DOCUMENTED_ANNOTATION))) {
            return new c(c10, annotation, s.a.f1544x);
        }
        p087dj.c DEPRECATED_ANNOTATION = B.f13457e;
        kotlin.jvm.internal.l.f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (bVarE.equals(dj.b.a.b(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C2030i(c10, annotation, z10);
    }
}
