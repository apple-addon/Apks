package p450Vc;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.security.MessageDigest;
import p183Ic.InterfaceC2368m;
import p225Kc.InterfaceC3281v;
import p315P0.C4569o;
import p369Rc.C5090e;

/* JADX INFO: renamed from: Vc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7177e implements InterfaceC2368m<C7175c> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC2368m<Bitmap> f24448b;

    public C7177e(InterfaceC2368m<Bitmap> interfaceC2368m) {
        C4569o.m6867h(interfaceC2368m, "Argument must not be null");
        this.f24448b = interfaceC2368m;
    }

    @Override // p183Ic.InterfaceC2368m
    /* JADX INFO: renamed from: a */
    public final InterfaceC3281v<C7175c> mo3730a(Context context, InterfaceC3281v<C7175c> interfaceC3281v, int i10, int i11) {
        C7175c c7175c = interfaceC3281v.get();
        InterfaceC3281v<Bitmap> c5090e = new C5090e(ComponentCallbacks2C16267c.m20091a(context).f53758a, c7175c.f24437a.f24447a.f24460l);
        InterfaceC2368m<Bitmap> interfaceC2368m = this.f24448b;
        InterfaceC3281v<Bitmap> interfaceC3281vMo3730a = interfaceC2368m.mo3730a(context, c5090e, i10, i11);
        if (!c5090e.equals(interfaceC3281vMo3730a)) {
            c5090e.mo5162b();
        }
        c7175c.f24437a.f24447a.m9650c(interfaceC2368m, interfaceC3281vMo3730a.get());
        return interfaceC3281v;
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        this.f24448b.mo3729b(messageDigest);
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C7177e) {
            return this.f24448b.equals(((C7177e) obj).f24448b);
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return this.f24448b.hashCode();
    }
}
