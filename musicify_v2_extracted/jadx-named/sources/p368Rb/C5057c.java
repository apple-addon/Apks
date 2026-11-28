package p368Rb;

import la.C20215a;
import p112F3.C1255m;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Rb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5057c {
    /* JADX INFO: renamed from: a */
    public static final C5056b m7358a(InterfaceC25604n interfaceC25604n) {
        return (C5056b) interfaceC25604n.mo31835y(C5068n.f17233l);
    }

    /* JADX INFO: renamed from: b */
    public static final C5058d m7359b(InterfaceC25604n interfaceC25604n) {
        Object objMo31835y = interfaceC25604n.mo31835y(C5068n.f17233l);
        C5058d c5058d = objMo31835y instanceof C5058d ? (C5058d) objMo31835y : null;
        if (c5058d != null) {
            return c5058d;
        }
        throw new IllegalStateException("No CollectionArtworkColors provided — is this composable outside a collection page?");
    }

    /* JADX INFO: renamed from: c */
    public static final C5056b m7360c(C20215a c20215a, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-404423052);
        interfaceC25604n.mo31810P(212526822);
        boolean zMo31809O = interfaceC25604n.mo31809O(c20215a);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = c20215a != null ? new C5056b(c20215a.m27128d(), C1255m.m2189c(c20215a.f66768b), c20215a.mo26707a(), c20215a.m27127c()) : null;
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C5056b c5056b = (C5056b) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return c5056b;
    }
}
