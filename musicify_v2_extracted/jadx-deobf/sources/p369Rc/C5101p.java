package p369Rc;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import java.security.MessageDigest;
import p183Ic.InterfaceC2368m;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;

/* JADX INFO: renamed from: Rc.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5101p implements InterfaceC2368m<Drawable> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC2368m<Bitmap> f17357b;

    /* JADX INFO: renamed from: c */
    public final boolean f17358c;

    public C5101p(InterfaceC2368m<Bitmap> interfaceC2368m, boolean z10) {
        this.f17357b = interfaceC2368m;
        this.f17358c = z10;
    }

    @Override // p183Ic.InterfaceC2368m
    /* JADX INFO: renamed from: a */
    public final InterfaceC3281v<Drawable> mo3730a(Context context, InterfaceC3281v<Drawable> interfaceC3281v, int i10, int i11) {
        InterfaceC3493b interfaceC3493b = ComponentCallbacks2C16267c.m20091a(context).f53758a;
        Drawable drawable = interfaceC3281v.get();
        C5090e c5090eM7398a = C5100o.m7398a(interfaceC3493b, drawable, i10, i11);
        if (c5090eM7398a != null) {
            InterfaceC3281v<Bitmap> interfaceC3281vMo3730a = this.f17357b.mo3730a(context, c5090eM7398a, i10, i11);
            if (!interfaceC3281vMo3730a.equals(c5090eM7398a)) {
                return new C5107v(context.getResources(), interfaceC3281vMo3730a);
            }
            interfaceC3281vMo3730a.mo5162b();
            return interfaceC3281v;
        }
        if (!this.f17358c) {
            return interfaceC3281v;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        this.f17357b.mo3729b(messageDigest);
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        if (obj instanceof C5101p) {
            return this.f17357b.equals(((C5101p) obj).f17357b);
        }
        return false;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return this.f17357b.hashCode();
    }
}
