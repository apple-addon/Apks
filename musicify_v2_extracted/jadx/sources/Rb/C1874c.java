package Rb;

import p242la.C5319a;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Rb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1874c {
    public static final C1873b a(InterfaceC6988n interfaceC6988n) {
        return (C1873b) interfaceC6988n.y(n.l);
    }

    public static final C1875d b(InterfaceC6988n interfaceC6988n) {
        Object objY = interfaceC6988n.y(n.l);
        C1875d c1875d = objY instanceof C1875d ? (C1875d) objY : null;
        if (c1875d != null) {
            return c1875d;
        }
        throw new IllegalStateException("No CollectionArtworkColors provided — is this composable outside a collection page?");
    }

    public static final C1873b c(C5319a c5319a, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-404423052);
        interfaceC6988n.P(212526822);
        boolean zO = interfaceC6988n.O(c5319a);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = c5319a != null ? new C1873b(c5319a.d(), F3.m.c(c5319a.f65117b), c5319a.a(), c5319a.c()) : null;
            interfaceC6988n.t(objA);
        }
        C1873b c1873b = (C1873b) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return c1873b;
    }
}
