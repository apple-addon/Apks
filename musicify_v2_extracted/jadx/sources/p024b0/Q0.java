package p024b0;

import T0.InterfaceC2347o;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p312p1.InterfaceC5645a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q0 implements R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC5645a1 f34346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public S0 f34347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2347o f34348c;

    public Q0(InterfaceC5645a1 interfaceC5645a1) {
        this.f34346a = interfaceC5645a1;
    }

    public final S0 a() {
        S0 s10 = this.f34347b;
        if (s10 != null) {
            return s10;
        }
        l.m("keyboardActions");
        throw null;
    }

    public final boolean b(int i10) {
        p308oi.l<R0, Unit> lVar;
        InterfaceC5645a1 interfaceC5645a1;
        if (i10 == 7) {
            lVar = a().f34356a;
        } else if (i10 == 2) {
            lVar = a().f34357b;
        } else if (i10 == 6) {
            lVar = a().f34358c;
        } else {
            if (i10 == 5) {
                a();
            } else if (i10 == 3) {
                lVar = a().f34359d;
            } else if (i10 == 4) {
                lVar = a().f34360e;
            } else if (i10 != 1 && i10 != 0) {
                throw new IllegalStateException("invalid ImeAction");
            }
            lVar = null;
        }
        if (lVar != null) {
            lVar.invoke(this);
            return true;
        }
        if (i10 == 6) {
            InterfaceC2347o interfaceC2347o = this.f34348c;
            if (interfaceC2347o != null) {
                interfaceC2347o.d(1);
                return true;
            }
            l.m("focusManager");
            throw null;
        }
        if (i10 != 5) {
            if (i10 != 7 || (interfaceC5645a1 = this.f34346a) == null) {
                return false;
            }
            interfaceC5645a1.b();
            return true;
        }
        InterfaceC2347o interfaceC2347o2 = this.f34348c;
        if (interfaceC2347o2 != null) {
            interfaceC2347o2.d(2);
            return true;
        }
        l.m("focusManager");
        throw null;
    }
}
