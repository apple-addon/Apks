package J4;

import C3.InterfaceC0989g;
import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z4 implements InterfaceC0989g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0989g f9156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9157b;

    public z4(InterfaceC0989g interfaceC0989g, int i10) {
        this.f9156a = interfaceC0989g;
        this.f9157b = i10;
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> a(p509z3.y yVar) {
        Zf.q<Bitmap> qVarA = this.f9156a.a(yVar);
        if (qVarA == null) {
            return null;
        }
        return Zf.m.k1(qVarA, new G8.p(this, 2), Zf.h.INSTANCE);
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> b(Uri uri) {
        return Zf.m.k1(this.f9156a.b(uri), new G8.p(this, 2), Zf.h.INSTANCE);
    }

    @Override // C3.InterfaceC0989g
    public final Zf.q<Bitmap> c(byte[] bArr) {
        return Zf.m.k1(this.f9156a.c(bArr), new G8.p(this, 2), Zf.h.INSTANCE);
    }
}
