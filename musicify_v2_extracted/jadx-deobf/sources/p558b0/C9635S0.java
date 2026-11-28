package p558b0;

import kotlin.Unit;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b0.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9635S0 {

    /* JADX INFO: renamed from: f */
    public static final C9635S0 f34882f = new C9635S0(null, null, null, null, null, 63);

    /* JADX INFO: renamed from: a */
    public final InterfaceC21233l<InterfaceC9632R0, Unit> f34883a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<InterfaceC9632R0, Unit> f34884b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<InterfaceC9632R0, Unit> f34885c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC21233l<InterfaceC9632R0, Unit> f34886d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21233l<InterfaceC9632R0, Unit> f34887e;

    public C9635S0() {
        this(null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9635S0)) {
            return false;
        }
        C9635S0 c9635s0 = (C9635S0) obj;
        return this.f34883a == c9635s0.f34883a && this.f34884b == c9635s0.f34884b && this.f34885c == c9635s0.f34885c && this.f34886d == c9635s0.f34886d && this.f34887e == c9635s0.f34887e;
    }

    public final int hashCode() {
        InterfaceC21233l<InterfaceC9632R0, Unit> interfaceC21233l = this.f34883a;
        int iHashCode = (interfaceC21233l != null ? interfaceC21233l.hashCode() : 0) * 31;
        InterfaceC21233l<InterfaceC9632R0, Unit> interfaceC21233l2 = this.f34884b;
        int iHashCode2 = (iHashCode + (interfaceC21233l2 != null ? interfaceC21233l2.hashCode() : 0)) * 31;
        InterfaceC21233l<InterfaceC9632R0, Unit> interfaceC21233l3 = this.f34885c;
        int iHashCode3 = (iHashCode2 + (interfaceC21233l3 != null ? interfaceC21233l3.hashCode() : 0)) * 961;
        InterfaceC21233l<InterfaceC9632R0, Unit> interfaceC21233l4 = this.f34886d;
        int iHashCode4 = (iHashCode3 + (interfaceC21233l4 != null ? interfaceC21233l4.hashCode() : 0)) * 31;
        InterfaceC21233l<InterfaceC9632R0, Unit> interfaceC21233l5 = this.f34887e;
        return iHashCode4 + (interfaceC21233l5 != null ? interfaceC21233l5.hashCode() : 0);
    }

    public C9635S0(InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, InterfaceC21233l interfaceC21233l3, InterfaceC21233l interfaceC21233l4, InterfaceC21233l interfaceC21233l5, int i10) {
        interfaceC21233l = (i10 & 1) != 0 ? null : interfaceC21233l;
        interfaceC21233l2 = (i10 & 2) != 0 ? null : interfaceC21233l2;
        interfaceC21233l3 = (i10 & 4) != 0 ? null : interfaceC21233l3;
        interfaceC21233l4 = (i10 & 16) != 0 ? null : interfaceC21233l4;
        interfaceC21233l5 = (i10 & 32) != 0 ? null : interfaceC21233l5;
        this.f34883a = interfaceC21233l;
        this.f34884b = interfaceC21233l2;
        this.f34885c = interfaceC21233l3;
        this.f34886d = interfaceC21233l4;
        this.f34887e = interfaceC21233l5;
    }
}
