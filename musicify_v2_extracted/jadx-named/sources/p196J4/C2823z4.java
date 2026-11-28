package p196J4;

import android.graphics.Bitmap;
import android.net.Uri;
import p047C3.InterfaceC0524g;
import p138G8.C1595p;
import p533Zf.C8293m;
import p533Zf.EnumC8288h;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25746y;

/* JADX INFO: renamed from: J4.z4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2823z4 implements InterfaceC0524g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0524g f9267a;

    /* JADX INFO: renamed from: b */
    public final int f9268b;

    public C2823z4(InterfaceC0524g interfaceC0524g, int i10) {
        this.f9267a = interfaceC0524g;
        this.f9268b = i10;
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC8297q<Bitmap> mo1016a(C25746y c25746y) {
        InterfaceFutureC8297q<Bitmap> interfaceFutureC8297qMo1016a = this.f9267a.mo1016a(c25746y);
        if (interfaceFutureC8297qMo1016a == null) {
            return null;
        }
        return C8293m.m10850k1(interfaceFutureC8297qMo1016a, new C1595p(this, 2), EnumC8288h.INSTANCE);
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC8297q<Bitmap> mo1017b(Uri uri) {
        return C8293m.m10850k1(this.f9267a.mo1017b(uri), new C1595p(this, 2), EnumC8288h.INSTANCE);
    }

    @Override // p047C3.InterfaceC0524g
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC8297q<Bitmap> mo1018c(byte[] bArr) {
        return C8293m.m10850k1(this.f9267a.mo1018c(bArr), new C1595p(this, 2), EnumC8288h.INSTANCE);
    }
}
