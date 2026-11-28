package Ci;

import Ei.InterfaceC1088v;
import Hi.AbstractC1205d;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p288nj.g {
    @Override // p288nj.g
    public final List<InterfaceC1088v> h() {
        AbstractC1205d abstractC1205d = this.f66125b;
        l.e(abstractC1205d, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        b bVar = (b) abstractC1205d;
        f.a aVar = f.a.f2186c;
        f fVar = bVar.f2179g;
        if (l.c(fVar, aVar)) {
            return Bd.c.l(e.a.a(bVar, false));
        }
        return l.c(fVar, f.d.f2189c) ? Bd.c.l(e.a.a(bVar, true)) : x.f36258a;
    }
}
