package p252m1;

import O0.i;
import O1.a;
import p291o1.B;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends i.c implements B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public q<? super InterfaceC5440d0, ? super Z, ? super a, ? extends InterfaceC5436b0> f64861L;

    public N() {
        throw null;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        return this.f64861L.invoke(interfaceC5440d0, z10, new a(j10));
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f64861L + ')';
    }
}
