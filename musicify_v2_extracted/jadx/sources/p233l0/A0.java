package p233l0;

import E1.E;
import R.d;
import p312p1.InterfaceC5645a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class A0 implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C5312w0 f62992a;

    @Override // E1.E
    public final void e() {
        InterfaceC5645a1 interfaceC5645a1R2;
        C5312w0 c5312w0 = this.f62992a;
        if (c5312w0 == null || (interfaceC5645a1R2 = c5312w0.r2()) == null) {
            return;
        }
        interfaceC5645a1R2.b();
    }

    @Override // E1.E
    public final void f() {
        InterfaceC5645a1 interfaceC5645a1R2;
        C5312w0 c5312w0 = this.f62992a;
        if (c5312w0 == null || (interfaceC5645a1R2 = c5312w0.r2()) == null) {
            return;
        }
        interfaceC5645a1R2.a();
    }

    public abstract void i();

    public final void j(C5312w0 c5312w0) {
        if (this.f62992a != c5312w0) {
            d.c("Expected textInputModifierNode to be " + c5312w0 + " but was " + this.f62992a);
        }
        this.f62992a = null;
    }
}
