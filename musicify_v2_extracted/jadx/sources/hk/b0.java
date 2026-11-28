package hk;

import M5.C1643c;
import gk.AbstractC5005c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {
    public static final p088dk.e a(p088dk.e eVar, ik.c module) {
        p088dk.e eVarA;
        p044bk.c cVarQ0;
        kotlin.jvm.internal.l.g(eVar, "<this>");
        kotlin.jvm.internal.l.g(module, "module");
        if (!kotlin.jvm.internal.l.c(eVar.getKind(), dk.i.a.f56974a)) {
            return eVar.isInline() ? a(eVar.g(0), module) : eVar;
        }
        p445vi.d dVarE = C1643c.e(eVar);
        p088dk.e descriptor = null;
        if (dVarE != null && (cVarQ0 = module.Q0(dVarE, p042bi.x.f36258a)) != null) {
            descriptor = cVarQ0.getDescriptor();
        }
        return (descriptor == null || (eVarA = a(descriptor, module)) == null) ? eVar : eVarA;
    }

    public static final a0 b(p088dk.e desc, AbstractC5005c abstractC5005c) {
        kotlin.jvm.internal.l.g(abstractC5005c, "<this>");
        kotlin.jvm.internal.l.g(desc, "desc");
        p088dk.i kind = desc.getKind();
        if (kind instanceof p088dk.c) {
            return a0.POLY_OBJ;
        }
        if (kotlin.jvm.internal.l.c(kind, dk.j.b.f56977a)) {
            return a0.LIST;
        }
        if (!kotlin.jvm.internal.l.c(kind, dk.j.c.f56978a)) {
            return a0.OBJ;
        }
        p088dk.e eVarA = a(desc.g(0), abstractC5005c.f58901b);
        p088dk.i kind2 = eVarA.getKind();
        if ((kind2 instanceof p088dk.d) || kotlin.jvm.internal.l.c(kind2, dk.i.b.f56975a)) {
            return a0.MAP;
        }
        throw O1.q.c(eVarA);
    }
}
