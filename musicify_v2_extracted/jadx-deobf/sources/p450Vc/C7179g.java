package p450Vc;

import android.graphics.Bitmap;
import java.io.IOException;
import p142Gc.InterfaceC1637a;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;
import p369Rc.C5090e;

/* JADX INFO: renamed from: Vc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7179g implements InterfaceC2366k<InterfaceC1637a, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC3493b f24471a;

    public C7179g(InterfaceC3493b interfaceC3493b) {
        this.f24471a = interfaceC3493b;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo3734a(InterfaceC1637a interfaceC1637a, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(InterfaceC1637a interfaceC1637a, int i10, int i11, C2364i c2364i) throws IOException {
        return C5090e.m7378d(this.f24471a, interfaceC1637a.mo2742a());
    }
}
