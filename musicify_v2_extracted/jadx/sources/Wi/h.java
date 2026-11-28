package Wi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static final x a(Yi.m proto, p021aj.c nameResolver, p021aj.g gVar, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.l.g(proto, "proto");
        kotlin.jvm.internal.l.g(nameResolver, "nameResolver");
        ej.h.f<Yi.m, bj.a.c> propertySignature = p043bj.a.f36264d;
        kotlin.jvm.internal.l.f(propertySignature, "propertySignature");
        bj.a.c cVar = (bj.a.c) p021aj.e.a(proto, propertySignature);
        if (cVar != null) {
            if (z10) {
                p109ej.f fVar = p065cj.h.f37361a;
                cj.d.a aVarB = p065cj.h.b(proto, nameResolver, gVar, z12);
                if (aVarB != null) {
                    return x.a.a(aVarB);
                }
            } else if (z11 && (cVar.f36298b & 2) == 2) {
                bj.a.b bVar = cVar.f36300d;
                kotlin.jvm.internal.l.f(bVar, "getSyntheticMethod(...)");
                return new x(nameResolver.c(bVar.f36289c).concat(nameResolver.c(bVar.f36290d)));
            }
        }
        return null;
    }
}
