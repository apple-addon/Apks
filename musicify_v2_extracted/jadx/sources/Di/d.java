package Di;

import Ei.InterfaceC1072e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public static InterfaceC1072e a(InterfaceC1072e interfaceC1072e) {
        p087dj.d dVarG = p151gj.h.g(interfaceC1072e);
        String str = c.f2901a;
        p087dj.c cVar = c.f2911k.get(dVarG);
        if (cVar != null) {
            return p232kj.d.e(interfaceC1072e).j(cVar);
        }
        throw new IllegalArgumentException("Given class " + interfaceC1072e + " is not a read-only collection");
    }

    public static InterfaceC1072e b(p087dj.c cVar, Bi.m builtIns) {
        kotlin.jvm.internal.l.g(builtIns, "builtIns");
        String str = c.f2901a;
        p087dj.b bVar = c.f2908h.get(cVar.f56897a);
        if (bVar != null) {
            return builtIns.j(bVar.a());
        }
        return null;
    }
}
