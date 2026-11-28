package p476Wi;

import bj.C10088a;
import kotlin.jvm.internal.C19981l;
import p515Yi.C8008m;
import p552aj.C8554e;
import p552aj.C8556g;
import p552aj.InterfaceC8552c;
import p583cj.AbstractC10370d;
import p583cj.C10374h;
import p626ej.AbstractC18320h;
import p626ej.C18318f;

/* JADX INFO: renamed from: Wi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7494h {
    /* JADX INFO: renamed from: a */
    public static final C7510x m9932a(C8008m proto, InterfaceC8552c nameResolver, C8556g c8556g, boolean z10, boolean z11, boolean z12) {
        C19981l.m26525g(proto, "proto");
        C19981l.m26525g(nameResolver, "nameResolver");
        AbstractC18320h.f<C8008m, C10088a.c> propertySignature = C10088a.f36825d;
        C19981l.m26524f(propertySignature, "propertySignature");
        C10088a.c cVar = (C10088a.c) C8554e.m11045a(proto, propertySignature);
        if (cVar != null) {
            if (z10) {
                C18318f c18318f = C10374h.f37944a;
                AbstractC10370d.a aVarM14862b = C10374h.m14862b(proto, nameResolver, c8556g, z12);
                if (aVarM14862b != null) {
                    return C7510x.a.m9960a(aVarM14862b);
                }
            } else if (z11 && (cVar.f36861b & 2) == 2) {
                C10088a.b bVar = cVar.f36863d;
                C19981l.m26524f(bVar, "getSyntheticMethod(...)");
                return new C7510x(nameResolver.mo11043c(bVar.f36851c).concat(nameResolver.mo11043c(bVar.f36852d)));
            }
        }
        return null;
    }
}
