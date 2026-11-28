package p418U;

import p151H0.C1852h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: U.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6502E {
    /* JADX INFO: renamed from: d */
    static /* synthetic */ void m8743d(InterfaceC6502E interfaceC6502E, int i10, InterfaceC21233l interfaceC21233l, C1852h c1852h, int i11) {
        if ((i11 & 2) != 0) {
            interfaceC21233l = null;
        }
        interfaceC6502E.mo8745b(i10, interfaceC21233l, C6501D.f21856a, c1852h);
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ void m8744f(InterfaceC6502E interfaceC6502E, String str, InterfaceC21238q interfaceC21238q, int i10) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        interfaceC6502E.mo8747g(str, null, interfaceC21238q);
    }

    /* JADX INFO: renamed from: b */
    default void mo8745b(int i10, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, C1852h c1852h) {
        throw new IllegalStateException("The method is not implemented");
    }

    /* JADX INFO: renamed from: e */
    default void mo8746e(String str, C1852h c1852h) {
        mo8747g(str, null, new C1852h(1691919627, new C6500C(c1852h, 0), true));
    }

    /* JADX INFO: renamed from: g */
    default void mo8747g(Object obj, String str, InterfaceC21238q interfaceC21238q) {
        throw new IllegalStateException("The method is not implemented");
    }
}
