package p151gj;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Ei.f0;
import Mi.c;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p082de.AbstractC4927f;
import p087dj.f;
import p288nj.d;
import p288nj.l;
import p288nj.o;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends AbstractC4927f {
    public static final void h1(InterfaceC1072e interfaceC1072e, LinkedHashSet<InterfaceC1072e> linkedHashSet, l lVar, boolean z10) {
        for (InterfaceC1078k interfaceC1078k : o.a.a(lVar, d.f66111o, 2)) {
            if (interfaceC1078k instanceof InterfaceC1072e) {
                InterfaceC1072e interfaceC1072eR = (InterfaceC1072e) interfaceC1078k;
                if (interfaceC1072eR.h0()) {
                    f name = interfaceC1072eR.getName();
                    kotlin.jvm.internal.l.f(name, "getName(...)");
                    InterfaceC1075h interfaceC1075hG = lVar.g(name, c.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC1072eR = interfaceC1075hG instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hG : interfaceC1075hG instanceof f0 ? ((f0) interfaceC1075hG).r() : null;
                }
                if (interfaceC1072eR == null) {
                    continue;
                } else {
                    if (interfaceC1072e == null) {
                        h.a(27);
                        throw null;
                    }
                    int i10 = h.f58874a;
                    Iterator<AbstractC6333z> it = interfaceC1072eR.i().b().iterator();
                    while (it.hasNext()) {
                        if (h.p(it.next(), interfaceC1072e.a())) {
                            linkedHashSet.add(interfaceC1072eR);
                            break;
                        }
                    }
                    if (z10) {
                        l lVarS = interfaceC1072eR.S();
                        kotlin.jvm.internal.l.f(lVarS, "getUnsubstitutedInnerClassesScope(...)");
                        h1(interfaceC1072e, linkedHashSet, lVarS, z10);
                    }
                }
            }
        }
    }
}
