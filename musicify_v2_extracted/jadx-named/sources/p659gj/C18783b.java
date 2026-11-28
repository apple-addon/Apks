package p659gj;

import de.AbstractC18125f;
import dj.C18167f;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p271Mi.EnumC3767c;
import p782nj.C20889d;
import p782nj.InterfaceC20897l;
import p782nj.InterfaceC20900o;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: gj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18783b extends AbstractC18125f {
    /* JADX INFO: renamed from: h1 */
    public static final void m24908h1(InterfaceC1138e interfaceC1138e, LinkedHashSet<InterfaceC1138e> linkedHashSet, InterfaceC20897l interfaceC20897l, boolean z10) {
        for (InterfaceC1150k interfaceC1150k : InterfaceC20900o.a.m27462a(interfaceC20897l, C20889d.f67772o, 2)) {
            if (interfaceC1150k instanceof InterfaceC1138e) {
                InterfaceC1138e interfaceC1138eMo1875r = (InterfaceC1138e) interfaceC1150k;
                if (interfaceC1138eMo1875r.mo1226h0()) {
                    C18167f name = interfaceC1138eMo1875r.getName();
                    C19981l.m26524f(name, "getName(...)");
                    InterfaceC1144h interfaceC1144hMo8065g = interfaceC20897l.mo8065g(name, EnumC3767c.WHEN_GET_ALL_DESCRIPTORS);
                    interfaceC1138eMo1875r = interfaceC1144hMo8065g instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo8065g : interfaceC1144hMo8065g instanceof InterfaceC1141f0 ? ((InterfaceC1141f0) interfaceC1144hMo8065g).mo1875r() : null;
                }
                if (interfaceC1138eMo1875r == null) {
                    continue;
                } else {
                    if (interfaceC1138e == null) {
                        C18789h.m24925a(27);
                        throw null;
                    }
                    int i10 = C18789h.f60434a;
                    Iterator<AbstractC23607z> it = interfaceC1138eMo1875r.mo1227i().mo3337b().iterator();
                    while (it.hasNext()) {
                        if (C18789h.m24940p(it.next(), interfaceC1138e.mo1846a())) {
                            linkedHashSet.add(interfaceC1138eMo1875r);
                            break;
                        }
                    }
                    if (z10) {
                        InterfaceC20897l interfaceC20897lMo1869S = interfaceC1138eMo1875r.mo1869S();
                        C19981l.m26524f(interfaceC20897lMo1869S, "getUnsubstitutedInnerClassesScope(...)");
                        m24908h1(interfaceC1138e, linkedHashSet, interfaceC20897lMo1869S, z10);
                    }
                }
            }
        }
    }
}
