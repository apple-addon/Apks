package p558b0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p398T0.InterfaceC6251o;
import p803oi.InterfaceC21233l;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: b0.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9630Q0 implements InterfaceC9632R0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21430a1 f34873a;

    /* JADX INFO: renamed from: b */
    public C9635S0 f34874b;

    /* JADX INFO: renamed from: c */
    public InterfaceC6251o f34875c;

    public C9630Q0(InterfaceC21430a1 interfaceC21430a1) {
        this.f34873a = interfaceC21430a1;
    }

    /* JADX INFO: renamed from: a */
    public final C9635S0 m13988a() {
        C9635S0 c9635s0 = this.f34874b;
        if (c9635s0 != null) {
            return c9635s0;
        }
        C19981l.m26531m("keyboardActions");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13989b(int i10) {
        InterfaceC21233l<InterfaceC9632R0, Unit> interfaceC21233l;
        InterfaceC21430a1 interfaceC21430a1;
        if (i10 == 7) {
            interfaceC21233l = m13988a().f34883a;
        } else if (i10 == 2) {
            interfaceC21233l = m13988a().f34884b;
        } else if (i10 == 6) {
            interfaceC21233l = m13988a().f34885c;
        } else {
            if (i10 == 5) {
                m13988a();
            } else if (i10 == 3) {
                interfaceC21233l = m13988a().f34886d;
            } else if (i10 == 4) {
                interfaceC21233l = m13988a().f34887e;
            } else if (i10 != 1 && i10 != 0) {
                throw new IllegalStateException("invalid ImeAction");
            }
            interfaceC21233l = null;
        }
        if (interfaceC21233l != null) {
            interfaceC21233l.invoke(this);
            return true;
        }
        if (i10 == 6) {
            InterfaceC6251o interfaceC6251o = this.f34875c;
            if (interfaceC6251o != null) {
                interfaceC6251o.mo8555d(1);
                return true;
            }
            C19981l.m26531m("focusManager");
            throw null;
        }
        if (i10 != 5) {
            if (i10 != 7 || (interfaceC21430a1 = this.f34873a) == null) {
                return false;
            }
            interfaceC21430a1.mo28178b();
            return true;
        }
        InterfaceC6251o interfaceC6251o2 = this.f34875c;
        if (interfaceC6251o2 != null) {
            interfaceC6251o2.mo8555d(2);
            return true;
        }
        C19981l.m26531m("focusManager");
        throw null;
    }
}
