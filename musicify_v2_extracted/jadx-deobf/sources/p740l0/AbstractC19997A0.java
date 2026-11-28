package p740l0;

import p089E1.InterfaceC0945E;
import p356R.C4907d;
import p808p1.InterfaceC21430a1;

/* JADX INFO: renamed from: l0.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19997A0 implements InterfaceC0945E {

    /* JADX INFO: renamed from: a */
    public C20108w0 f64610a;

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: e */
    public final void mo1652e() {
        InterfaceC21430a1 interfaceC21430a1M26649r2;
        C20108w0 c20108w0 = this.f64610a;
        if (c20108w0 == null || (interfaceC21430a1M26649r2 = c20108w0.m26649r2()) == null) {
            return;
        }
        interfaceC21430a1M26649r2.mo28178b();
    }

    @Override // p089E1.InterfaceC0945E
    /* JADX INFO: renamed from: f */
    public final void mo1653f() {
        InterfaceC21430a1 interfaceC21430a1M26649r2;
        C20108w0 c20108w0 = this.f64610a;
        if (c20108w0 == null || (interfaceC21430a1M26649r2 = c20108w0.m26649r2()) == null) {
            return;
        }
        interfaceC21430a1M26649r2.mo28177a();
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo26534i();

    /* JADX INFO: renamed from: j */
    public final void m26535j(C20108w0 c20108w0) {
        if (this.f64610a != c20108w0) {
            C4907d.m7141c("Expected textInputModifierNode to be " + c20108w0 + " but was " + this.f64610a);
        }
        this.f64610a = null;
    }
}
