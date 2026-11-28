package p265Mc;

import p183Ic.InterfaceC2361f;
import p225Kc.C3272m;
import p225Kc.InterfaceC3281v;
import p622ed.C18276i;

/* JADX INFO: renamed from: Mc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3697d extends C18276i<InterfaceC2361f, InterfaceC3281v<?>> {

    /* JADX INFO: renamed from: d */
    public C3272m f12577d;

    @Override // p622ed.C18276i
    /* JADX INFO: renamed from: b */
    public final int mo5721b(InterfaceC3281v<?> interfaceC3281v) {
        InterfaceC3281v<?> interfaceC3281v2 = interfaceC3281v;
        if (interfaceC3281v2 == null) {
            return 1;
        }
        return interfaceC3281v2.getSize();
    }

    @Override // p622ed.C18276i
    /* JADX INFO: renamed from: c */
    public final void mo5722c(InterfaceC2361f interfaceC2361f, InterfaceC3281v<?> interfaceC3281v) {
        InterfaceC3281v<?> interfaceC3281v2 = interfaceC3281v;
        C3272m c3272m = this.f12577d;
        if (c3272m == null || interfaceC3281v2 == null) {
            return;
        }
        c3272m.f10978e.m5172a(interfaceC3281v2, true);
    }
}
