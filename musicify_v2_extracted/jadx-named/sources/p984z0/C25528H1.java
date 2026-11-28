package p984z0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;
import p054Ca.C0613c;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.H1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C25528H1<T> {
    /* JADX INFO: renamed from: a */
    public static final void m31690a(InterfaceC25604n interfaceC25604n, Integer num, InterfaceC21000g.a.b bVar) {
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31811a(num, bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m31691b(InterfaceC25604n interfaceC25604n, InterfaceC21000g.a.C26255a c26255a) {
        interfaceC25604n.mo31811a(Unit.f64582a, new C0613c(c26255a, 1));
    }

    /* JADX INFO: renamed from: c */
    public static final void m31692c(Object obj, InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n) {
        if (interfaceC25604n.mo31817g() || !C19981l.m26521c(interfaceC25604n.mo31795A(), obj)) {
            interfaceC25604n.mo31830t(obj);
            interfaceC25604n.mo31811a(obj, interfaceC21237p);
        }
    }
}
